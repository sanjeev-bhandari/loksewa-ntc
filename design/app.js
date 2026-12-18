(() => {
  'use strict';

  const app = document.getElementById('app');
  const screens = Array.from(document.querySelectorAll('.screen'));
  const railLinks = Array.from(document.querySelectorAll('.screen-link'));
  const tabs = Array.from(document.querySelectorAll('.tab'));
  const SUB_SCREENS = new Set(['quiz', 'written', 'affairs', 'result']);
  const reduceMotion = window.matchMedia('(prefers-reduced-motion: reduce)');

  let currentScreen = 'home';

  /* ------------------------------------------------------------
     Navigation
     ------------------------------------------------------------ */
  function setScreen(name, options = {}) {
    const target = document.getElementById(`screen-${name}`);
    if (!target) return;

    app.scrollTop = 0;
    app.scrollLeft = 0;
    currentScreen = name;
    screens.forEach((screen) => screen.classList.toggle('is-active', screen === target));

    const isSub = SUB_SCREENS.has(name);
    app.classList.toggle('is-sub', isSub);

    railLinks.forEach((link) => {
      const active = link.dataset.go === name;
      link.classList.toggle('is-active', active);
      if (active) link.setAttribute('aria-current', 'page');
      else link.removeAttribute('aria-current');
    });

    tabs.forEach((tab) => {
      const active = !isSub && tab.dataset.go === name;
      tab.classList.toggle('is-active', active);
      if (active) tab.setAttribute('aria-current', 'page');
      else tab.removeAttribute('aria-current');
    });

    const scroller = target.querySelector('.screen__scroll');
    if (scroller) scroller.scrollTop = 0;

    if (name !== 'quiz') stopQuizTimer();

    if (options.focus !== false) {
      window.requestAnimationFrame(() => target.focus({ preventScroll: true }));
    }
  }

  /* ------------------------------------------------------------
     Toast
     ------------------------------------------------------------ */
  const toast = document.getElementById('toast');
  const toastText = document.getElementById('toastText');
  let toastTimer = null;

  function showToast(message) {
    if (!message) return;
    toastText.textContent = message;
    toast.classList.add('is-visible');
    window.clearTimeout(toastTimer);
    toastTimer = window.setTimeout(() => toast.classList.remove('is-visible'), 2800);
  }

  /* ------------------------------------------------------------
     Bookmarks
     ------------------------------------------------------------ */
  function toggleBookmark(button) {
    const saved = button.getAttribute('aria-pressed') !== 'true';
    button.setAttribute('aria-pressed', String(saved));
    button.classList.toggle('is-saved', saved);
    const label = saved ? 'Remove bookmark' : 'Save article';
    button.setAttribute('aria-label', label);
    showToast(saved ? 'Saved to your questions.' : 'Removed from saved questions.');
  }

  /* ------------------------------------------------------------
     Quiz engine
     ------------------------------------------------------------ */
  const quizQuestions = [
    {
      tag: 'Paper I · General Awareness',
      question: 'Which body regulates telecom services in Nepal?',
      options: ['Nepal Telecom', 'Nepal Telecommunications Authority', 'Public Service Commission', 'Ministry of Communication'],
      correct: 1,
      explanation: 'The Nepal Telecommunications Authority (NTA) is the sector regulator. Nepal Telecom is a service provider; the Public Service Commission runs civil-service exams.',
      source: 'General Awareness · Telecom institutions'
    },
    {
      tag: 'Paper I · Mathematics',
      question: 'A handset priced at NPR 2,500 is sold at a 20% discount. What is the selling price?',
      options: ['NPR 1,800', 'NPR 2,000', 'NPR 2,200', 'NPR 2,500'],
      correct: 1,
      explanation: '20% of NPR 2,500 is NPR 500. The selling price is 2,500 − 500 = NPR 2,000.',
      source: 'Mathematics · Percentage'
    },
    {
      tag: 'Paper I · Governance',
      question: 'How many provinces are there in Nepal?',
      options: ['Five', 'Six', 'Seven', 'Eight'],
      correct: 2,
      explanation: 'Nepal has seven provinces under the federal structure established by the Constitution of Nepal, 2072.',
      source: 'Constitution of Nepal · Federal structure'
    }
  ];

  const quizTag = document.getElementById('quizTag');
  const quizQuestion = document.getElementById('quizQuestion');
  const optionList = document.getElementById('optionList');
  const quizProgress = document.getElementById('quizProgress');
  const quizProgressFill = document.getElementById('quizProgressFill');
  const quizProgressText = document.getElementById('quizProgressText');
  const quizTimer = document.getElementById('quizTimer');
  const explanation = document.getElementById('explanation');
  const explanationIcon = document.getElementById('explanationIcon');
  const explanationTitle = document.getElementById('explanationTitle');
  const explanationText = document.getElementById('explanationText');
  const explanationSource = document.getElementById('explanationSource');
  const quizHint = document.getElementById('quizHint');
  const quizAction = document.getElementById('quizAction');

  let quizIndex = 0;
  let quizSelected = null;
  let quizChecked = false;
  let quizCorrect = 0;
  let quizTimeLeft = 522;
  let quizTimerId = null;

  function formatTime(seconds) {
    const safe = Math.max(0, seconds);
    return `${String(Math.floor(safe / 60)).padStart(2, '0')}:${String(safe % 60).padStart(2, '0')}`;
  }

  function updateTimer() {
    quizTimer.textContent = formatTime(quizTimeLeft);
    quizTimer.style.color = quizTimeLeft <= 60 ? 'var(--red)' : '';
  }

  function stopQuizTimer() {
    if (quizTimerId) {
      window.clearInterval(quizTimerId);
      quizTimerId = null;
    }
  }

  function startQuizTimer() {
    stopQuizTimer();
    quizTimerId = window.setInterval(() => {
      if (currentScreen !== 'quiz') return;
      quizTimeLeft -= 1;
      updateTimer();
      if (quizTimeLeft <= 0) finishQuiz(true);
    }, 1000);
  }

  function renderQuestion() {
    const q = quizQuestions[quizIndex];
    quizTag.textContent = q.tag;
    quizQuestion.textContent = q.question;
    optionList.innerHTML = '';

    q.options.forEach((option, index) => {
      const button = document.createElement('button');
      button.type = 'button';
      button.className = 'option';
      button.setAttribute('role', 'radio');
      button.setAttribute('aria-checked', 'false');
      button.setAttribute('aria-label', `Option ${String.fromCharCode(65 + index)}: ${option}`);

      const letter = document.createElement('span');
      letter.className = 'option__letter';
      letter.textContent = String.fromCharCode(65 + index);

      const label = document.createElement('span');
      label.textContent = option;

      button.append(letter, label);
      button.addEventListener('click', () => selectOption(index));
      optionList.append(button);
    });

    quizSelected = null;
    quizChecked = false;
    quizAction.disabled = true;
    quizAction.textContent = 'Check answer';
    quizHint.textContent = 'Choose one answer, then check it.';
    explanation.hidden = true;
    explanation.className = 'explanation';

    const quizDots = Array.from(document.querySelectorAll('.quiz-dots span'));
    quizDots.forEach((dot, index) => dot.classList.toggle('is-current', index === quizIndex));
    const dotGroup = document.querySelector('.quiz-dots');
    if (dotGroup) dotGroup.setAttribute('aria-label', `Question ${quizIndex + 1} of ${quizQuestions.length}`);

    const progress = ((quizIndex + 1) / quizQuestions.length) * 100;
    quizProgressFill.style.width = `${progress}%`;
    quizProgress.setAttribute('aria-valuemax', String(quizQuestions.length));
    quizProgress.setAttribute('aria-valuenow', String(quizIndex + 1));
    quizProgressText.textContent = `${quizIndex + 1} of ${quizQuestions.length}`;
    updateTimer();
  }

  function selectOption(index) {
    if (quizChecked) return;
    quizSelected = index;
    Array.from(optionList.children).forEach((option, optionIndex) => {
      const selected = optionIndex === index;
      option.classList.toggle('is-selected', selected);
      option.setAttribute('aria-checked', String(selected));
    });
    quizAction.disabled = false;
    quizHint.textContent = 'Ready when you are.';
  }

  function checkAnswer() {
    if (quizSelected === null || quizChecked) return;
    quizChecked = true;
    const q = quizQuestions[quizIndex];
    const isCorrect = quizSelected === q.correct;
    if (isCorrect) quizCorrect += 1;

    Array.from(optionList.children).forEach((option, index) => {
      option.disabled = true;
      option.classList.remove('is-selected');
      if (index === q.correct) option.classList.add('is-correct');
      if (index === quizSelected && !isCorrect) option.classList.add('is-wrong');
      option.setAttribute('aria-checked', String(index === quizSelected));

      if (index === q.correct || (index === quizSelected && !isCorrect)) {
        const mark = document.createElement('span');
        mark.className = 'option__mark';
        mark.setAttribute('aria-hidden', 'true');
        mark.innerHTML = `<svg class="icon"><use href="#${index === q.correct ? 'i-check' : 'i-x'}"></use></svg>`;
        option.append(mark);
      }
      if (index === q.correct) option.setAttribute('aria-label', `Correct answer: ${q.options[index]}`);
      else if (index === quizSelected) option.setAttribute('aria-label', `Your answer, incorrect: ${q.options[index]}`);
    });

    explanation.hidden = false;
    explanation.className = `explanation ${isCorrect ? 'is-correct' : 'is-wrong'}`;
    explanationIcon.setAttribute('href', isCorrect ? '#i-check-circle' : '#i-alert-circle');
    explanationTitle.textContent = isCorrect ? 'Correct' : 'Not quite';
    explanationText.textContent = q.explanation;
    explanationSource.textContent = q.source;

    quizHint.textContent = isCorrect
      ? 'One mark in the bank. Read the why, then continue.'
      : `Correct answer is ${String.fromCharCode(65 + q.correct)}. Read the why below.`;
    quizAction.disabled = false;
    quizAction.textContent = quizIndex === quizQuestions.length - 1 ? 'Finish set' : 'Next question';

    window.setTimeout(() => {
      if (currentScreen !== 'quiz') return;
      const quizScroller = explanation.closest('.screen__scroll');
      if (!quizScroller) return;
      const scrollerRect = quizScroller.getBoundingClientRect();
      const explanationRect = explanation.getBoundingClientRect();
      const contentOffset = quizScroller.scrollTop + (explanationRect.top - scrollerRect.top);
      quizScroller.scrollTo({
        top: Math.max(0, contentOffset - 255),
        behavior: reduceMotion.matches ? 'auto' : 'smooth'
      });
    }, 140);
  }

  function advanceQuiz() {
    if (!quizChecked) return;
    if (quizIndex >= quizQuestions.length - 1) {
      finishQuiz(false);
      return;
    }
    quizIndex += 1;
    renderQuestion();
    const resultScroller = document.querySelector('#screen-quiz .screen__scroll');
    if (resultScroller) resultScroller.scrollTop = 0;
  }

  function startQuiz() {
    quizIndex = 0;
    quizCorrect = 0;
    quizTimeLeft = 522;
    stopQuizTimer();
    renderQuestion();
    startQuizTimer();
  }

  function finishQuiz(timedOut) {
    stopQuizTimer();
    setScreen('practice');
    const prefix = timedOut ? 'Time is up.' : 'Set complete.';
    showToast(`${prefix} ${quizCorrect} of ${quizQuestions.length} correct.`);
  }

  quizAction.addEventListener('click', () => {
    if (quizChecked) advanceQuiz();
    else checkAnswer();
  });

  optionList.addEventListener('keydown', (event) => {
    if (!['ArrowDown', 'ArrowRight', 'ArrowUp', 'ArrowLeft'].includes(event.key)) return;
    const options = Array.from(optionList.querySelectorAll('.option:not([disabled])'));
    if (!options.length) return;
    event.preventDefault();
    const currentIndex = options.indexOf(document.activeElement);
    const direction = event.key === 'ArrowDown' || event.key === 'ArrowRight' ? 1 : -1;
    const nextIndex = currentIndex < 0
      ? 0
      : (currentIndex + direction + options.length) % options.length;
    options[nextIndex].focus();
  });

  /* ------------------------------------------------------------
     Explore filters
     ------------------------------------------------------------ */
  const pathSearch = document.getElementById('pathSearch');
  const pathEmpty = document.getElementById('pathEmpty');
  const pathCards = Array.from(document.querySelectorAll('.path-card'));
  const examChips = Array.from(document.querySelectorAll('[data-filter-exam]'));
  let activeExam = 'all';

  function applyPathFilters() {
    const query = (pathSearch.value || '').trim().toLowerCase();
    let visible = 0;

    pathCards.forEach((card) => {
      const matchesExam = activeExam === 'all' || card.dataset.pathExam === activeExam;
      const haystack = `${card.dataset.pathName || ''} ${card.textContent || ''}`.toLowerCase();
      const matchesQuery = !query || haystack.includes(query);
      const show = matchesExam && matchesQuery;
      card.hidden = !show;
      if (show) visible += 1;
    });

    pathEmpty.hidden = visible !== 0;
  }

  examChips.forEach((chip) => {
    chip.addEventListener('click', () => {
      activeExam = chip.dataset.filterExam;
      examChips.forEach((item) => item.classList.toggle('is-active', item === chip));
      applyPathFilters();
    });
  });

  if (pathSearch) {
    pathSearch.addEventListener('input', applyPathFilters);
  }

  /* ------------------------------------------------------------
     Current affairs filters
     ------------------------------------------------------------ */
  const affairChips = Array.from(document.querySelectorAll('[data-filter-affairs]'));
  const affairItems = Array.from(document.querySelectorAll('[data-affair]'));
  const affairsEmpty = document.getElementById('affairsEmpty');

  affairChips.forEach((chip) => {
    chip.addEventListener('click', () => {
      const filter = chip.dataset.filterAffairs;
      affairChips.forEach((item) => item.classList.toggle('is-active', item === chip));
      let visible = 0;
      affairItems.forEach((item) => {
        const show = filter === 'all' || item.dataset.affair === filter;
        item.hidden = !show;
        if (show) visible += 1;
      });
      if (affairsEmpty) affairsEmpty.hidden = visible !== 0;
    });
  });

  /* ------------------------------------------------------------
     Mock test tabs
     ------------------------------------------------------------ */
  const testTabs = Array.from(document.querySelectorAll('[data-test-tab]'));
  testTabs.forEach((tab) => {
    tab.addEventListener('click', () => {
      const key = tab.dataset.testTab;
      testTabs.forEach((item) => {
        const active = item === tab;
        item.classList.toggle('is-active', active);
        item.setAttribute('aria-selected', String(active));
      });
      const paperTwo = document.getElementById('paperTwoTests');
      const paperOne = document.getElementById('paperOneTests');
      if (paperTwo) paperTwo.hidden = key !== 'paper-two';
      if (paperOne) paperOne.hidden = key !== 'paper-one';
    });
  });

  /* ------------------------------------------------------------
     Written practice + AI evaluator (prototype)
     ------------------------------------------------------------ */
  const writtenAnswer = document.getElementById('writtenAnswer');
  const writtenWords = document.getElementById('writtenWords');
  const writtenAction = document.getElementById('writtenAction');
  const writtenHint = document.getElementById('writtenHint');
  const modelAnswer = document.getElementById('modelAnswer');
  const compareModel = document.getElementById('compareModel');
  const aiResult = document.getElementById('aiResult');
  const aiLoading = document.getElementById('aiLoading');
  const aiScore = document.getElementById('aiScore');
  const aiMax = document.getElementById('aiMax');
  const aiVerdict = document.getElementById('aiVerdict');
  const aiRubric = document.getElementById('aiRubric');
  const aiWorked = document.getElementById('aiWorked');
  const aiSharpen = document.getElementById('aiSharpen');
  const MIN_WORDS = 8;
  const rubricPoints = [
    {
      label: 'Bandwidth comparison',
      weight: 1,
      test: (text) => /bandwidth|spectrum|bit rate|bitrate|channel/.test(text),
      worked: 'You compared bandwidth and the channel trade-off.',
      sharpen: 'Add a direct bandwidth comparison: analog channel versus digital bit rate.'
    },
    {
      label: 'Noise immunity',
      weight: 1,
      test: (text) => /noise|interference|regenerat|error correction/.test(text),
      worked: 'You explained why digital regeneration resists noise.',
      sharpen: 'Explain how noise affects analog signals and why digital pulses can be regenerated.'
    },
    {
      label: 'Trade-off',
      weight: 1,
      test: (text) => /simple|complex|hardware|cost|adc|dac|compress|flexib/.test(text),
      worked: 'You named a real implementation trade-off.',
      sharpen: 'Name a trade-off: hardware complexity, cost, compression or flexibility.'
    },
    {
      label: 'Example',
      weight: 1,
      test: (text) => /radio|telephone|fibre|fiber|voip|mobile|wifi|optical|broadcast/.test(text),
      worked: 'You grounded the answer with a valid example.',
      sharpen: 'Add one concrete example for each system — e.g. analog radio and optical fibre.'
    },
    {
      label: 'Clarity & structure',
      weight: 1,
      test: (text) => /analog[\s\S]*digital|digital[\s\S]*analog|while|whereas|overall|compare|compared/.test(text),
      worked: 'You structured the answer as a direct comparison.',
      sharpen: 'Use a clear comparison structure: point, contrast, example.'
    }
  ];

  let writtenEvaluated = false;
  let evaluationTimer = null;

  function wordCount(value) {
    const trimmed = value.trim();
    return trimmed ? trimmed.split(/\s+/).length : 0;
  }

  function writtenHintText(count) {
    return count < MIN_WORDS
      ? `Write at least ${MIN_WORDS} words to unlock AI evaluation.`
      : 'Ready when you are. The AI marks four rubric points.';
  }

  function resetAiReview() {
    writtenEvaluated = false;
    window.clearTimeout(evaluationTimer);
    if (aiResult) aiResult.hidden = true;
    if (aiLoading) aiLoading.hidden = true;
    if (modelAnswer) modelAnswer.hidden = true;
    if (compareModel) compareModel.textContent = 'Compare with model answer';
    const count = writtenAnswer ? wordCount(writtenAnswer.value) : 0;
    if (writtenAction) {
      writtenAction.textContent = 'Evaluate with AI';
      writtenAction.disabled = count < MIN_WORDS;
    }
    if (writtenHint) writtenHint.textContent = writtenHintText(count);
  }

  function scrollToInWrittenScreen(element) {
    const scroller = element.closest('.screen__scroll');
    if (!scroller) return;
    const scrollerRect = scroller.getBoundingClientRect();
    const elementRect = element.getBoundingClientRect();
    const contentOffset = scroller.scrollTop + (elementRect.top - scrollerRect.top);
    window.setTimeout(() => {
      scroller.scrollTo({
        top: Math.max(0, contentOffset - 110),
        behavior: reduceMotion.matches ? 'auto' : 'smooth'
      });
    }, 80);
  }

  function evaluateWrittenAnswer() {
    if (!writtenAnswer || !aiResult) return;
    const text = writtenAnswer.value.trim();
    const count = wordCount(text);
    if (count < MIN_WORDS) {
      if (writtenHint) writtenHint.textContent = writtenHintText(count);
      return;
    }

    writtenEvaluated = false;
    writtenAction.disabled = true;
    writtenAction.textContent = 'Evaluating…';
    if (writtenHint) writtenHint.textContent = 'Reading your answer against the rubric…';
    aiResult.hidden = true;
    modelAnswer.hidden = true;
    compareModel.textContent = 'Compare with model answer';
    aiLoading.hidden = false;
    window.clearTimeout(evaluationTimer);

    evaluationTimer = window.setTimeout(() => {
      const lower = text.toLowerCase();
      const results = rubricPoints.map((point) => ({ ...point, hit: point.test(lower) }));
      const score = results.reduce((total, point) => total + (point.hit ? point.weight : 0), 0);

      aiScore.textContent = String(score);
      const verdicts = {
        5: 'Full marks. Clear comparison, all five rubric points covered.',
        4: 'Strong answer. One rubric point is thin — add a direct bandwidth comparison.',
        3: 'You have the core idea. Cover the missing rubric points and add one concrete example.',
        2: 'A start. Compare both systems directly and add one valid example.',
        1: 'A start. Name both systems and give one clear difference.',
        0: 'Write a direct comparison first: bandwidth, noise, trade-off and example.'
      };
      const totalMarks = rubricPoints.reduce((sum, point) => sum + point.weight, 0);
      aiMax.textContent = `/${totalMarks}`;
      aiVerdict.textContent = verdicts[score];

      aiRubric.innerHTML = '';
      results.forEach((point) => {
        const row = document.createElement('div');
        row.className = 'rubric-row';
        const mark = document.createElement('span');
        mark.className = `rubric-mark ${point.hit ? 'is-hit' : 'is-miss'}`;
        mark.setAttribute('aria-hidden', 'true');
        mark.innerHTML = `<svg class="icon"><use href="#${point.hit ? 'i-check' : 'i-alert-circle'}"></use></svg>`;
        const label = document.createElement('span');
        label.textContent = point.label;
        const scoreLabel = document.createElement('b');
        scoreLabel.textContent = `${point.hit ? point.weight : 0}/1`;
        row.append(mark, label, scoreLabel);
        aiRubric.append(row);
      });

      const worked = results.filter((point) => point.hit).map((point) => point.worked);
      const sharpen = results.filter((point) => !point.hit).map((point) => point.sharpen);
      aiWorked.textContent = worked.length ? worked.join(' ') : 'You made a start — now name the two systems and their main difference.';
      aiSharpen.textContent = sharpen.length ? sharpen.join(' ') : 'Nothing major. Keep the answer this tight in the exam.';

      aiLoading.hidden = true;
      aiResult.hidden = false;
      writtenEvaluated = true;
      writtenAction.disabled = false;
      writtenAction.textContent = 'Save review';
      writtenHint.textContent = 'AI feedback is a study aid. Save the review when you are done.';
      scrollToInWrittenScreen(aiResult);
    }, 900);
  }

  if (writtenAnswer && writtenWords) {
    writtenAnswer.addEventListener('input', () => {
      const count = wordCount(writtenAnswer.value);
      writtenWords.textContent = `${count} word${count === 1 ? '' : 's'}`;
      if (writtenEvaluated) resetAiReview();
      else {
        writtenAction.disabled = count < MIN_WORDS;
        writtenHint.textContent = writtenHintText(count);
      }
    });
  }

  if (writtenAction) {
    writtenAction.addEventListener('click', () => {
      if (!writtenEvaluated) evaluateWrittenAnswer();
      else {
        showToast('Written review saved.');
        setScreen('practice');
      }
    });
  }

  if (compareModel) {
    compareModel.addEventListener('click', () => {
      const showing = modelAnswer.hidden;
      modelAnswer.hidden = !showing;
      compareModel.textContent = showing ? 'Hide model answer' : 'Compare with model answer';
      if (showing) scrollToInWrittenScreen(modelAnswer);
    });
  }

  /* ------------------------------------------------------------
     Result review accordion
     ------------------------------------------------------------ */
  const reviewToggle = document.getElementById('reviewToggle');
  const answerReview = document.getElementById('answerReview');
  if (reviewToggle && answerReview) {
    reviewToggle.addEventListener('click', () => {
      const isOpen = reviewToggle.getAttribute('aria-expanded') === 'true';
      reviewToggle.setAttribute('aria-expanded', String(!isOpen));
      answerReview.hidden = isOpen;
      const chevron = reviewToggle.querySelector('.chevron');
      if (chevron) chevron.classList.toggle('is-open', !isOpen);
    });
  }

  /* ------------------------------------------------------------
     Study reminder switch
     ------------------------------------------------------------ */
  document.querySelectorAll('.switch').forEach((switchButton) => {
    switchButton.addEventListener('click', () => {
      const on = switchButton.getAttribute('aria-checked') === 'true';
      switchButton.setAttribute('aria-checked', String(!on));
      showToast(!on ? 'Study reminders on.' : 'Study reminders paused.');
    });
  });

  /* ------------------------------------------------------------
     Theme
     ------------------------------------------------------------ */
  const themeToggle = document.getElementById('themeToggle');
  const themeIcon = document.getElementById('themeIcon');
  const themeLabel = document.getElementById('themeLabel');
  const themeMeta = document.querySelector('meta[name="theme-color"]');

  function syncThemeControls() {
    const dark = app.dataset.theme === 'dark';
    if (themeIcon) themeIcon.setAttribute('href', dark ? '#i-sun' : '#i-moon');
    if (themeLabel) themeLabel.textContent = dark ? 'Day study mode' : 'Night study mode';
    if (themeToggle) {
      themeToggle.setAttribute('aria-pressed', String(dark));
      themeToggle.setAttribute('aria-label', dark ? 'Switch to day study mode' : 'Switch to night study mode');
    }
    if (themeMeta) themeMeta.setAttribute('content', dark ? '#11171d' : '#f3efe5');
  }

  try {
    const hasThemeParam = new URLSearchParams(window.location.search).has('theme');
    const storedTheme = window.localStorage.getItem('loksewa-theme');
    if (!hasThemeParam && (storedTheme === 'dark' || storedTheme === 'light')) app.dataset.theme = storedTheme;
  } catch (error) {
    /* Local storage can be unavailable in a sandboxed preview. */
  }
  syncThemeControls();

  if (themeToggle) {
    themeToggle.addEventListener('click', () => {
      const next = app.dataset.theme === 'dark' ? 'light' : 'dark';
      app.dataset.theme = next;
      try {
        window.localStorage.setItem('loksewa-theme', next);
      } catch (error) {
        /* Ignore storage failures. */
      }
      syncThemeControls();
    });
  }

  /* ------------------------------------------------------------
     Global click / shortcut handling
     ------------------------------------------------------------ */
  document.addEventListener('click', (event) => {
    const target = event.target instanceof Element ? event.target : null;
    if (!target) return;

    const goElement = target.closest('[data-go]');
    if (goElement) {
      const destination = goElement.dataset.go;
      if (goElement.hasAttribute('data-start-quiz')) startQuiz();
      setScreen(destination);
      return;
    }

    const bookmarkElement = target.closest('[data-bookmark]');
    if (bookmarkElement) {
      toggleBookmark(bookmarkElement);
      return;
    }

    const toastElement = target.closest('[data-toast]');
    if (toastElement) {
      showToast(toastElement.dataset.toast);
      return;
    }

    const pathCard = target.closest('.path-card');
    if (pathCard) {
      const title = pathCard.querySelector('h3') ? pathCard.querySelector('h3').textContent.trim() : 'This path';
      showToast(`${title} selected — course screen comes next.`);
    }
  });

  document.addEventListener('keydown', (event) => {
    if ((event.metaKey || event.ctrlKey) && event.key.toLowerCase() === 'k') {
      event.preventDefault();
      if (currentScreen !== 'explore') setScreen('explore');
      window.setTimeout(() => {
        if (pathSearch) pathSearch.focus();
      }, reduceMotion.matches ? 0 : 280);
    }
  });

  /* ------------------------------------------------------------
     Init
     ------------------------------------------------------------ */
  renderQuestion();

  const params = new URLSearchParams(window.location.search);
  const requestedScreen = params.get('screen');
  if (requestedScreen === 'quiz') startQuiz();
  if (requestedScreen && document.getElementById(`screen-${requestedScreen}`)) {
    setScreen(requestedScreen, { focus: false });
  } else {
    setScreen('home', { focus: false });
  }

  const requestedTheme = params.get('theme');
  if (requestedTheme === 'dark' || requestedTheme === 'light') {
    app.dataset.theme = requestedTheme;
    syncThemeControls();
  }

})();
