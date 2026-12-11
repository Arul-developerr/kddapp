# THULIR / துளிர் — Development Handoff v1
**Target:** Native Android app for Tamil Nadu farmers, buyers, mentors and shops; separate protected admin workspace. 103 approved screen IDs, 14 modules.
## How to start in Google AI Studio
1. Open https://aistudio.google.com/ and select Build, Android (not web). The native Android target is Kotlin + Jetpack Compose. Original project document allowed Kotlin or Flutter; use Kotlin for this build. Flutter remains an alternative outside this workflow, not a second codebase.
2. Download the design ZIP and extract it. Keep screen IDs and filenames unchanged. Upload the master prompt, screen/spec JSON, design system, schema, architecture, phase plan, test plan and the relevant PNGs/assets to the AI Studio project/prompt as supported. Do not assume AI Studio can read a private Drive link or parse a ZIP automatically. If upload limits apply, attach files per phase and keep the ledger.
3. Paste 01_MASTER_DEVELOPMENT_PROMPT.md. Ask it to implement phase 0 first; after passing its exit gate, prompt it to implement the next phase. Use the exact approved reference PNGs; do not recreate the app as a web wrapper or use screenshots as flattened UI.
4. Configure separate Firebase dev/prod projects yourself; never paste production credentials or service-account JSON into prompts. Use local fixtures first, then emulator, then live integrations.
5. Download/export the Android project, open in Android Studio, test on physical low-end phones and Android emulator. Do not ship before all release gates pass.
## Files
- 01 Master prompt; 02 screen specifications (all 103) + machine-readable JSON; 03 design system; 04 data schema; 05 architecture; 06 phases; 07 testing; 08 API contracts.
- Cinematic V2 design ZIP: PNGs + HTML mockups + assets, fonts, interaction-state examples. HTML is visual reference, not the native build target.
## Scope
MVP = actual auth/profile, schemes, price compare, produce/cattle marketplace, chat, simple moderation, Tamil, offline. Extended modules are accounted for across all 103 screens, but only marked working when actually implemented. No payments, escrow, fulfilment, official scheme submissions, or AI diagnosis.
## Source priority
Project requirement PDF -> this handoff's explicit architecture decisions -> 103-screen inventory -> approved cinematic visual references -> design methodology/handoff PDFs. Where mock data conflicts with live facts, use verified content and transparent states, never copy claims as truth.
## Reference docs
- https://ai.google.dev/gemini-api/docs/aistudio-build-mode
- https://firebase.google.com/docs/firestore/security/test-rules-emulator
- https://firebase.google.com/docs/rules/emulator-setup
