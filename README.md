# ScholarDesk

**ScholarDesk** is an offline-first, bilingual (English + हिंदी) Android study companion built with Kotlin and Jetpack Compose (Material 3) for Rajasthan competitive exams (**RSSB CET 10+2 & Graduation + 13 sub-exams**), **VGU Jaipur Online PGDCA**, **VMOU Kota BLIS**, and general academic preparation.

> **No sign-in required for offline study:** All hub features, study banks, mock tests, readers, practical labs, and encrypted local backups work without Google Sign-In.

---

## Highlights & Hub Modules

### 1. Exam Syllabus & Blueprints
- **CET Complete Syllabus (12 Units)** — Bilingual notes, multi-source deduplication, bookmarks, voice playback, and saved duplicate cleanup.
- **13 RSSB CET Sub-Exams** — Dedicated exam guides and revision notes for exams conducted under Rajasthan CET.
- **CET 10+2 (96 Q&As) & Graduation (80 Q&As)** — Cluster blueprints covering high-frequency Rajasthan GK, polity, economy, science, computer, quant, reasoning, Hindi, and English.
- **Interactive Maps** — Stylized Rajasthan (16 pins) and India (12 pins) pin-drill practice.

### 2. Mega Offline Question & Study Banks
- **6,000+ Q&A Bank** — Category filters, weak-area accuracy tracking, explanations, short tricks, and printable **PDF Paper + A–E OMR Sheet Builder**.
- **9.05M+ Offline Bilingual Bank (18 Subjects)** — Exact **9,050,000** items across Rajasthan GK, Indian History, Polity, Geography, Economy, Science & Tech, Computer & PGDCA, Arithmetic, Algebra & 3D, Geometry/Trig/Stats, Reasoning, Hindi, English, 13 RSSB Exams, Units & Static GK, **VMOU BLIS**, **NCERT & University Core**, and **World GK & Space**.  
  *Architecture note:* Uses an instant O(1) zero-bloat hybrid offline engine combining curated syllabus facts with exact algorithmic Maths, Science, CS, Reasoning, DDC/MARC-21, and unit conversion generators rather than storing 9M static articles inside the APK.

