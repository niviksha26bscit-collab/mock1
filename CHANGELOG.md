# Changelog

All notable commit-by-commit progressions for this project are documented in this file (most recent first).

---

## [f49efa9] - 2026-12-31 14:23:02 IST

- **Progression**: `27db668` --> `7d3fbfc` --> `f49efa9`
- **Old Commit Hash**: `27db668`
- **New Commit Hash**: `f49efa9`
- **Timestamp (IST)**: `2026-12-31 14:23:02 IST`
- **Commit Message**: `feat: add bookmarks, rights quiz module, and government welfare schemes`

### Progression Summary
Added persistent bookmarking via BookmarkManager, added bookmark icons to every rights, category, law, scheme, and detail card, and created BookmarksScreen with filter chips.
Created QuizScreen with 8 interactive multiple-choice questions on senior citizen rights and Indian laws, instant answer feedback, explanations, and a score summary.
Added GovernmentSchemesScreen detailing 7 Indian senior citizen welfare schemes (IGNOAPS, AB-PMJAY, SCSS, RVY, AVYAY, Jeevan Pramaan, NALSA) with official reference links.
Wired Bookmarks, Quiz, and Government Schemes routes and banner cards into HomeScreen, BookmarksScreen, and CareviaNavHost.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-31__14-05-14.log captures this VS Code session covering prompts 17 (bookmarks), 18 (quiz module), and 20 (government schemes).
It records typing the request to stage only carevia/ files, push to GitHub, and show the commit hash and total commit count.
It also records the chosen commit message summarizing bookmarks, the rights quiz module, and government welfare schemes.
All committed files match the carevia/ changes, while the keylogger log files remain untracked and unstaged.

---

## [27db668] - 2026-12-31 13:18:37 IST

- **Progression**: `9c5248a` --> `cfcfffb` --> `27db668`
- **Old Commit Hash**: `9c5248a`
- **New Commit Hash**: `27db668`
- **Timestamp (IST)**: `2026-12-31 13:18:37 IST`
- **Commit Message**: `add legal categories indian laws awarness and detailed legal guide pages`

### Progression Summary
Added the 6 legal categories (Maintenance Rights, Property Rights, Healthcare, Pensions, Protection, and Government Welfare Schemes) with LegalCategoriesScreen and aligned Featured Rights.
Added IndianLegalAwarenessScreen featuring the Maintenance and Welfare of Parents and Senior Citizens Act, 2007 and 7 related Indian laws/schemes with official government links and helplines.
Added LegalDetailScreen with a parameterized route (legal_detail/{categoryId}) displaying full explanations, real-life examples, important points, helplines, and official references for every category.
Wired navigation from HomeScreen, LegalCategoriesScreen, and Featured Rights dialogs via CareviaNavHost.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-31__13-01-09.log (1 byte) is empty; the latest populated log remains 2026-12-31__12-00-05.log (4.9 KB).
That log covers the earlier session through prompt 12 (Senior Citizen Rights), while prompts 13–15 were captured directly in this chat session.
The committed changes match the prompt 13–15 deliverables across carevia/ (LegalCategoriesScreen, IndianLegalAwarenessScreen, and LegalDetailScreen).
All keylogger log files remain untracked and unstaged outside the commit.

---

## [9c5248a] - 2026-12-31 13:02:21 IST

- **Progression**: `36124b4` --> `1fe8e58` --> `9c5248a`
- **Old Commit Hash**: `36124b4`
- **New Commit Hash**: `9c5248a`
- **Timestamp (IST)**: `2026-12-31 13:02:21 IST`
- **Commit Message**: `add senior citizen rights screen with plain language explanations`

### Progression Summary
Added the SeniorCitizenRight model and seeded 6 plain-language rights topics in CareviaRepository.
Exposed seniorCitizenRights through CareviaUiState and CareviaViewModel for reactive display.
Created SeniorCitizenRightsScreen with large readable typography, search, expandable cards, checklists, helpful tips, and an awareness notice.
Added CareviaRoute.SeniorRights and linked it from the HomeScreen quick access card and Senior Rights category card.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-31__12-00-05.log (4.9 KB) records the prompt 12 request for explaining senior citizens' legal rights in simple, understandable language.
A newer log file, 2026-12-31__13-01-09.log (1 byte), is currently empty at the start of the commit step.
The committed changes match the prompt 12 implementation across carevia/ with the Senior Rights screen and Home Dashboard wiring.
All keylogger log files remain untracked and unstaged outside the repository commit.

