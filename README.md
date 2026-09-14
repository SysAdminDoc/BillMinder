![BillMinder hero](assets/marketing/billminder-hero.png)

![Version 2.4.1](https://img.shields.io/badge/version-2.4.1-62A5FF?style=for-the-badge)
![MIT license](https://img.shields.io/badge/license-MIT-75E5A5?style=for-the-badge)
![Android 8+](https://img.shields.io/badge/Android-8.0%2B-62A5FF?style=for-the-badge)
![Offline](https://img.shields.io/badge/network_permission-none-75E5A5?style=for-the-badge)

<p align="center">
  <a href="https://ko-fi.com/X8K126YVER">
    <img height="42" src="https://storage.ko-fi.com/cdn/kofi2.png?v=3" alt="Buy me a coffee on Ko-fi" />
  </a>
</p>

<p align="center">
  <sub><em>If this project helps you, a coffee helps me keep working on it.</em></sub>
</p>

# BillMinder

BillMinder keeps recurring bills, due dates, and payment history on your phone. No account. No bank connection. No internet permission.

[Download the latest APK](https://github.com/SysAdminDoc/BillMinder/releases/latest) • [See the app](#inside-the-app) • [Build from source](#build-from-source)

## Why BillMinder

Most bill apps begin by asking for financial access. BillMinder takes the opposite approach. You enter the bills you care about, choose when to be reminded, and keep the full record locally.

- Track weekly, biweekly, monthly, quarterly, yearly, or one-time bills.
- See each real occurrence on the calendar. Missed payments stay overdue instead of vanishing into the next cycle.
- Set two reminders per bill, then act from the notification with Paid, Snooze, or Tomorrow.
- Plan with monthly totals, category budgets, cash-flow forecasts, and a 12-month view.
- Keep bills in their native currencies and use bundled offline exchange rates or your own overrides.
- Add encrypted receipt images or PDFs. OCR runs on the device.

## Inside the app

| Home | Calendar | Insights |
| --- | --- | --- |
| ![Home dashboard showing upcoming and overdue bills](docs/screenshots/v2.4.0/home.png) | ![Monthly bill calendar with due-date status](docs/screenshots/v2.4.0/calendar.png) | ![Forecasts, category totals, and spending trends](docs/screenshots/v2.4.0/insights.png) |

| Add a bill | Bill details | Settings |
| --- | --- | --- |
| ![Add bill form with quick templates](docs/screenshots/v2.4.0/add-bill.png) | ![Bill detail view with payment actions](docs/screenshots/v2.4.0/bill-detail.png) | ![Privacy, reminders, backup, and data settings](docs/screenshots/v2.4.0/settings.png) |

## Private by design

BillMinder declares no internet or location permission. It contains no analytics SDK, crash reporter, billing library, advertising code, or bank integration.

Receipt files stay encrypted in app-private storage. The OCR model ships inside the APK. The optional SMS scanner reads recent payment messages locally and is requested only when you turn it on. If you would rather not grant inbox access, share a single message to BillMinder instead.

Privacy controls can mask amounts inside the app and replace bill details on notifications, widgets, and the alarm screen. Biometric unlock always keeps a PIN fallback. Repeated incorrect PIN attempts trigger a delay that survives restarts.

## Reminders you can understand

BillMinder schedules reminders for 9:00 in your local time zone. Android 12 and newer normally grant its exact-alarm permission automatically. If exact timing is unavailable, the app uses a Doze-aware fallback and tells you the current state in Settings.

Android 14 and newer restrict full-screen alerts for most app categories. BillMinder falls back to a normal heads-up notification until you grant that optional access. It does not fail silently.

Reminders are rebuilt after a reboot, app update, clock change, or time-zone change. Unpaid bills get a separate overdue alert.

## Your data stays portable

An encrypted `.bmbak` file carries bills, payment history, split payees, supported settings, and receipt bytes. Restore verifies the whole file before showing a preview, then lets you merge or replace. A bad passphrase or damaged file leaves current data untouched.

CSV import includes a preview, learned column mappings, and presets for Mint, Tiller, and Empower. Exports cover payment history, year-end reports, Bluecoins, YNAB, and Actual Budget. The [portable backup format](docs/BACKUP_FORMAT.md) documents the container and its recovery behavior.

Android automatic app-data backup is disabled because a device transfer can copy encrypted receipt files without the device-bound key needed to open them. Use an encrypted `.bmbak` file when moving to another phone.

## Download and install

BillMinder is distributed as a signed APK for Android 8.0 and newer.

1. Open the [latest GitHub release](https://github.com/SysAdminDoc/BillMinder/releases/latest).
2. Download the release APK.
3. Allow installs from your browser or file manager when Android asks, then open the APK.

There is one build. Optional SMS scanning, full-screen reminders, and exact alarms stay off until you enable the matching feature.

## Permissions, plainly explained

| Permission | Why it exists |
| --- | --- |
| `POST_NOTIFICATIONS` | Bill reminders and overdue alerts. |
| `SCHEDULE_EXACT_ALARM`, `USE_EXACT_ALARM` | Delivering a reminder at its scheduled minute. |
| `USE_FULL_SCREEN_INTENT` | The optional alarm-style due screen. It stays off until enabled. |
| `READ_SMS` | The optional local scan of recent payment texts. Nothing from the scan leaves the device. |
| `RECEIVE_BOOT_COMPLETED` | Rebuilding reminders after a restart. |
| `VIBRATE`, `WAKE_LOCK` | Delivering a reminder while the device is sleeping. |
| `USE_BIOMETRIC`, `USE_FINGERPRINT` | Fingerprint or face unlock, including the pre-Android-9 compatibility path. |
| `FOREGROUND_SERVICE` | Added by ML Kit. BillMinder starts no foreground service. |
| `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | Added by AndroidX and restricted to the app's own process. |

`ManifestPermissionsTest` fails if a dependency adds an undeclared permission or introduces network or location access.

## Build from source

Use JDK 21 and an Android SDK with API 36 installed.

```bash
./gradlew :app:assembleDebug
```

Run the JVM tests and Android lint before installing a build:

```bash
./gradlew test
./gradlew lint
```

For a signed release, copy `keystore.properties.example` to `keystore.properties` and enter credentials for a keystore you control. The real file is ignored by Git.

```bash
./gradlew :app:assembleRelease
```

The signed APK is written to `app/build/outputs/apk/release/`.

## License

BillMinder is available under the [MIT License](LICENSE).
