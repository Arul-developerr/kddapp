# Development implementation roadmap
Use ledger 103 rows, each screen progresses UI_ONLY → MOCK_WORKING → INTEGRATED → VERIFIED. No phase complete on pretty screenshots alone. All reference assets in V2 design ZIP. Every phase tests role checks, Tamil, offline/error and route integrity; preserve earlier routes.
| Phase | Scope and screen IDs | Exit gate |
|---|---|---|
| 0 / foundation | 001–009 route skeleton; theme, assets, NavGraph, state/repository interfaces, Room, fixture mode, test harness | Gradle debug builds; app runs native; no network required; type, media, navigation and font scale smoke |
| 1 / identity and home | 001–014, 085–089, 091–092 | OTP demo/emulator, role/location/profile persist, home service routing, search, notifications, profile and settings; unauthorized admin denied |
| 2 / schemes | 015–022 | Verified-source schema, filters, eligibility tests, checklist/offline, reminders, personal tracker; demo tagged |
| 3 / marketplace | 023–037, 096 | Produce/seeds/cattle/equipment list & detail; draft/publish, saved, offers, contact consent, concurrent accept; no payment |
| 4 / price transparency and merchants | 038–043, 093–095, 097 | Exact SKU, radius, distance/price rank, stale handling, cost calculator, verified shop writes |
| 5 / community and messaging | 044–052 | Groups, posts, answers, mentor, participant chat, moderation, block/report; permissions and spam checks |
| 6 / farm and advisory | 053–065, 090 | Farm/season, activity/calendar, forecast, crop guides, soil/pest, offline downloads and source freshness |
| 7 / mandi and finance | 066–074 | Mandi data adapter, charts/table, net selling calculation, private ledger and export |
| 8 / farm services | 075–080 | Equipment rental, labour, transport, group buying, officer directory; request-based, no payments |
| 9 / AI and voice | 081–084 | Server-side grounded Gemini adapter or explicit mock/unconfigured state, voice permission fallback, history consent |
| 10 / admin and hardening | 098–103 + cross-module | Custom claims, audited decisions, scheme publishing, listing moderation, analytics, secure rules, final regression |
| 11 / release | all 103 + interaction states | Device tests, localization, accessibility, full source code, release checklist; no release with P0/P1 issues |
## Dependencies and priority
Admin verification/publish capability needed in phases 2–5: implement minimal server-only admin fixtures/commands and restricted access from phase 0, final admin UI in phase 10. Core college prototype emphasizes phases 1–4 plus minimal 5, 10 and cross-cutting localization/offline. Extended 6–9 are planned, not a claim of completed implementation. 
## Phase prompt template
"Read START_HERE, master prompt and current ledger. Implement phase [n], screen IDs [list]. Use approved PNGs and existing components. Implement real state and navigation against fixtures, adapters and tests; never break previous stages. Update ledger with honest status and current blockers. Run build/tests available, provide screenshots and validation report. Do not advance until gate passed."
## Required code handoff at each phase
Source, Gradle catalog, local setup, sample config without secrets, backend functions/rules/indexes, deterministic fixtures, test scripts/results, screen screenshots, known issues, migration/rollback notes. Actual project generation and deployment are downstream work.
