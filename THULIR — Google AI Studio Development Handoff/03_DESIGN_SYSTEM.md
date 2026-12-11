# THULIR Cinematic Design System — Android implementation
## Design intent
Rooted in agriculture, modern but culturally familiar. Preserve approved V2 visual reference: full-bleed landscape art blending into forest gradient, editorial ivory/lime titles, tactile paper cards with content-specific miniature images, luminous primary actions and organic bottom dock. Hero imagery is decorative; useful data is never baked into an image. Do not use image assets from external websites without licensed rights. Bundle the supplied assets after checking font license notices; retain attribution as required. Each screen has an immutable PNG reference and functional specification.
## Tokens
| Token | Hex / Type |
|---|---|
| Background/deep | #062419 |
| Forest/surface | #092C1E |
| Raised green panel | #214D32 to #163B25 |
| Text on dark | #FFFCEF |
| Secondary on dark | #DCE9CE |
| Paper | #FFFDF4 to #E6E5C8 |
| Ink | #142F23 |
| Muted ink | #4B5F4F |
| Primary lime | #EFFFA3 to #B5E94A |
| Accent | #DAFA72 |
| Sage | #E5EFC4 |
| Line | #D5DFBA |
| Gold | #D7C778 |
| Warning on ivory | #7F4D1D |
| Error on ivory | #A33E33 |
Use contrast-tested semantic variants for disabled, warning and error. Never rely on colour alone: icons, labels and text. Avoid white-on-lime.
## Type and layout
Fraunces display 32–40sp regular; key metric 32–44sp; Manrope title 20sp bold, section 18sp bold, card title 16sp semibold, body 14–16sp, metadata 12–13sp, button 15–16sp bold; Noto Sans Tamil for Tamil script/fallback. Tamil line height 1.4–1.6; system font size 200% must wrap, not clip. Do not force display text into one line. 4/8/12/16/24/32dp spacing; gutters 20–22dp, 12dp compact. Baseline reference 430dp logical width (PNG 860px, independent layout). 320–599dp one-column, grids 2-up only when text fits; 600dp+ use constrained content or adaptive two-pane list/detail. Respect safe areas, keyboard insets and Android system bars. Long screens scroll; CTA stays accessible, content never obscured. Touch minimum 48dp. Text contrast target WCAG AA 4.5:1 (large text 3:1), nontext meaningful control outlines 3:1.
## Component contracts
- **CinematicScaffold:** WindowInsets; hero art from env-* WebP by module; dark scrim at left/top for type; content gradient to soil/green. Header with back, sprout wordmark, search and bell. Onboarding uses minimal header. Search and bell have 48dp target and descriptions.
- **EditorialHero:** eyebrow + title + highlighted last word when appropriate + subheading + accent bar; compact for forms/settings. No status bar baked into app art.
- **GlassFieldCard:** gradient paper, 18–24dp radius, soft top rim and offset shadow; optional contextual image 90–120dp cropped, never overlaps title. State badge + text + trailing action. For scheme discovery include authority, nearest verified deadline, checklist progress, link; don't invent benefit values.
- **SmartBanner:** green gradient, relevant image 30–35% width, title/body, one CTA; dark contrast overlay. Home weather, eligibility and farm summaries adapt independently.
- **LimeButton:** pill, 52–56dp minimum, clear action; pressed scale ~0.98, disabled subdued with reason, progress spinner and no double-submit.
- **ChoiceChip:** 40dp visual, 48dp target, selected lime + check/semantics; horizontal scroll or wrap. Filters show result count.
- **OrganicDock:** five main items Home (10), Schemes (15), Create (32), Market (23), Community (44). Active lime with readable dark icon/label, centered create round raised, not on onboarding/focused forms or chat. Back to origin; tab state retained.
- **Field/OTP:** visible labels, clear mandatory indicators, single text field for OTP with six visual cells, input type, error helper, accessible IME actions, password/secrets not logged.
- **List/grid/timeline:** LazyColumn for large lists, stable keys, pagination; photos with relevant alt/semantics, decorative imagery excluded. Timelines distinguish past/active/future by labels.
- **Chart:** actual data, axis/units/source/gaps, table equivalent; no decorative trend pretending to be data.
- **Status and states:** skeleton (not flashing), empty with action, offline cached banner + date, pending sync, recoverable error + retry, validation inline, success confirmation, destructive alert, stale info. Reference design-system/interaction-states.html. Use semantic status messages, Snackbar undo where reversible.
- **Voice:** press-to-listen, explicit microphone consent and recording state, editable transcript, stop/cancel; text fallback.
## Animation
120–180ms selection/press; 220–300ms page/expansion; easing via standard Compose motion; calm only, no continuous parallax; skeleton minimal and no flash. Honor reduced system animation scale; screen reader focus follows route; no automatic voice playback. Avoid GPU-expensive blur on low-end devices (gradient imitation); downsample and cache WebP.
## Visual QA
Compare every screen PNG while checking actual usability rather than pixel-matching simulated mock text. Check Tamil, English, 320/360/430/600dp widths, font 1.0/1.3/2.0x, keyboard, long names, empty/offline, TalkBack. Review high brightness outdoors and low data mode. Visual golden tests representative 10/15/23/40/53/70/81/98 plus per-screen capture in ledger. Use a distinct module art direction: onboarding dawn; schemes civic/agriculture; marketplace produce/seed/cattle/tractor; community people; farm diorama; weather rain; finance ledger; AI seedling; profile farmer; admin institutional. Do not use real identity details from sample designs.
