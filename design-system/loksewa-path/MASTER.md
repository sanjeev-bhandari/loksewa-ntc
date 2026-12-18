# LokSewa Path — NTC Level 7 Design System

**Status:** Reviewed v0.3 · 2026-12-09
**Product:** Android-first NTC Level 7 preparation companion
**Active track:** NTC Level 7 — Telecom Engineer (Electronics & Communication)
**Access model:** Free. No membership, subscription or paywall.
**Prototype:** [`design/index.html`](../../design/index.html)
**Reviewed screenshots:** [`design/previews/`](../../design/previews/)

> The automated first pass suggested a claymorphism / kids-education palette
> (Baloo 2, Comic Neue, indigo + orange). It was rejected after review: NTC
> aspirants are adults preparing for a high-stakes technical exam, often after
> work. This Master records the curated direction actually used.

---

## 1. Product context

| Item | Decision |
|---|---|
| Primary audience | Nepali engineering graduates preparing for NTC Level 7 |
| Primary track | Telecom Engineer (Electronics & Communication) |
| Other tracks | Computer, Electrical, Civil, Mechanical — same shell, different Paper II |
| Primary devices | Mid-range Android phones, portrait, one-handed use |
| Context | Short focused sessions after work; longer written practice on weekends |
| Core jobs | Know what to study today; drill Paper I MCQs; practise and AI-evaluate 5/10-mark written answers; understand two-paper progress; sit full papers |
| Languages | English UI first; Nepali brand, exam names and content. Full Nepali UI planned |
| Tone | Calm, exact, adult, aspirational. Never childish, never guilt-driven |
| Access | Free. No trial, no upgrade, no locked drill, no billing states |

### Product promise

> Two papers. One clear plan for today.

### Design principles

> **The study desk, not the arcade.**
> No confetti, no mascots, no streak guilt. Progress is shown as a record, not a
> slot machine.

> **The next study action is never behind a paywall.**
> There is no membership system. The free library, model answers, mocks and
> digests are part of the product, not an upsell.

> **AI feedback is a study aid.**
> The written evaluator gives a rubric-level review, never an “official NTC
> score”. The model answer and self-comparison remain visible.

### Exam context the interface must respect

- PSC-written selection; **two 100-mark papers**, pass mark 40 each.
- **Paper I**: 50 MCQ × 1 mark (45 min) + 6 short × 5 + 2 long × 10
  (1 h 30 min); total 2 h 15. Section A: General Awareness + Mathematics &
  Statistics. Section B: Management/Marketing, Project/Financial and
  Institutional/Laws.
- **Paper II**: 4 short × 5 + 8 long × 10; 3 hours; **fully written, no MCQs**.
  Section A Units 1–5; Section B Units 6–9.
- **Negative marking:** 20% of the question mark for each wrong MCQ; an
  unanswered question is not penalised.
- Interview 30 marks after the written stage.
- Confirm the current official notice before production; patterns can change by
  cycle and stream.

---

## 2. Visual direction

**Warm editorial study desk.** Warm paper, deep ink, Nepali crimson, a little
gold. Serif display type for reflection and numbers; a humanist sans for UI;
Mukta for Devanagari. Thin rules and a soft dot-grid paper texture replace heavy
shadows. A subtle signal/radar motif and telecom vocabulary make the NTC
context tangible without using official NTC branding.

### Palette — light

| Token | Hex | Use |
|---|---|---|
| `--paper` | `#F3EFE5` | App background |
| `--paper-2` | `#EAE2D3` | Muted fills, progress tracks |
| `--surface` | `#FFFCF4` | Cards, inputs |
| `--ink` | `#17212B` | Primary text, dark buttons |
| `--ink-2` | `#3D4A56` | Secondary prose |
| `--muted` | `#5E6A76` | Metadata, helper text (4.8:1 on paper) |
| `--line` | `#DED6C6` | Card and control borders |
| `--line-soft` | `#ECE5D8` | Dividers |
| `--brand` | `#AE2337` | Primary actions, active nav, selected states |
| `--brand-deep` | `#86172A` | Pressed primary |
| `--brand-soft` | `#F7E4E5` | Selected / tinted surfaces |
| `--brand-ink` | `#7C1427` | Text on brand-soft |
| `--gold` | `#B4862F` | Focus, streak, progress accents |
| `--gold-ink` | `#74531A` | Text on gold-soft |
| `--gold-soft` | `#F2E7CE` | Tinted surfaces |
| `--green` | `#2C6B50` | Correct, positive streak |
| `--green-soft` | `#DFEDE5` | Correct fill |
| `--red` | `#B42318` | Incorrect |
| `--red-soft` | `#FBE9E7` | Incorrect fill |
| `--blue` | `#2B5F7E` | Informational accents, Paper II |
| `--blue-soft` | `#E4EEF4` | Informational fill |
| `--hero` | `#17212B` | Hero / free-study card |
| `--hero-2` | `#0D141C` | Hero gradient end |
| `--hero-ink` | `#FCF7EC` | Text on hero |
| `--hero-muted` | `#C4BEB2` | Secondary text on hero |

