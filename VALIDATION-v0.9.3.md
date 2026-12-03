# v0.9.3 validation

- Android assembleDebug, assembleDebugAndroidTest and lint passed.
- Targeted Android emulator instrumentation passed in light and dark modes: drawn header gear, clean connection-status symbols and opening Settings through the header control.
- Light and dark main-screen captures visually reviewed. Emulator reports IP setup needed because its eth0 interface exists; the No adapter branch was checked in source, not observed live.
- Restored all 22 non-ASCII symbol occurrences against the known-good v0.9.1 source, preserving newer backup/audio guidance. Display symbols now use Java Unicode escapes; main-screen Java source is ASCII.
- APK signature and 16 KB ZIP alignment verified; all 140 native libraries pass 16 KB ELF alignment.
- Version 0.9.3, code 10. Existing debug signing certificate retained. Regular-release wording in About; no GitHub release created.
- Matching source fingerprint verified by release packager.

UNTESTED ON A REAL BMW HEAD UNIT. No physical phone, adapter, flashing or vehicle traffic was used for these checks.
