# Upstream integration — 3 December 2026

Updated vendor/upstream from 6d4928e6dca9812e7882318afdd7cba9840c2d62 to b81ee6b768a77aab754900560a71657ad9724fcd.

## Changes

- e1d0bdd: abort when programming-session refusal persists beyond the retry window; do not continue to SecurityAccess.
- ed80194: document upstream reports of audio coding/calibration faults after flashing.
- b81ee6b: recommend full E-Sys coding backup/restore and warn against incomplete BimmerCode restores. The original README's optional service text remains in the unchanged vendor snapshot.
- Adapted Android setup, backup and confirmation text and safety dialog to the new backup/audio guidance.
- Updated third-party provenance. Preserved original license and full credits.

## Checks

- All 40 upstream files verified byte-for-byte against the pinned commit.
- Generated backend.zip contains the exact updated flash engine and original license.
- Four programming-session abort regression tests and two existing preflight tests passed.
- All 14 Android coordinator tests passed, including wired/Wi-Fi validation and live-identity/write guards.
- Android Java compilation and lint passed.
- Upstream desktop presentation tests could not import Tkinter, which is absent from the local Python environment. These are desktop GUI tests; they are not claimed as passed.

Source preparation only. Version remains 0.9.1; no new APK, release or GitHub publication was performed. Existing release artifacts were preserved. No phone, adapter or real BMW head unit was tested. UNTESTED ON A REAL BMW HEAD UNIT.