### Palette — night

| Token | Hex |
|---|---|
| `--paper` | `#11171D` |
| `--paper-2` | `#1B242D` |
| `--surface` | `#171F27` |
| `--ink` | `#F2ECDF` |
| `--ink-2` | `#CBD3D8` |
| `--muted` | `#96A3AD` |
| `--line` | `#2B3742` |
| `--brand` | `#F06F80` |
| `--brand-deep` | `#FF8D9B` |
| `--brand-soft` | `#3A1F27` |
| `--brand-ink` | `#FFB4BE` |
| `--gold` | `#E3B968` |
| `--gold-ink` | `#E7C17C` |
| `--gold-soft` | `#332B1B` |
| `--green` | `#7AC6A5` |
| `--green-soft` | `#193129` |
| `--red` | `#FF8A80` |
| `--red-soft` | `#3B211E` |
| `--blue` | `#8EC5E2` |
| `--blue-soft` | `#1B2E3A` |

All tested text pairs meet **4.5:1**. In night mode, filled primary buttons switch
to dark text (`#2A0D13` on `#F06F80`, 6.3:1). Do not carry white-on-brand into
night mode.

### Typography

| Role | Family | Weights | Notes |
|---|---|---|---|
| Display / numbers | **Fraunces** | 400–700 variable | Headlines, score numerals, written prompt |
| UI / body | **Manrope** | 400–800 variable | Labels, body, buttons, navigation, textarea |
| Devanagari | **Mukta** | 400–700 | Brand, exam names, Nepali content |

Scale:

| Role | Size / line-height | Example |
|---|---|---|
| Page title | 28 / 1.05, Fraunces | “Choose your stream.” |
| Home greeting | 29 / 1.02, Fraunces | “Namaste, Sanjeev.” |
| Written prompt | 22 / 1.25, Fraunces | “Compare analog and digital…” |
| Card title | 14–22 / 1.2 | “Digital communication” |
| Body | 12–13 / 1.5, Manrope | Explanations, descriptions |
| Meta / label | 9.5–10.5 / 1.4 | “50 MCQ”, “Mangsir 23” |
| Eyebrow | 8.5–9 / 0.14em tracking, uppercase | “PAPER II · HIGH WEIGHT” |
| Tab label | 10 / 1, Manrope 700 | Home, Explore… |

Nepali is never set in a Latin-only face. Keep mixed-script line-height at 1.45
or above.

### Spacing, radius, elevation

- Base rhythm: **4 px**; common steps 4, 8, 12, 16, 18, 24, 32.
- Screen gutter: **18 px**; content width 354 px inside a 390 px frame.
- Radius: 10–14 px controls, 16–20 px cards, 24–26 px hero/sheets, 999 px pills.
- Elevation: 1 px border + one soft shadow. No stacked drop shadows.
- Background texture: 9 px dot grid at 13% ink opacity (8% in night mode).
- NTC signal motif: concentric dashed arcs + a gold node in the hero; 17% white,
  decorative only.

---

## 3. Layout and navigation

- Reference frame: **390 × 844** Android phone; content scrolls under a
  translucent tab bar.
- Status bar treated as 38 px; content starts at 44 px.
- Primary tab bar: **82 px**, five destinations:
  **Home · Explore · Practice · Mocks · Profile**.
- Sub-screens hide the tab bar and use a back/close app bar:
  **Objective drill**, **Written practice**, **Current affairs**, **Test result**.
- Objective drill: fixed chrome (close, title, progress, tag, timer) + scrolling
  question; fixed bottom action bar.
- Written practice: sticky app bar; scrolling prompt, textarea and model answer;
  fixed bottom action bar. A 44 px paper mask prevents content showing above the
  sticky app bar.
- Safe areas: `env(safe-area-inset-top/bottom)`; map to `WindowInsets` in Compose.
- No paywall, modal purchase flow or locked content route.

### Screen map

1. **Home** — NTC target, two-paper syllabus ring, today’s Electronics focus,
   quick actions, telecom briefing, streak.
2. **Explore** — NTC stream picker, Paper I / Paper II subject shelves, free
   library.
3. **Practice** — daily mix, written practice entry, continue card, weak-topic
   list.
4. **Objective drill** — sticky chrome, MCQ options, negative marking reminder,
   check answer, source citation.
5. **Written practice** — 5-mark prompt, answer area, word count, AI rubric
   review, model-answer compare. A 10-mark long-answer mode is the next design
   increment.
