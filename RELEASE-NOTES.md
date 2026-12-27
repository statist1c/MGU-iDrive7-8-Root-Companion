## v0.9.4

> **WARNING: UNTESTED ON A REAL BMW HEAD UNIT. USE AT YOUR OWN RISK.**

- Updated the bundled original source to upstream v1.4.1, commit 25ec75a.
- Included upstream fixes for Windows ENET broadcast address handling and clearer discovery-failure diagnostics, with the original regression tests.
- Preserved the upstream desktop window-sizing fix in the source snapshot; Android continues to use its own interface.
- Android still uses the selected USB Ethernet or experimental Wi-Fi network and an explicit diagnostic gateway. This update does not introduce Android automatic gateway discovery or prove new adapter compatibility.
- Retained the fixed settings gear and clean main-screen status symbols.
- Version 0.9.4, version code 11; same package and signing identity.

Full credit for the original rooting work goes to [cauliflowermossgrape](https://github.com/cauliflowermossgrape/idrive7-8-ssh-root). This app is an Android adaptation of that work. The upstream snapshot and original license are preserved.

### Validation
- 28 relevant offline tests passed. Android build, lint, signature and 16 KB alignment checks passed.
- No new physical-device or vehicle testing was performed.

## v0.9.3

> **WARNING: UNTESTED ON A REAL BMW HEAD UNIT.**

- Fixed the broken settings icon by replacing its text glyph with a drawn gear.
- Fixed garbled symbols in the main screen, including the No adapter message, status indicators, arrows and separators.
- Used Java Unicode escapes for display symbols to prevent the same encoding corruption.
- Removed the pre-release label from the in-app About text.
- Retained upstream safety fixes, USB Ethernet and experimental Wi-Fi ENET support.
- Version 0.9.3, version code 10; same package and signing identity.

Full credit for the original rooting work goes to [cauliflowermossgrape](https://github.com/cauliflowermossgrape/idrive7-8-ssh-root). This app is an Android adaptation of that work.

## v0.9.2 — Pre-release

> **WARNING: THIS APP IS UNTESTED ON A REAL BMW HEAD UNIT. USE AT YOUR OWN RISK. EMULATOR AND OFFLINE CHECKS DO NOT CONFIRM REAL-VEHICLE OPERATION.**

### Changes
- Updated the original backend to upstream commit b81ee6b, incorporating three upstream commits.
- Flashing now stops if the head unit repeatedly refuses programming mode after the retry window, before attempting SecurityAccess.
- Added the original author's regression tests for programming-session refusal and successful entry.
- Updated in-app guidance to recommend a full, verified restorable E-Sys coding backup (CAFD/NCD), with a warning that BimmerCode restores can be incomplete.
- Added upstream warnings about possible audio-coding faults and ISTA microphone calibration after flashing. Reflashing is not the remedy for these faults.
- Retained USB-C Ethernet, experimental Wi-Fi ENET, GitHub update checks, themes and the existing icon.
- Version 0.9.2, version code 9; same package and signing identity.

### Validation and limitations
- Four upstream programming-session tests, two preflight tests and all 14 Android coordinator tests passed without vehicle traffic.
- Android build, lint, APK signature and native alignment checks passed.
- Upstream desktop GUI tests could not run because the local Python environment lacks Tkinter.
- No physical phone, adapter or real BMW head unit was tested for this update.

### Credits
Full credit for the original rooting work goes to [cauliflowermossgrape](https://github.com/cauliflowermossgrape/idrive7-8-ssh-root). This app is an Android adaptation of that work. The upstream snapshot and original license are preserved.


# v0.9.1 РІР‚вЂќ Pre-release

- Included GPLv3, upstream credits and dependency license notices inside the APK.
- Added source fingerprints and matching source release packaging.
- Updated the app version to 0.9.1 (version code 8).
- Existing USB Ethernet, Wi-Fi ENET, updater and icon retained.

No real BMW head unit testing is claimed.

# v0.9.0 РІР‚вЂќ Pre-release

- Added GitHub app updater matching MGU Store Installer: automatic daily checks, manual Check now, optional previews, update notifications and release-note review.
- Downloads and Android installation require user action. APK size/hash, app package, version and signing certificate must match.
- Added matching update controls to Settings and defer checks/download/install during vehicle work.
- Retained both USB-C Ethernet and experimental Wi-Fi ENET, existing themes, icon and vehicle authorization safeguards.
- VersionName0.9.0 / versionCode7; same package and signing identity.

APK build, lint, offline policy tests and emulator checks passed. Live GitHub checks and daily-job registration were verified; a complete future-release APK download/install flow remains untested. GitHub publication is pending. v0.8.0 users must manually install the first updater-enabled APK.

No physical phone, adapter or real BMW head-unit testing is claimed. Full credits for the original rooting work remain with https://github.com/cauliflowermossgrape/idrive7-8-ssh-root . This is an independent Android adaptation.