### 3. Timed 150Q Mock Simulator & Analytics
- **Official-Style A–E OMR Rules** — `+2` correct, `−1/3` wrong, `−1/3` blank penalty, safe-skip Option `(E)`, and `>10%` blank disqualification warning.
- **Adaptive CAT Mode** — Dynamically adapts upcoming question complexity from your live streak with a mastery rating (`1000–2200`).
- **Time-Spent Heatmap & Guessing Detector** — Tracks seconds spent per question to flag rushed wrong guesses (`<10s`) and slow traps (`≥95s`).
- **Negative-Marking Risk Lab** — Compares actual net score against safe Option `(E)` skips and 50/50 guessing expected value.
- **CET Normalization & Safe-Score Simulator** — Adjust shift difficulty and category to view an indicative projected score out of 300. *(Indicative estimate only; official normalization uses RSSB's multi-shift Z-score formula.)*

### 4. University Diploma Packs & Books
- **VGU Jaipur Online PGDCA (10 Modules)** — Bilingual syllabus notes, **Code Tracer** (C, DSA, SQL), **Viva Flashcards**, and **DOCX/PDF Synopsis Builder**.
- **VMOU Kota BLIS (BLIS-01 to BLIS-08)** — 6 Theory + 2 Practical papers (Five Laws, PMEST, CC/DDC, CCC/AACR-2R, POSDCORB, information sources, CAS/SDI, SOUL/KOHA/MARC-21) with practical cheatsheets and Q&As synced to the review queue. *(Verify batch-specific guidelines on official VGU/VMOU portals.)*
- **Subject Books Library (16 Downloadable PDFs)** — Offline full-screen reader with Light/Sepia/Dark themes, font slider, Jump-to-Chapter TOC, saved scroll position, highlights-to-PDF, and Commute Audio shortcut.

### 5. Universal Zero-Permission Document Reader
- Opens local files via Android's system file picker (**no broad storage permissions required**):
  - **PDF** — Native `PdfRenderer` page rendering with zoom and Prev/Next controls.
  - **DOCX** — Clean paragraph/table text extraction (`ZipInputStream` + XML).
  - **DOC** — Best-effort text preview (convert to `.docx` or `.pdf` for exact layout).
  - **EPUB, PPTX & XLSX** — eBook chapters, lecture slides, and sheet previews.
  - **TXT / MD / CSV / JSON** — Search, themes, font slider, and voice read-aloud.
- **Split-View Margin Notes & Offline EN→HI Lookup** — Save reading notes straight to your notebook.
- **Offline Auto-Quiz Generator** — Builds fill-in-the-blank MCQs directly from any opened document without internet.

### 6. Pro Practical Labs (100% Offline)
- **Live In-Memory SQLite Sandbox** — Run real `SELECT`, `JOIN`, `GROUP BY`, `HAVING`, `ORDER BY`, and `AVG/COUNT` queries on preloaded `students`, `courses`, `enrollments`, and `library_books` tables.
- **BLIS Call Number & Catalogue Card Builder** — Interactive **CC (PMEST)** & **DDC** assembler with **AACR-2R / CCC / MARC-21** main entry card preview and print-ready PDF export.
- **Pro LDC Phase-II Typing Simulator** — English & Hindi Unicode passages, optional **Backspace Lock**, WPM, accuracy %, and error breakdown (case vs. substitution vs. remaining words).

### 7. Memory, Audio, Focus, Backups & Optional AI
- **FSRS Forgetting-Curve Scheduler** — Adaptive Stability/Difficulty tracking with estimated retention % and a 14-day workload forecast chart.
- **Actionable Notification Flashcards** — Morning/revision alerts with inline **Show Answer**, **Forgot (1d)**, and **Got It** actions.
- **Hands-Free Voice Quiz** — Speaks questions via TTS and checks spoken answers using Android's `SpeechRecognizer`.
- **Commute Audio Playlist** — Auto-advancing TTS playback for Books, PGDCA, and review cards with speed (`0.8×–2.0×`) and sleep timer.
- **Deep-Focus Pomodoro + Synthesized Ambient Audio** — Built-in PCM brown-noise / soft-rain audio generator (no bundled MP3 bloat) logged to your 12-week heatmap.
- **Study Lab & Home Screen Widget** — Weak-area auto-mock (linked to Camera OMR Evaluator), exam countdown synced to the home widget, 12-week activity heatmap, tricky notes notebook, and news digest.
- **Passcode-Locked Offline Backups & `.sdesk` Sharing** — Export/import progress with optional passcode lock and a **diff preview** before restoring; share custom `.sdesk` study decks offline.
- **Optional AI Doubt & Essay Coach** — Uses Firebase AI Logic (`gemini-4-hydrogen` with `gemini-3.5-flash-lite` failover) and Android's zero-permission Photo Picker for question photos and Hindi/English letter/precis grading. Requires no Google Sign-In or API key.

---

## Tech Stack
- **Language:** Kotlin (`2.4.21`)
- **UI:** Jetpack Compose + Material Design 3 (`Tinos` / Times New Roman typography, Light Mode default)
- **Architecture:** MVVM + `StateFlow` / `collectAsStateWithLifecycle`, modularized feature sections
- **Local Storage:** Room (app DB), DataStore Preferences, `SharedPreferences` JSON store (`CetOfflineHubStore`), in-memory Android SQLite sandbox
- **Media & System APIs:** Android `PdfRenderer`, `TextToSpeech`, `SpeechRecognizer`, `AudioTrack` PCM synthesis, `AppWidgetProvider`, `AlarmManager` + `NotificationCompat`, `ActivityResultContracts.OpenDocument` / `CreateDocument` / `PickVisualMedia`
- **Build Configuration:** Gradle `9.9.4`, AGP `9.1.1`, Java `21`, `compileSdk 37`, `targetSdk 37`, `minSdk 24`
- **Application ID:** `com.aistudio.scholardesk.vkrqmn` (`namespace = "com.example"`)

---

## Project Structure (Key Modules)
```text
app/src/main/java/com/example/
├── MainActivity.kt                    # Edge-to-edge Compose shell, App Check init, overlays
├── core/
│   ├── CetOfflineHubStore.kt          # FSRS queue, mock history, heatmap, notes, encrypted backup & .sdesk
│   ├── DocumentExporter.kt            # A4 PDF & DOCX generation + share sheet
│   ├── ExamReminderReceiver.kt        # Exam reminders + actionable flashcard notifications
│   ├── ScholarDeskWidgetProvider.kt   # Home screen countdown, due cards & daily fact widget
│   └── StudyAudioPlayer.kt            # TTS engine with speed & utterance completion callbacks
├── data/
│   ├── Mega500kOfflineBankEngine.kt   # 9,050,000+ lazy hybrid bilingual study bank (18 subjects)
│   ├── Cet5000QaBankEngine.kt         # 6,000+ CET Q&A bank engine
│   ├── RssbCetSubExamsCatalog.kt      # 13 RSSB CET sub-exam guides
│   ├── VguPgdcaCatalog.kt             # VGU Jaipur Online PGDCA (10 modules)
│   ├── VmouBlisCatalog.kt             # VMOU Kota BLIS (BLIS-01 to BLIS-08)
│   └── SubjectBooksLibrary.kt         # 16 downloadable subject books
└── ui/screens/
    ├── RssbCet12HubScreen.kt          # Main 16-tab ScholarDesk Hub
    ├── Cet150MockSection.kt           # 150Q OMR mock, CAT, heatmap, risk lab & normalization
    ├── DocumentReaderSection.kt       # PDF/DOCX/DOC/EPUB/PPTX/XLSX/TXT reader + Auto-Quiz
    ├── AdvancedPracticalLabsSection.kt# SQLite Sandbox, BLIS Card Builder & Pro Typing
    ├── AdvancedMemoryFocusSection.kt  # FSRS, Voice Quiz, Ambient Pomodoro & .sdesk Backup
    ├── AdvancedAiHelperDialog.kt      # Optional Firebase AI Logic Doubt & Essay Coach
    ├── Mega500kOfflineSection.kt      # Paged UI for 9.05M+ offline bank
    ├── SubjectBooksSection.kt         # Book reader with themes, TOC & highlights
    ├── VguPgdcaStudySection.kt        # PGDCA modules + Code Tracer / Viva / Synopsis Builder
    ├── VmouBlisStudySection.kt        # VMOU BLIS theory & practical papers
    ├── StudyLabToolsSection.kt        # Weak mock, typing, planner, heatmap & backup
    └── CommuteAudioPlayerDialog.kt    # Hands-free TTS playlist with sleep timer
```

---

## Building Locally
1. Open the project in Android Studio with **JDK 21** configured.
2. Sync Gradle and build the debug APK:
   ```bash
   ./gradlew :app:assembleDebug
   ```
3. Run unit/Robolectric tests (if configured):
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```

> **Note:** Do not commit secret keys or modify `signingConfigs` / `debug.keystore`. Optional AI features use Firebase AI Logic + App Check configured via `app/google-services.json`.

---

## Permissions Used
- `INTERNET` / `ACCESS_NETWORK_STATE` — Optional online AI helper and network status indicator.
- `POST_NOTIFICATIONS` — Requested at runtime for exam reminders and actionable flashcard notifications.
- `RECORD_AUDIO` — Requested at runtime for the optional Voice Quiz / Voice Coach.
- *Storage:* Zero broad storage permissions (`READ_MEDIA_*` / `READ_EXTERNAL_STORAGE` not requested). All document opening, backups, and exports use Android's Storage Access Framework (`OpenDocument` / `CreateDocument`) and Photo Picker (`PickVisualMedia`).
