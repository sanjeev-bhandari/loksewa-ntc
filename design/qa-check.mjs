import { spawn } from 'node:child_process';
import { mkdir, rm } from 'node:fs/promises';
import { tmpdir } from 'node:os';
import path from 'node:path';

const ROOT = path.resolve('.');
const PORT = 9333;
const PROFILE = path.join(tmpdir(), 'loksewa-path-qa');
await rm(PROFILE, { recursive: true, force: true });
await mkdir(PROFILE, { recursive: true });

const chrome = spawn('google-chrome', [
  '--headless=new',
  '--disable-gpu',
  '--no-sandbox',
  '--hide-scrollbars',
  '--no-first-run',
  `--user-data-dir=${PROFILE}`,
  '--allow-file-access-from-files',
  `--remote-debugging-port=${PORT}`,
  '--window-size=390,844',
  'about:blank'
], { stdio: 'ignore' });

const delay = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

async function waitForEndpoint() {
  for (let i = 0; i < 60; i += 1) {
    try {
      const response = await fetch(`http://127.0.0.1:${PORT}/json/version`);
      if (response.ok) return;
    } catch (error) { /* wait */ }
    await delay(200);
  }
  throw new Error('Chrome DevTools endpoint did not start');
}

await waitForEndpoint();
const tabs = await fetch(`http://127.0.0.1:${PORT}/json`).then((response) => response.json());
const target = tabs.find((tab) => tab.type === 'page');
if (!target) throw new Error('No page target');
const ws = new WebSocket(target.webSocketDebuggerUrl);
await new Promise((resolve, reject) => {
  ws.addEventListener('open', resolve, { once: true });
  ws.addEventListener('error', reject, { once: true });
});

let nextId = 1;
const pending = new Map();
const exceptions = [];
const logEntries = [];

ws.addEventListener('message', (event) => {
  const message = JSON.parse(event.data);
  if (message.id && pending.has(message.id)) {
    const { resolve, reject } = pending.get(message.id);
    pending.delete(message.id);
    if (message.error) reject(new Error(JSON.stringify(message.error)));
    else resolve(message.result);
    return;
  }
  if (message.method === 'Runtime.exceptionThrown') {
    exceptions.push(message.params.exceptionDetails.text || 'exception');
  }
  if (message.method === 'Log.entryAdded' && message.params.entry.level === 'error') {
    logEntries.push(message.params.entry.text);
  }
});

function send(method, params = {}) {
  const id = nextId++;
  return new Promise((resolve, reject) => {
    pending.set(id, { resolve, reject });
    ws.send(JSON.stringify({ id, method, params }));
  });
}

async function evaluate(expression) {
  const result = await send('Runtime.evaluate', {
    expression,
    returnByValue: true,
    awaitPromise: true,
    userGesture: true
  });
  if (result.exceptionDetails) {
    throw new Error(result.exceptionDetails.text || 'Evaluation failed');
  }
  return result.result.value;
}

const checks = [];
function check(name, condition, detail = '') {
  checks.push({ name, pass: Boolean(condition), detail });
}