---

## [36124b4] - 2026-12-31 12:57:58 IST

- **Progression**: `c2aab72` --> `36124b4`
- **Old Commit Hash**: `c2aab72`
- **New Commit Hash**: `36124b4`
- **Timestamp (IST)**: `2026-12-31 12:57:58 IST`
- **Commit Message**: `feat: add auth persistence, forgot password, profile settings, and home dashboard`

### Progression Summary
Added local authentication persistence and salted PBKDF2 password hashing via AuthManager and PasswordHasher.
Implemented the email-based Forgot Password flow with ForgotPasswordScreen, 6-digit hashed recovery codes, expiry, and navigation from LoginScreen.
Enhanced ProfileScreen with user details, persisted notification/account settings, edit name and change password dialogs, and logout confirmation.
Rebuilt HomeScreen into a dashboard featuring a welcome message, live search, quick access cards, legal categories, and featured rights.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-31__12-00-05.log (4.0 KB) captures this session in VS Code working across prompts 7 through 11.
It records typing requests for registration, authentication/session persistence, forgot password email recovery, user profile settings, and the home dashboard.
It also records the instruction to stage only carevia/ files, use the chosen feat commit message, commit, push, and report the commit hash and count.
All committed files match the staged carevia/ feature changes, while the keylogger log files remain untracked and unstaged.

---

## [a2b4a70] - 2026-12-10 23:51:22 IST

- **Progression**: `a46535e` --> `57bde24` --> `a2b4a70`
- **Old Commit Hash**: `a46535e`
- **New Commit Hash**: `a2b4a70`
- **Timestamp (IST)**: `2026-12-10 23:51:22 IST`
- **Commit Message**: `chore(template): single-copy agent layout and 5-step build prompt`

### Progression Summary
Removed the duplicate root .agents/, keylogger/ and .opencode/commands copies so setup/ is the single home for the agent.
Added a root opencode.json that registers the nested skill, loads setup/AGENTS.md and defines /commit from setup/COMMIT_COMMAND.md.
Renamed the app folder SRC/ to Source-Code/ and rewrote PROMPT.md as a five-step build plan with commit checkpoints, screenshots, APK and AAB output.
Deleted the 53.63 MB apk/app-release.apk artifact and repointed setup docs, SKILL.md and update_changelog.py to setup/ paths.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-10__22-20-26.log (6.8 KB) covers this session in VS Code on application-02.
It records the OpenCode chat asking which files matter, the request to stop duplicating the agent, and the SRC to Source-Code rename.
It also shows edits to PROMPT.md, README.md and COMMIT_COMMAND.md, plus typing /commit.
A newer log, 2026-12-10__23-00-00.log, is empty, and no root keylogger/ logs exist because that folder was removed.

---

## [a46535e] - 2026-12-10 22:34:40 IST

- **Progression**: `None (Initial Commit)` --> `a46535e`
- **Old Commit Hash**: `None (Initial Commit)`
- **New Commit Hash**: `a46535e`
- **Timestamp (IST)**: `2026-12-10 22:34:40 IST`
- **Commit Message**: `first commit on the opencode`

### Progression Summary
Added the commit-progression-changelog-builder skill and the /commit slash command.
Documented the mandatory two-commit changelog workflow in AGENTS.md and PROMPT.md.
Promoted the keylogger to keylogger/ with logs/.gitkeep tracked and binaries/logs ignored.
Captured the initial project template (docs, assets, APK) in the repository's first commit.

### Keylogger Report
keylogger/Windows/logs/ contains only .gitkeep; no promoted-keylogger .log exists for this session.
The active keylogger is klog_main.exe (pid 11636) running from setup/keylogger/Windows/, writing to setup logs.
Its newest log, 2026-12-10__22-20-26.log, records the VS Code edits and git add/commit typing behind this commit.
No root-path keylog matched this commit; start the promoted keylogger/Windows copy to populate that folder.

---
