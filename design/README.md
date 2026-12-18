# NTC Level 7 — Electronics & Communication design

An interactive, self-contained design prototype for **LokSewa Path**, focused on
the **NTC Level 7 Telecom Engineer (Electronics & Communication)** exam.

**Open:** [`index.html`](index.html) in any modern browser.
No build step or server is required; fonts are self-hosted.

---

## The short answer on “plan first?”

Yes — **plan first, but keep it thin.** A long specification before the first
screen is usually wasted; a short product brief is not. We used this sequence:

1. Lock the audience, official syllabus, screens and flows.
2. Set the visual direction and tokens.
3. Design the HTML as a thinking tool.
4. Use the finished screens to decide the remaining product and engineering
   questions: content workflow, AI evaluation, language and offline.

The design is intentionally opinionated so those conversations have something
real to react to.

---

## Official syllabus scope

The latest NTC syllabus is saved and mapped in:

- **[Coverage map](../content/ntc-level7/coverage-map.md)** — every paper, section,
  unit, question type and app surface.
- **[Structured syllabus](../content/ntc-level7/syllabus.json)** — machine-readable.
- **[Official PDF](research/ntc-level7/electronics-syllabus.pdf)** and
  extracted text.

### Exam scheme

**Paper I — General Awareness, Management & Institutional Awareness Test**
- **50 MCQs × 1 mark = 50** — 45 minutes.
- **6 short answers × 5 + 2 long answers × 10 = 50** — 1 hour 30 minutes.
- **Total 100 marks · 2 hours 15 minutes · pass 40.**
- Section A: General Awareness (30 MCQs) + Mathematics & Statistics (20 MCQs).
- Section B: Management & Marketing, Project & Financial Management,
  Institutional Knowledge & Laws.

**Paper II — Technical Subject (Electronics & Communication)**
- **4 short answers × 5 = 20.**
- **8 long answers × 10 = 80.**
- **Total 100 marks · 3 hours · pass 40 · fully written.**
- Section A: Units 1–5 (2 short + 4 long).
- Section B: Units 6–9 (2 short + 4 long).

**Other rules**
- **20% of the question mark is deducted for each wrong MCQ.** An unanswered
  question is not penalised.
- MCQ answers must be capital letters A/B/C/D; calculators are not allowed.
- Interview: 30 marks.

> Paper II has **no MCQs**. The objective drill in this app is Paper I only.
> Verify the current notice/cycle before production; the prototype’s dates,
> scores and content are samples.

---

## What is in the prototype

| Screen | What it demonstrates |
|---|---|
| **01 Home** | NTC Level 7 target, two-paper syllabus ring, Paper II written focus, telecom briefing, streak |
| **02 Explore** | NTC stream picker, 5 Paper I units, 9 Paper II units, free library |
| **03 Practice** | Paper I MCQ mix, Paper II written entry, continue card, weak-topic diagnosis |
| **04 Objective drill** | Paper I objective practice, timer, negative-marking reminder, check answer |
| **05 Answer explained** | Correct/wrong feedback with source-cited explanation |
| **06 Written prompt** | 5-mark Paper II short-answer prompt, writing area, word count |
| **07 AI review** | AI score out of 5, five-point rubric, strengths, gaps, model-answer compare |
| **08 Mock tests** | Paper I / Paper II tabs with the official question mix and pass mark |
| **09 Test result** | Paper II written analysis: short/long split, pass mark, AI-scored review |
| **10 Current affairs** | Telecom/policy/security briefing for Paper I awareness |
| **11 Profile** | Two-paper progress, streak, free-study card, settings |
| **12 Night mode** | The full token set in a warm, low-glare theme |

### Interactions that actually work

- Navigate the five tabs and the desktop screen rail.
- Switch between day and night study mode (persisted).
- Filter NTC streams by chip and text search; see an empty state.
- Filter telecom current-affairs stories by category; toggle bookmarks.
- Start a 3-question Paper I objective drill, select an option, check it, read the
  source-cited explanation and advance.
- Open the written prompt, type an answer, evaluate it with AI, inspect the
  rubric, compare the model answer and save the review.
- Switch Paper II / Paper I mock tabs; open a completed Paper II analysis;
  expand the written-answer review.
- Toggle study reminders; trigger prototype toasts for planned features.
- Open any screen directly:
  `index.html?screen=explore`, `?screen=quiz`, `?screen=written`,
  `?screen=result`, `?theme=dark`.

### Free by design

There is **no membership, subscription, paywall or locked drill** in this
product. Every track, subject shelf, mock, model answer and digest is open. The
Profile screen says: *“Everything is open. No membership. No paywall.”*

---

## Coverage map

The official syllabus is broken down in
**[coverage map](../content/ntc-level7/coverage-map.md)**.

It maps:

- Paper I Section A: General Awareness (30 MCQs) + Mathematics & Statistics
  (20 MCQs).
- Paper I Section B: Management & Marketing, Project & Financial Management,
  Institutional Knowledge & Laws.
- Paper II Section A: Electronic Devices; EM Field & Waves; Control Systems;
  Signal Analysis; Analog & Digital Communications.
- Paper II Section B: Telecommunications & Advanced Communications; Optical &
  Wireless; Basic Electricity; ICT.

The current prototype covers the **5-mark written short answer** end to end.
The next coverage increments are:

1. **10-mark long-answer AI review** — 8 long answers in Paper II.
2. **Paper I written practice** — management, project/financial and
   institutional-law prompts.
