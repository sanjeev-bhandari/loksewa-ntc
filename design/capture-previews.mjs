import { spawn } from 'node:child_process';
import { writeFile, mkdir, rm } from 'node:fs/promises';
import { tmpdir } from 'node:os';
import path from 'node:path';

const ROOT = path.resolve('.');
const OUT = path.join(ROOT, 'design', 'previews');
const PORT = 9334;
const PROFILE = path.join(tmpdir(), 'loksewa-path-capture');
await mkdir(OUT, { recursive: true });
await rm(PROFILE, { recursive: true, force: true });
await mkdir(PROFILE, { recursive: true });

const chrome = spawn('google-chrome', [
  '--headless=new', '--disable-gpu', '--no-sandbox', '--hide-scrollbars', '--no-first-run',
  `--user-data-dir=${PROFILE}`, '--allow-file-access-from-files',
  `--remote-debugging-port=${PORT}`, '--window-size=390,844', 'about:blank'
], { stdio: 'ignore' });

const delay = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

async function waitForEndpoint() {
  for (let i = 0; i < 70; i += 1) {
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
const ws = new WebSocket(target.webSocketDebuggerUrl);
await new Promise((resolve, reject) => {
  ws.addEventListener('open', resolve, { once: true });
  ws.addEventListener('error', reject, { once: true });
});

let nextId = 1;
const pending = new Map();
ws.addEventListener('message', (event) => {
  const message = JSON.parse(event.data);
  if (message.id && pending.has(message.id)) {
    const { resolve, reject } = pending.get(message.id);
    pending.delete(message.id);
    if (message.error) reject(new Error(JSON.stringify(message.error)));
    else resolve(message.result);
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
  const result = await send('Runtime.evaluate', { expression, returnByValue: true, awaitPromise: true, userGesture: true });
  if (result.exceptionDetails) throw new Error(result.exceptionDetails.text || 'Evaluation failed');
  return result.result.value;
}

async function shot(name) {
  await delay(650);
  const result = await send('Page.captureScreenshot', { format: 'png' });
  await writeFile(path.join(OUT, name), Buffer.from(result.data, 'base64'));
  console.log(name);
}

await send('Page.enable');
await send('Runtime.enable');
await send('Emulation.setDeviceMetricsOverride', { width: 390, height: 844, deviceScaleFactor: 2, mobile: true });
await send('Page.navigate', { url: `file://${ROOT}/design/index.html` });
await delay(1100);
await shot('01-home.png');

await evaluate(`document.querySelector('.screen-link[data-go="explore"]').click()`);
await shot('02-explore.png');

await evaluate(`document.querySelector('.screen-link[data-go="practice"]').click()`);
await shot('03-practice.png');

await evaluate(`document.querySelector('.screen-link[data-go="quiz"]').click()`);
await shot('04-question.png');

await evaluate(`document.querySelectorAll('.option')[2].click(); document.querySelector('#quizAction').click()`);
await delay(500);
await shot('05-answer-explained.png');

await evaluate(`document.querySelector('.screen-link[data-go="practice"]').click()`);
await delay(300);
await evaluate(`document.querySelector('.written-card [data-go="written"]').click()`);
await delay(400);
await evaluate(`(() => { const area = document.querySelector('#writtenAnswer'); area.value = 'Analog radio uses continuous signals; digital links regenerate pulses and resist noise. Analog is simpler, while digital supports compression and error correction.'; area.dispatchEvent(new Event('input', { bubbles: true })); })()`);
await shot('06-written-practice.png');

await evaluate(`document.querySelector('#writtenAction').click()`);
await delay(1500);
await shot('07-ai-review.png');

await evaluate(`document.querySelector('.screen-link[data-go="tests"]').click()`);
await shot('08-mock-tests.png');

await evaluate(`document.querySelector('.mock-row[data-go="result"]').click()`);
await shot('09-result.png');

await evaluate(`document.querySelector('.screen-link[data-go="affairs"]').click()`);
await shot('10-current-affairs.png');

await evaluate(`document.querySelector('.screen-link[data-go="profile"]').click()`);
await shot('11-profile.png');

await evaluate(`document.querySelector('#themeToggle').click(); document.querySelector('.tab[data-go="home"]').click()`);
await shot('12-home-dark.png');

ws.close();
chrome.kill('SIGTERM');
