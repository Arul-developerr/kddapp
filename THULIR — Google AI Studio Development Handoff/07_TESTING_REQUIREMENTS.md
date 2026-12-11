# Test strategy and release acceptance
Targets below are proposed acceptance criteria, not measured results. Add test IDs to the 103-screen ledger; every row must pass corresponding acceptance plus shared checks.
## Test layers
- Unit (JVM): eligibility all/false/unknown, missing/null deadline sort, Haversine 0 and radius boundary, normalized packs, stale cutoff, paise arithmetic and rounding, net proceeds and profit, date/timezone, role transitions, validation, outbox conflicts.
- Repository integration: deterministic demo; Firebase emulator for Auth/Firestore/Storage/Functions where supported; test rules allow/deny via emulator. Test network/API parser invalid/missing JSON, stale data, timeout/retry, no billing reliance.
- Compose UI: every route stable semantics testTag screen_001…103; each primary CTA, back, deep link with bad ID, no dangling route; state variants loading/empty/error/retry/offline. Golden screenshots in both locales and at common widths. 
- End-to-end: real emulator and low-end physical Android devices on Wi-Fi and throttled network. Manual tests with consented farmers (target 5 minimum) and buyer/shop/admin personas; no actual personal credentials in fixtures.
## Functional assertions
| ID | Scenario | Expected |
|---|---|---|
| F01 | First launch → Tamil → login → OTP wrong/expired/correct → role/setup | Recovery, cooldown, persist session; correct home |
| F02 | Deny location; manually select district | Works without GPS |
| F03 | Scheme filtering, expired/unknown deadline, eligibility true/false/unknown | Correct rules/reasons; official source, dates, no approval promise |
| F04 | Save checklist and guide offline, restart, reconnect | Data persists; one sync; conflict indicated |
| F05 | Create produce/seed/cattle/equipment draft, media fail then retry, publish | Correct type fields, one publish, no leaked metadata |
| F06 | Two buyers accept same limited stock concurrently | Atomic stock/offer state; only valid quantities |
| F07 | Shop price update, different pack units, stale rates, radius edge | Correct ordering and true cost |
| F08 | Group/post/answer/helpful, report and block | Permissions, one vote, moderated item hidden |
| F09 | Send chat offline then restart/reconnect | Only participant; one message, pending/retry |
| F10 | Set farm activity across local midnight, edit/delete | IST correct; reminders respect permission |
| F11 | Weather/mandi provider timeout and stale response | Last valid cache timestamp; no fake live data |
| F12 | Finance income ₹1000 expense ₹250.50 | ₹749.50 net, exact paise; export only owner's data |
| F13 | Net selling 10kg × ₹20 - ₹50 transport - ₹10 commission | ₹140 net proceeds (not profit) |
| F14 | Voice denied, no Tamil STT, AI unconfigured/unsafe query | Typed fallback, honest error, sources or uncertainty |
| F15 | Account privacy opt in/out, block, sign out/deletion | Contact hidden by default; private cache cleared |
| F16 | Admin publishes scheme missing source, unauthorized role escalation, review | Deny invalid; audit valid; no self-verification |
| F17 | Labour/rental/group buy/transport request | Request states only, no payment or booking claims |
| F18 | Notification tapped after deleted object; app killed/reopened | Safe fallback; dedup, no private push payload |
## Security deny tests
Anonymous read private doc; farmer reads other farm/ledger/draft, changes role/verified flag, posts under other UID; buyer modifies seller listing; shop changes other shop price; nonparticipant chats/read media; blocked user sends chat; unverified shop submits rates; duplicate offer acceptance; invalid admin custom claim; non-admin writes schemes/audit; upload >limit or invalid MIME/path; rate limit/OTP abuse; request forged uid/owner; API key in APK/static config. All must deny. Verify protected server functions separately because Admin SDK bypasses Firestore rules. Ensure signed private media access expires. No open read/write rules.
## Accessibility and responsive
320/360/430/600dp, Android API 26 and current emulator/target, font scale 1.0/1.3/2.0, Tamil expansion, portrait and landscape, keyboard, TalkBack, focus order, 48dp target, contrast and non-colour cues, motion scale 0. Charts have tables. Test low-data switch and reduced image resolution. Visual QA all 103; verify meaningful task-specific compositions, no clipped content, no screenshot UI.
## Performance goals
On representative low-end Android device (record CPU/RAM/OS), target cold start <=3 s to usable demo home (excluding OTP/network), cached main screen <=1 s, smooth scrolling under profiler, network results <=3 s on defined good connection or skeleton + cancel/retry. Paginated 20–30, image compression, no unbounded reads, check memory after repeated navigations, low disk behavior. Offline operations must resume exactly once. Measure rather than claim. Usability: first-run completion, scheme search and price compare task success target ≥80% among small pilot; report raw count and observed friction.
## Release gate
No blocker/high severity: crash, data leakage, wrong money, fake eligibility, unusable navigation, inaccessible core action. All 103 route tests, phase gates, signed build and verified configuration, dependency/license review, clear privacy/retention, security rule test report, demo-vs-real checks, manual representative device walkthrough. Document failed tests, severity and owner; never mark verified if tool unavailable.