try {
  await send('Page.enable');
  await send('Runtime.enable');
  await send('Log.enable');
  await send('Emulation.setDeviceMetricsOverride', { width: 390, height: 844, deviceScaleFactor: 1, mobile: true });
  await send('Page.navigate', { url: `file://${ROOT}/design/index.html` });
  await delay(1200);

  check('Home is the initial screen', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'home'`));
  check('No membership or paywall UI exists', await evaluate(`!document.querySelector('#plusSheet') && !document.querySelector('[data-open-plus]') && !document.body.textContent.includes('NTC Level 7 Plus')`));
  check('Electronics is the active NTC track', await evaluate(`document.querySelector('.path-card--active h3')?.textContent.includes('Electronics')`));

  // Explore filtering
  await evaluate(`document.querySelector('.tab[data-go="explore"]').click()`);
  await delay(250);
  await evaluate(`document.querySelector('[data-filter-exam="civil"]').click()`);
  await delay(150);
  check('Exam chip filters paths', await evaluate(`Array.from(document.querySelectorAll('.path-card')).filter(c => !c.hidden).length === 1`));
  await evaluate(`(() => { const input = document.querySelector('#pathSearch'); input.value = 'mechanical'; input.dispatchEvent(new Event('input', { bubbles: true })); })()`);
  check('Search + chip can produce an empty state', await evaluate(`document.querySelector('#pathEmpty').hidden === false`));
  await evaluate(`(() => { const input = document.querySelector('#pathSearch'); input.value = ''; input.dispatchEvent(new Event('input', { bubbles: true })); document.querySelector('[data-filter-exam="all"]').click(); })()`);
  check('Filters reset cleanly', await evaluate(`Array.from(document.querySelectorAll('.path-card')).filter(c => !c.hidden).length === 5`));

  // Quiz flow
  await evaluate(`document.querySelector('.tab[data-go="practice"]').click()`);
  await delay(250);
  await evaluate(`document.querySelector('.daily-card [data-start-quiz]').click()`);
  await delay(400);
  check('Practice starts a quiz', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'quiz'`));
  check('Quiz starts with an action disabled', await evaluate(`document.querySelector('#quizAction').disabled === true`));
  await evaluate(`document.querySelectorAll('.option')[1].click()`);
  await delay(150);
  check('Selecting an option enables checking', await evaluate(`document.querySelector('#quizAction').disabled === false`));
  await evaluate(`document.querySelector('#quizAction').click()`);
  await delay(700);
  check('Correct answer shows the explanation', await evaluate(`document.querySelector('#explanation').hidden === false && document.querySelector('#explanationTitle').textContent === 'Correct'`));
  check('Source citation is shown', await evaluate(`document.querySelector('#explanationSource').textContent.includes('Telecom institutions')`));
  await evaluate(`document.querySelector('#quizAction').click()`);
  await delay(250);
  check('Next question advances', await evaluate(`document.querySelector('#quizQuestion').textContent.includes('selling price')`));
  await evaluate(`document.querySelectorAll('.option')[1].click(); document.querySelector('#quizAction').click()`);
  await delay(250);
  await evaluate(`document.querySelector('#quizAction').click()`);
  await delay(250);
  await evaluate(`document.querySelectorAll('.option')[2].click(); document.querySelector('#quizAction').click()`);
  await delay(250);
  await evaluate(`document.querySelector('#quizAction').click()`);
  await delay(350);
  check('Finishing returns to practice', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'practice'`));
  check('Finish toast reports the score', await evaluate(`document.querySelector('#toast').classList.contains('is-visible') && document.querySelector('#toastText').textContent.includes('3 of 3')`));

  // Written practice + AI evaluator
  await evaluate(`document.querySelector('.written-card [data-go="written"]').click()`);
  await delay(400);
  check('Written practice opens without the tab bar', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'written' && document.querySelector('#app').classList.contains('is-sub')`));
  check('AI evaluation waits for a minimum answer', await evaluate(`document.querySelector('#writtenAction').disabled === true`));
  await evaluate(`(() => { const area = document.querySelector('#writtenAnswer'); area.value = 'Analog radio uses continuous signals; digital links regenerate pulses and resist noise.'; area.dispatchEvent(new Event('input', { bubbles: true })); })()`);
  check('Word count tracks the answer', await evaluate(`document.querySelector('#writtenWords').textContent !== '0 words'`));
  check('A real answer unlocks AI evaluation', await evaluate(`document.querySelector('#writtenAction').disabled === false`));
  await evaluate(`document.querySelector('#writtenAction').click()`);
  await delay(1400);
  check('AI evaluation returns a rubric score', await evaluate(`document.querySelector('#aiResult').hidden === false && document.querySelector('#aiScore').textContent.trim() === '3' && document.querySelector('#aiMax').textContent.trim() === '/5'`));
  check('AI review renders all four rubric points', await evaluate(`document.querySelectorAll('#aiRubric .rubric-row').length === 5`));
  check('AI review carries a study-aid disclaimer', await evaluate(`document.querySelector('.ai-disclaimer').textContent.includes('not an official NTC score')`));
  check('Model answer stays hidden until requested', await evaluate(`document.querySelector('#modelAnswer').hidden === true`));
  await evaluate(`document.querySelector('#compareModel').click()`);
  await delay(250);
  check('Compare model answer reveals the model', await evaluate(`document.querySelector('#modelAnswer').hidden === false && document.querySelector('#compareModel').textContent.includes('Hide model answer')`));
  await evaluate(`document.querySelector('#writtenAction').click()`);
  await delay(350);
  check('Saving the AI review returns to practice', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'practice' && document.querySelector('#toastText').textContent.includes('saved')`));

  // Theme
  const themeBefore = await evaluate(`document.querySelector('#app').dataset.theme`);
  await evaluate(`document.querySelector('#themeToggle').click()`);
  await delay(350);
  const themeAfter = await evaluate(`document.querySelector('#app').dataset.theme`);
  check('Theme toggle flips the theme', themeBefore !== themeAfter, `${themeBefore} -> ${themeAfter}`);
  await evaluate(`document.querySelector('#themeToggle').click()`);

  // Result accordion
  await evaluate(`document.querySelector('.tab[data-go="tests"]').click()`);
  await delay(250);
  await evaluate(`document.querySelector('[data-test-tab="paper-one"]').click()`);
  await delay(150);
  check('Paper I and Paper II tabs switch', await evaluate(`document.querySelector('#paperOneTests').hidden === false && document.querySelector('#paperTwoTests').hidden === true`));
  await evaluate(`document.querySelector('[data-test-tab="paper-two"]').click()`);
  await delay(150);
  await evaluate(`document.querySelector('.mock-row[data-go="result"]').click()`);
  await delay(300);
  check('Completed mock opens analysis', await evaluate(`document.querySelector('.screen.is-active')?.dataset.screen === 'result'`));
  await evaluate(`document.querySelector('#reviewToggle').click()`);
  delay(100);
  check('Answer review expands', await evaluate(`document.querySelector('#answerReview').hidden === false && document.querySelector('#reviewToggle').getAttribute('aria-expanded') === 'true'`));

  check('No uncaught exceptions', exceptions.length === 0, exceptions.join(' | '));
  check('No error-level console logs', logEntries.length === 0, logEntries.join(' | '));
} catch (error) {
  checks.push({ name: 'QA script completed', pass: false, detail: error.message });
} finally {
  ws.close();
  chrome.kill('SIGTERM');
}

console.log(JSON.stringify({ checks, exceptions, logEntries }, null, 2));
if (checks.some((check) => !check.pass)) process.exitCode = 1;