6. **Mock tests** — Paper I (50 MCQ + 6 short + 2 long, 2h15) and Paper II
   (4 short + 8 long, 3h) tabs; completed papers; trend; drills.
7. **Current affairs** — telecom/tech briefing, filters, saves, monthly digest.
8. **Profile** — identity, stats, two-paper progress, week rhythm, free-study
   card.
9. **Test result** — Paper II written score, short/long split, pass mark,
   subject breakdown, time and AI-scored review.

### Core flows

```
Home → Today's focus / Resume → Objective drill → Check answer
  → Explanation → Next → … → Practice (score toast)

Practice → Written practice → Type answer → Evaluate with AI
  → Inspect rubric → Compare model answer → Save review → Practice

Practice → daily mix / continue / weak topic → Objective drill

Mocks → Paper II completed → Test result → Review written answers
Mocks → Paper I tab → blueprint / upcoming paper
Mocks → Paper I drill → Objective drill / Written practice

Profile → Open library → Explore
```

---

## 4. Components

### Buttons

- Height: 44 px minimum (48 dp in Android); primary CTA may be 47 px.
- Radius 11–12 px.
- Primary: brand fill, `#FFFAF2` text in light; `#2A0D13` text in night.
- Cream: `#F4ECDD` on dark hero, `#18212B` text.
- Outline: surface fill, 1 px line, ink text.
- Press: scale to 0.985 / 0.96 for icon buttons; no layout shift.
- Disabled: 42% opacity, no shadow, no pointer events.
- Focus: 2 px brand outline, 2 px offset.

### Cards

- 1 px `--line` border, 18 px radius, `--surface` fill, soft shadow.
- No card inside a card unless the hierarchy is real.
- Interactive cards use a full-row tap target and a chevron/arrow.
- The dark **free-study card** on Profile says “Everything is open. No
  membership. No paywall.” and links to the library. It is not an upsell.

### Chips and segmented control

- Chips: 44 px high, 999 px pill, 11 px/700 label.
- Active chip: ink fill + paper text; never just a tint.
- Segmented control: `--paper-2` track, surface active segment, 44 px.
- Horizontal rows show a partial next chip to signal scrolling.

### Tab bar

- 5 items only. Icon 20 px + 10 px label.
- Active: brand colour + 2.5 px top indicator.
- Inactive: `--muted`; no all-caps labels.
- Hide on objective drill, written practice, current affairs and result.

### Objective drill

- Fixed header: close, “Objective drill”, bookmark; progress; topic tag; timer.
- Question: Fraunces 21 px / 1.28.
- Option: 55 px min height, 14 px radius, 27 px letter disc, 1 px border.
- Selected: brand border + brand-soft fill + inset ring.
- Correct: green + **check icon**; wrong: red + **x icon**. Never colour alone.
- Negative-marking reminder sits in the question-map card.
- Explanation: surface card with a source line; scrolls above the fixed action
  bar. Scroll only the inner question scroller — never the app shell.
- Disable changes after checking; keep all option text visible.

### Written practice

- Sticky app bar with back, title, “NTC Level 7 · Paper II” and a timer chip.
- Meta row: “Short answer”, marks, suggested time.
- Prompt: Fraunces 22 px, source line beneath.
- Coach card: 5 marks = 5 points; explicit comparison-structure advice.
- Textarea: surface fill, 1 px line, 14 px radius, min-height 156 px, 12 px/1.65
  Manrope; focus ring brand. Word count below.
- Primary action: **Evaluate with AI**, disabled until 8 words. While evaluating,
  show a small “Reading your answer against the rubric…” loader; the action
  becomes **Save review** when the result arrives.
- AI result: gold-bordered card with score `/5`, one-line verdict, five rubric
  rows (bandwidth, noise, trade-off, example, clarity), “What worked”, “What to
  sharpen”, a visible study-aid disclaimer and a **Compare with model answer**
  action.
- Model answer card: green border, numbered points, 5-mark marking notes; hidden
  until the learner asks to compare.
- Sticky app bar mask covers the status-bar strip; content never shows above it.
- The HTML prototype uses a deterministic keyword rubric to simulate AI output.
  Production needs an LLM service, a validated rubric/prompt, moderation,
  privacy/consent and a fallback to model-answer self-review.

### Toast

- Ink pill, paper text, 9.5–10.5 px, 97 px above tabs / 28 px on sub-screens.
- Role `status`, auto-dismiss 2.8 s, one at a time.

---

## 5. Motion

- Screen change: 260 ms, opacity + 7 px rise, `cubic-bezier(.2,.8,.2,1)`.
- Press feedback: 120 ms; selected 150 ms; appbar/scroll 160–260 ms.
- No looping decoration, autoplay carousels or confetti.
- Respect `prefers-reduced-motion`; durations to 0.001 ms.
- Animate transform/opacity only; avoid layout thrash.

