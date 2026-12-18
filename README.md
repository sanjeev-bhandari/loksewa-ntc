# LokSewa Path — NTC Level 7 Android

An Android-first preparation app for the **NTC Level 7 Telecom Engineer
(Electronics & Communication)** exam.

This repository currently contains the **Compose foundation and the first
unit-wise learning flow**, built from the HTML design in
[`design/`](design/index.html).

## Status

- **Home screen:** fully ported from the design.
- **Design system:** colours, Fraunces / Manrope / Mukta fonts, shapes, type scale.
  Fraunces is pinned to a **static 600 instance** (`opsz 36`, `SOFT 0`, `WONK 1`).
  The upstream variable font defaults to weight 900, which Android rendered far
  too heavy; this instance matches the HTML design's display weight.
  Manrope is pinned to static **400 / 500 / 600 / 700 / 800** instances for the
  same reason: its variable default is 200, so UI labels that should be bold
  were rendering thin on Android.
- **Learn:** the official NTC Level 7 syllabus, organised unit by unit — 5 Paper I
  units and 9 Paper II units, each with its official topics. Unit 5 has a sample
  5-mark Paper II question, model answer and marking guide.
- **Past papers:** legacy Paper II records for 2066 and 2068 are listed separately
  with their old pattern. The scans are archived; question-by-question
  transcription is still pending.
- **Navigation:** five bottom tabs with fade transitions. Unit pages hide the
  bottom bar and return to Learn.
- **Practice / Mocks / Profile:** styled foundation placeholders, ready for the
  next slice.
- **Content:** the syllabus, question bank and paper records live once under
  `content/ntc-level7/` and are included in the APK through the Gradle assets
  source set.
  - `questions.json` holds questions with `unitIds`, model answers and rubrics.
  - `papers.json` holds ordered paper/section records that reference question
    IDs. It currently contains the 2066/2068 Paper II legacy records.
- **Light and night themes:** follow the system setting.
- **No membership, subscription, paywall or locked content.**

Verified on a connected **CPH2621 / Android 16** device: Learn tab, Paper I/II
switching, unit pages, Unit 5 topics and model answer, legacy Past papers
listing and detail, hidden bottom bar on sub-pages, and back navigation. No app
crash was recorded during the check.

## Build

Requirements: JDK 21, Android SDK 37.0, Gradle 9.6+.

```bash
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

The project uses AGP 9.4.1 with built-in Kotlin (2.2.10). Compose UI is pinned to
**1.12.1** and Material 3 to **1.4.0** because the installed compile platform is
Android 37.0. When Android 37.1 is installed, the project can move back to a
current Compose BOM.

Release optimisation is configured in `app/build.gradle.kts`; no release signing
is set up yet.

## Backend status

**No backend is implemented yet.** The app works offline from bundled assets:

- `content/ntc-level7/syllabus.json`, `questions.json` and `papers.json` are
  packaged into the APK through the Gradle assets source set.
- `LearnContentLoader` reads those files directly with `AssetManager`.
- There is no HTTP client, no `INTERNET` permission, no user database, no
  content API, no admin/CMS and no AI endpoint.
- The "Open source scan" action opens the external browser; it is not a backend.

The planned backend remains a versioned content service plus a small AI proxy.
The app-side seam is `LearnContentLoader`/`LearnContent`: it should later become a
`ContentRepository` with bundled and remote implementations so the screens do not
need to change. User answers, drafts and progress stay on-device; no learner
accounts are required.

## Structure

```
app/src/main/java/com/realsanjeev/loksewapath/
  MainActivity.kt
  data/DemoContent.kt
  data/LearnContent.kt
  ui/LokSewaApp.kt
  ui/HomeViewModel.kt
  ui/components/Common.kt
  ui/screens/HomeScreen.kt
  ui/screens/LearnScreen.kt
  ui/screens/UnitDetailScreen.kt
  ui/screens/FoundationPlaceholderScreen.kt
  ui/theme/{Color,Theme,Type}.kt
app/src/main/res/font/          Fraunces, Manrope, Mukta
design/                         interactive HTML design + research assets
content/ntc-level7/             syllabus, question bank, papers, coverage map
design-system/                  reviewed tokens and Compose guidance
```

## Next Compose slice

1. **Unit content** — add reviewed questions and model answers to each Learn unit.
2. **Past papers** — transcribe the 2066/2068 questions into the bank and link them
   to their legacy paper sections.
3. **Practice** — Paper I daily MCQ mix, Paper II written-practice card, weak spots.
4. **Mocks** — Paper I (50 MCQ + 6 short + 2 long) and Paper II (4 short + 8 long).
5. **Written + AI** — 5-mark short answer, AI review, model answer, save.
6. **Profile** — two-paper progress, streak, free-study card.

The 10-mark long-answer AI mode and Paper I written practice are deliberately
deferred, as agreed.

## Design references

- [Interactive prototype](design/index.html)
- [Syllabus coverage map](content/ntc-level7/coverage-map.md)
- [Official syllabus PDF](design/research/ntc-level7/electronics-syllabus.pdf)
- [NTC Level 7 Electronics & Communication old questions 2066/2068](design/research/ntc-level7/old-questions/README.md)
- [Reference papers from other NTC posts/levels](design/research/ntc-level7/reference-papers/README.md)
- [Design system + Compose notes](design-system/loksewa-path/MASTER.md)
