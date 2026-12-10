# Aurum A4 / Muse device bridge

Status: **experimental phone-side action preview**. It is not a live Muse
connector and does not allow Muse to remotely control the phone today.

## What has been implemented

- Allowlisted commands: AURUM:HOME, AURUM:BACK, AURUM:RECENTS,
  AURUM:NOTIFICATIONS, AURUM:QUICK_SETTINGS, AURUM:SETTINGS and
  AURUM:OPEN_APP:com.example.app.
- Android Share (text/plain) can prefill the command preview, but it never
  executes anything automatically. An in-app confirmation is required.
- Optional AccessibilityService, enabled only by the phone owner in Android
  settings. It performs approved global navigation, never captures screens
  or reports activity in the background.
- Normal A3 Core-linked chat and voice continue unchanged. Local bridge
  commands work without Aurum Core, credentials or an AI model.

## How to validate

1. Install the branch's debug APK.
2. In Aurum's new Device Bridge section, enter AURUM:SETTINGS and approve.
3. Enable the Aurum Device Bridge service in Android Accessibility settings.
4. Test AURUM:HOME, AURUM:NOTIFICATIONS, and
   AURUM:OPEN_APP:com.android.settings with individual approvals.
5. Share an AURUM:HOME text snippet from another Android app to Aurum.
   Confirm it is only prefilled and does not run until approved.
6. Revoke Accessibility access and confirm global actions stop.

## Next milestones (NOT yet included)

A4.1: Locally scoped app commands, explicit user-approved screen reading,
file picking via Android SAF, action receipts, stop/cancel, audit log,
and defensive checks before sensitive app interactions.

A4.2: Validate Meta Muse custom connector transport with a non-sensitive,
read-only test API. Meta's official docs confirm custom connectors but do not
guarantee an Android-local protocol. Muse runs remotely and cannot directly
reach the phone's localhost. Seamless control needs a documented transport,
normally an authenticated public HTTPS relay or equivalent; this conflicts
with the original strict no-backend goal.

A4.3: Only after transport validation, implement expiring per-device tokens,
device-initiated connections, explicit on-phone approvals, per-action scopes,
rate limits, revocation, sanitized logs, and request/response verification.
No exposed ADB, arbitrary shell, remote file dump, or unreviewed remote UI
streams.

A5: Semantically targeted gestures, step verification, error recovery and
short-lived actions, with extra approval for payments, deletions, credential
entry, messages, permissions or protected personal data.

## Important limits

- Android sandbox restrictions still apply. Never promise every private
  application file or protected screen will be accessible.
- Muse custom connector compatibility is unverified for this repository.
- No credentials, screenshots or private files are uploaded by this commit.
- The default branch remains unchanged pending review and QA.
