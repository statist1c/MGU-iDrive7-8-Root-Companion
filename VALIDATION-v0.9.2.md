# v0.9.2 validation вЂ” 3 December 2026

- Android assembleDebug and lint passed.
- Package dev.mgu.standalone, version 0.9.2, version code 9; Android 8.0+; ARM64 and x86_64.
- APK signature verified. Existing debug signing certificate retained: 9bdd954bb11f0235a25b6a7a8179c04b5ffc8afa0a45ccbe24aa50ad82f1d32c.
- ZIP alignment passed; all 140 native ELF libraries passed 16 KB alignment checks.
- Four programming-session abort regression tests, two preflight tests and 14 Android coordinator tests passed during upstream integration.
- All 40 vendored upstream files match b81ee6b768a77aab754900560a71657ad9724fcd byte-for-byte; generated backend.zip contains its updated flash engine.
- Upstream desktop GUI tests could not import Tkinter. No desktop GUI test pass is claimed.
- Matching source release packaging verified the embedded source fingerprint.

No new emulator/UI run, physical phone, adapter or real BMW head unit was tested for v0.9.2. UNTESTED ON A REAL BMW HEAD UNIT. Earlier v0.9.1 UI automation limitations remain applicable.
