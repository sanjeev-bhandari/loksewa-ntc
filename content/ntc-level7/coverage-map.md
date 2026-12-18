# NTC Level 7 — Electronics & Communication syllabus coverage map

**Official source:** [NTC syllabus PDF](https://cms.ntc.net.np/storage/media/S13u1wsKvCZbTN6mblzwZQJ7hdU10XouX5LyBADi.pdf)
**Saved reference:** [`design/research/ntc-level7/electronics-syllabus.pdf`](../../design/research/ntc-level7/electronics-syllabus.pdf)
**Structured data:** [`syllabus.json`](syllabus.json)
**Status:** Design baseline v0.3 · content not yet authored

---

## 1. Official exam scheme

### Paper I — General Awareness, Management & Institutional Awareness Test

| Section | Mode | Questions | Marks | Time |
|---|---|---:|---:|---|
| A — General Awareness | MCQ | 50 × 1 | 50 | 45 minutes |
| B — Management & Institutional Awareness | Subjective | 6 short × 5 + 2 long × 10 | 50 | 1 hour 30 minutes |
| **Total** | | | **100** | **2 hours 15 minutes** |

### Paper II — Technical Subject (Electronics & Communication)

| Section | Mode | Questions | Marks | Time |
|---|---|---:|---:|---|
| A — Units 1–5 | Subjective | 2 short × 5 + 4 long × 10 | 50 | — |
| B — Units 6–9 | Subjective | 2 short × 5 + 4 long × 10 | 50 | — |
| **Total** | | **12 questions** | **100** | **3 hours** |

- **Pass marks:** 40 per paper.
- **Interview:** 30 marks.
- **Negative marking:** 20% of the question mark for each wrong MCQ; unanswered questions are not penalised.
- **MCQ answers** must be written as capital letters A, B, C, D.
- **Calculators** are not allowed.
- Subjective questions may be split into parts or short notes.
- Separate answer booklets are used for each section.

> Important: Paper II is **entirely written**. There are no MCQs in Paper II. The
> objective practice in the app belongs to Paper I.

---

## 2. Paper I coverage

### Section A — 50 MCQs (50 marks)

| Unit | Marks | App surface | Content target | Status |
|---|---:|---|---|---|
| General Awareness & Contemporary Issues | 30 | Explore → Paper I, objective drill | 30 MCQs + explanations | Design ready · content pending |
| Mathematics & Statistics | 20 | Explore → Paper I, objective drill | 20 MCQs + worked solutions | Design ready · content pending |

**Subtopics already reflected in the syllabus model:** geography/history/culture,
economy, governance and organisations, contemporary issues, arithmetic and data
interpretation, calculus, transforms, statistics and probability.

### Section B — Written (50 marks)

| Unit | App surface | Content target | Status |
|---|---|---|---|
| General Management & Marketing | Explore → Paper I, written practice | 6 short + 2 long per full paper; model answers + rubric | Content pending |
| Project Management & Financial Management | Explore → Paper I, written practice | Model answers + rubric | Content pending |
| Institutional Knowledge & Laws | Explore → Paper I, written practice | Model answers + law references | Content pending |

**Design gap:** the current AI written-practice screen is optimised for a 5-mark
short answer from Paper II. Paper I written practice and a 10-mark long-answer
mode are the next design increments.

---

## 3. Paper II coverage

Paper II is fully subjective: **4 short (5 marks) + 8 long (10 marks) = 100**.
The AI evaluator is therefore more important than an MCQ bank here.

### Section A — Units 1–5 (50 marks)

| Unit | App surface | Content target | Status |
|---|---|---|---|
| 1. Electronic Devices and Circuit | Explore → Paper II; written prompts | 2 short + 4 long; model answers + rubric | Design ready · content pending |
| 2. Electromagnetic Field and Waves | Same | Same | Design ready · content pending |
| 3. Control System | Same | Same | Design ready · content pending |
| 4. Signal Analysis and Processing | Same | Same | Design ready · content pending |
| 5. Analog and Digital Communications | Practice → written card; AI review | 2 short + 4 long; model answers + rubric | **Designed** (5-mark short sample) · long pending |

### Section B — Units 6–9 (50 marks)

| Unit | App surface | Content target | Status |
|---|---|---|---|
| 6. Telecommunications and Advanced Communications | Explore → Paper II; written prompts | 2 short + 4 long; model answers + rubric | Design ready · content pending |
| 7. Optical and Wireless Communication | Same | Same | Design ready · content pending |
| 8. Basic Electricity | Same | Same | Design ready · content pending |
| 9. Information and Communications Technology | Same | Same | Design ready · content pending |

---

## 4. Coverage targets for the first content sprint

| Item | Target |
|---|---:|
| Paper I MCQs | 100 (30 general awareness + 20 maths/stats as the first full set; 2× bank) |
| Paper I short answers | 12 prompts with 5-mark rubrics/model answers |
| Paper I long answers | 6 prompts with 10-mark rubrics/model answers |
| Paper II short answers | 20 prompts (2 per unit) with 5-mark rubrics |
| Paper II long answers | 24 prompts (2–3 per unit) with 10-mark rubrics |
| Model answers | Every written prompt |
| Current-affairs items | 20 telecom/policy/security items per month, sourced |
| Mock papers | 2 Paper I + 2 Paper II |

Do not build the full bank before validating the content workflow. Start with
one unit from each section and run the AI evaluation against the rubric.

---

## 5. Screen → syllabus mapping

| Screen | Covers |
|---|---|
| Home | Today's Paper II written focus; two-paper progress; telecom briefing |
| Explore | All 5 Paper I units and 9 Paper II units |
| Practice | Paper I objective mix; Paper II written practice; weak topics |
| Objective drill | Paper I Section A (50 MCQ pattern, 20% negative marking) |
| Written prompt | Paper II 5-mark short answer (long-answer mode pending) |
| AI review | Rubric feedback against the written prompt |
| Mock tests | Paper I and Paper II full-paper structures |
| Test result | Paper II written analysis; short/long split; AI-scored review |
| Current affairs | Paper I contemporary issues / telecom awareness |
| Profile | Two-paper completion and free-study access |

---

## 6. AI evaluation contract (draft)

### Input

```json
{
  "paper": "paper-2",
  "unit": "5",
  "question": "…",
  "marks": 5,
  "rubric": [{ "id": "bandwidth", "max": 1, "descriptor": "…" }],
  "model_answer": "…",
  "student_answer": "…",
  "language": "en"
}
```

### Output

```json
{
  "score": 4,
  "max_score": 5,
  "criteria": [{ "id": "bandwidth", "awarded": 0, "max": 1, "reason": "…" }],
  "strengths": ["…"],
  "improvements": ["…"],
  "confidence": 0.82,
  "disclaimer": "Study aid only; not an official NTC score."
}
```

### Rules

- The evaluator must not invent syllabus facts; it can only use the prompt,
  rubric and model answer supplied.
- Scores must sum to the maximum. If confidence is low, say so and fall back to
  model-answer self-review.
- Reject empty, off-topic or abusive answers with a helpful message.
- Never present AI feedback as an official mark.
- Get explicit consent before sending a written answer to a third-party model.
- Log the evaluator version and rubric version with each review.

### Prototype limitation

The current HTML prototype uses a deterministic keyword rubric to simulate the
AI review. Production requires a real LLM endpoint through a backend; API keys
must never ship in the Android app.

---

## 7. Next design increments

1. **Long-answer mode (10 marks)** — prompt, 10-point rubric, AI review, model answer.
2. **Paper I written practice** — management, project/financial and institutional-law prompts.
3. **Paper I vs Paper II mock result variants** — objective + written result vs written-only result.
4. **Syllabus coverage tracker** — a chapter/unit checklist with confidence, not just percentages.
5. **AI low-confidence / unavailable states** — clear fallback to model answer.
6. **Bilingual content model** — Nepali/English toggle and question metadata.
7. **Content authoring format** — one source of truth for app and review.

---

## 8. Open decisions

- Which exact exam cycle/notice are we targeting?
- Who authors and verifies the question bank, model answers and law references?
- Which AI provider/model and rubric validation process?
- How will long-answer AI scoring handle diagrams, equations and partial credit?
- What is the offline behaviour when AI evaluation is unavailable?
- Which current-affairs sources are allowed, and how are they cited?
