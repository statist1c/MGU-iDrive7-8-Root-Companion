# v0.9.4 validation

- Updated upstream pin from b81ee6b768a77aab754900560a71657ad9724fcd to 25ec75ac59e1ca07b81ee07f5030afb26c8bb887 (upstream v1.4.1).
- All 41 vendored files match the original commit byte-for-byte, including its Unlicense.
- Ten upstream discovery tests, four programming-session abort tests and 14 Android coordinator tests passed: 28 total, without vehicle traffic.
- Android assembleDebug and lint passed (0 errors, 41 warnings).
- APK version 0.9.4 / code 11, package dev.mgu.standalone, Android 8.0+, ARM64 and x86_64.
- APK signature verified. Existing debug signing certificate retained: 9bdd954bb11f0235a25b6a7a8179c04b5ffc8afa0a45ccbe24aa50ad82f1d32c.
- ZIP alignment passed; all 140 native ELF libraries passed 16 KB checks.
- Updated discovery.py, ssh_enable.py and original license verified inside the APK's backend.zip.
- Source fingerprint and matching source ZIP verified by release packager.
- Settings gear and ASCII/Unicode-escaped main-screen source retained; UI changes are limited to the version label.

The upstream Windows discovery and desktop GUI fixes do not add Android automatic gateway discovery. Android still requires an explicit diagnostic gateway and uses its selected-network routing. No new Android emulator, desktop GUI, physical-phone, adapter or real vehicle run was performed for this version. UNTESTED ON A REAL BMW HEAD UNIT.