3. **Full Paper I mock** — 50 MCQ + 6 short + 2 long, with negative marking.
4. **Full Paper II mock** — 4 short + 8 long, with written-answer review.
5. **Syllabus confidence tracker** — unit-level coverage, not just percentages.

Full Paper I / Paper II timed engines are not built in this HTML prototype.

---

## Design direction

**“The study desk, not the arcade.”**

Warm paper (`#F3EFE5`), deep ink (`#17212B`), Nepali crimson (`#AE2337`), a
little gold. Fraunces for display and numerals, Manrope for UI, Mukta for
Devanagari. Thin rules, soft dot-grid paper texture and restrained shadows.

Why this direction:

- NTC aspirants are adults preparing for a high-stakes technical exam, often
  after work. The interface should lower anxiety, not add game noise.
- The exam is text- and problem-heavy. A reading-first type system matters more
  than decorative illustration.
- Paper I is objective + written; Paper II is fully written. The design makes
  that split visible instead of treating the whole exam as a quiz.
- Negative marking is surfaced honestly; written practice and AI feedback are
  first-class, not an afterthought.
- A subtle signal motif and telecom vocabulary make the NTC focus tangible
  without using official NTC branding.
- Free access is part of the product promise — there is no upsell competing with
  the next study action.
- AI feedback carries a study-aid disclaimer and a model-answer comparison.

Full tokens, component specs, accessibility notes and Android implementation
guidance: [`../design-system/loksewa-path/MASTER.md`](../design-system/loksewa-path/MASTER.md).

---

## What was intentionally left out of v0.1

- A full unit-detail / topic browser (subject cards currently toast).
- An article reader (saves and filters work; the reader is next).
- Full 2h15 Paper I and 3h Paper II engines.
- 10-mark long-answer practice and AI review.
- Automated or human evaluation of Paper I written answers; the AI review is
  currently designed for the 5-mark short answer.
- Accounts, sync, push notifications and offline downloads.
- Production question banks, official exam dates, cut-offs or vacancies.
- A full Nepali UI toggle.
- Backend, CMS or analytics.
- **No membership, subscription, paywall, billing or locked content — by design.**

All names, articles, scores and counts are **sample content for design review**.

### AI evaluator caveat

The HTML prototype **simulates** the evaluator with a deterministic five-point
keyword rubric. Production needs an LLM endpoint behind a backend, a validated
rubric/prompt, moderation, privacy/consent, cost controls and a fallback to the
model answer.

---

## Recommended next planning pass

1. **Exam cycle/notice:** which specific NTC notice are we targeting? Confirm
   dates and the application timeline.
2. **Content workflow:** who authors and verifies the 50 MCQ bank, written model
   answers, law references and current affairs?
3. **AI evaluation contract:** provider/model, rubric version, scoring policy,
   confidence threshold, moderation, privacy/consent, cost and fallback.
4. **Long-answer mode:** 10-mark rubric, diagrams/equations handling, partial
   credit and model-answer structure.
5. **Language:** English-first with Nepali content, or full bilingual at launch?
6. **Offline scope:** questions, model answers, digests and full papers?
7. **Account/sync:** local-first or optional sign-in?
8. **v1 success metric:** daily sessions, written prompts evaluated, completed
   papers, or retention.

Then implement in this order:

1. Compose foundation: tokens, typography, navigation, shared components,
   preview/demo mode.
2. Home + Explore + Practice with the NTC content model.
3. Paper I objective player + attempt history + negative marking.
4. Paper II written practice + 5-mark AI review + long-answer mode.
5. Paper I / Paper II mock engines + result analytics.
6. Telecom current affairs + offline digest.
7. Accessibility/device QA (TalkBack, large fonts, 320–430 dp, night mode).

Define `exam → paper → section → unit → topic → question → answer/explanation`
and the attempt record before building screens. For written practice, define
`prompt → rubric → model answer → user response → AI review`.

---

## Files

```
design/
  index.html              app shell, 9 screens + AI written states + night mode
  styles.css              tokens, components, layouts, responsive rules
  app.js                  navigation, objective quiz, AI written review, filters, theme
  fonts/                  self-hosted Fraunces, Manrope and Mukta (woff2)
  fonts.css               local @font-face rules
  previews/               retina screen captures (390 × 844 @2x)
  preview-desktop.png     1440 × 1000 review desk with the phone frame
  contact-sheet.png       labelled overview of every screen
  qa-check.mjs            headless interaction test (30 checks)
  capture-previews.mjs    deterministic preview capture script
  research/ntc-level7/    official syllabus PDF, extracted text, scheme image
  README.md               this file

content/ntc-level7/
  syllabus.json           structured official syllabus
  coverage-map.md         paper/unit/screen coverage and content targets

design-system/loksewa-path/MASTER.md   reviewed design system + Compose notes
```

### Verification

- Headless Chrome interaction suite: **30/30 checks passing**, no uncaught
  exceptions and no error-level console logs.
- Captured at 390 × 844 with device pixel ratio 2; desktop reviewed at
  1440 × 1000; light and night themes checked.
- Key text, muted text, tinted labels and button states meet 4.5:1 contrast.
- Not yet tested on a physical Android device or with TalkBack.

Run:

```bash
node design/qa-check.mjs
node design/capture-previews.mjs
```

The scripts require Node.js and Google Chrome. They use an isolated browser
profile in the system temp directory.