---

## 6. Content and voice

- Short, declarative, exact. Lead with the next action.
- Use NTC vocabulary naturally: Paper I, Paper II, objective, short answer, long
  answer, negative marking, model answer, interview.
- Nepali for identity and exam naming; English UI first.
- Date format: `Mangsir 23, 2083 · Wednesday`.
- Never invent official exam dates, vacancies, cut-offs or “expected” questions.
  Label sample data.
- Written prompts must include a model answer and marking notes before shipping.
- Do not use NTC’s official logo or imply endorsement; the signal motif is an
  abstract telecom reference.
- Do not introduce pricing, plans, trials, locked content or upgrade language.

---

## 7. Accessibility checklist

- [x] Text contrast ≥ 4.5:1 in light and night themes (measured).
- [x] Correct/incorrect states include icon + text, not colour alone.
- [x] Touch targets ≥ 44 px; small icon buttons use an expanded hit area.
- [x] Visible focus rings on all interactive elements.
- [x] Icon-only controls have `aria-label`; decorative icons `aria-hidden`.
- [x] Reduced-motion support.
- [x] Safe-area insets for status bar, tab bar and written footer.
- [x] One h1 per screen; decorative status bar hidden from assistive tech.
- [x] Textarea has a visible label and placeholder; word count is announced.
- [x] No focus-trapping modal or purchase flow remains.
- [ ] Device testing at 320/360/390/430 dp and large font scaling.
- [ ] TalkBack pass on the Android build.
- [ ] Confirm Nepali line wrapping and font fallback on device.
- [ ] Validate written-answer focus order when the keyboard is open.

---

## 8. Anti-patterns

- Cartoon/clay 3D illustration, Comic Neue, Baloo 2.
- Generic purple SaaS gradients and icon-card dashboards.
- Emoji used as structural icons.
- Streak-loss warnings, “only 2 hours left” pressure banners.
- Hiding the two-paper structure until a settings screen.
- Treating NTC like a generic GK quiz; Paper I and II need distinct presence.
- A subjective section with no model answer, rubric or AI feedback path.
- Any membership, subscription, paywall, trial, locked drill or pricing UI.
- Treating Paper II as an MCQ paper; it is fully written.
- A 4-mark rubric when the official short question is 5 marks.
- An AI score without a visible study-aid disclaimer or model-answer comparison.
- Sending a written answer to an AI service without consent/privacy copy.
- White-on-pink text in night mode; copying light-theme button colours blindly.

---

## 9. Android implementation notes

- **Compose + Material 3**, edge-to-edge; map tokens to a custom
  `LokSewaTheme` rather than raw hex in screens.
- **Navigation Compose**: five top-level destinations; nested routes for
  objective drill, written practice, current affairs and result. Preserve
  scroll and textarea state per route.
- **Room** for questions, written prompts, attempts, bookmarks, digests and
  cached current affairs. **DataStore** for theme, language, reminders, target
  date and streak.
- Attempt model must capture: paper, subject, question type, selected option or
  written response, time spent, marks, negative marking and review state.
- Timer: derive remaining time from a monotonic start timestamp; survive process
  death. For a 2-hour paper, persist an `AttemptSession`.
- Written practice: store the user response separately from the rubric and model
  answer. The AI evaluator result is a separate, versioned record. Paper II is
  fully written; do not add objective questions to it.
- No billing or entitlement layer. Do not add Play Billing, purchase state,
  restore-purchase or paywall navigation.
- Content schema: `exam → paper → subject → chapter → question → answer /
  explanation / rubric / model answer`.
- Current affairs needs an editorial workflow and a source/verification field.
- Keep a demo-content mode so every screen can be reviewed without a backend.
- Written evaluation: send the response through a service abstraction; store the
  rubric, model answer, raw response and evaluator version. Provide a fallback
  when the AI service is unavailable, and never present AI feedback as official.

---

## 10. Open decisions for the next planning pass

1. Is v1 **Electronics & Communication only**, or all Level 7 streams at launch?
2. Which exam cycle/notice are we targeting, and does the saved 2081-approved
   syllabus still apply to that notice?
3. Who authors and verifies objective questions and written model answers?
4. Which AI provider/model, rubric/prompt and scoring policy will evaluate written
   answers? How will consistency and moderation be validated?
5. What privacy/consent, retention and cost rules apply to sending written
   answers to an AI service?
6. What is the fallback when AI evaluation is unavailable or low-confidence?
7. Nepali-first, English-first, or full bilingual at launch?
8. Local-first or optional sync? What must survive a reinstall?
9. Offline scope: questions, model answers, digests, full papers?
10. What is the v1 success metric — daily sessions, written prompts attempted,
   completed papers, or retention?
11. When do we add the 10-mark long-answer AI mode and Paper I written practice?
