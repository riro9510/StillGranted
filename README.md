# StillGranted

An Android library that tells you whether a special permission is actually working, not just whether it was granted.

## The problem

On many Android devices, a permission can look granted while the feature behind it has stopped working. The clearest case is accessibility services: the user turns the switch on, the system shows it as enabled, and some time later the manufacturer's battery or memory manager kills the service. The switch stays on. The app believes everything is fine. The user believes everything is fine. Nothing works.

This is not rare and it is not random. It happens most often on Xiaomi, Redmi and POCO devices, followed by Oppo, Realme, OnePlus, Vivo, Samsung, Huawei and Honor, and each manufacturer hides the setting that fixes it in a different place. Most apps answer this with a generic "please enable the permission" screen that the user has already seen and already followed.

StillGranted started from that exact failure in a parental-control app, where a service that silently stops is worse than one that was never enabled.

## What StillGranted does

- **Knows the difference between "enabled" and "working".** For an accessibility service it reports one of four states: `DISABLED`, `CONNECTING`, `CONNECTED` or `STALLED`. `STALLED` means the user did their part and the system undid it.
- **Exposes that state as a Kotlin `Flow`**, so an app can react when a service dies instead of finding out from a user complaint.
- **Identifies the manufacturer** and its known restrictions, so the app can explain the fix that applies to that phone.
- **Ships brand-specific instructions** for the settings a library cannot read, such as autostart, background pop-ups, sleeping apps and Android 13 restricted settings. Default languages are planned for Spanish, English, Portuguese, Hindi and Chinese, and apps can add their own through normal Android resources.
- **Offers an optional Compose layer** that wraps the content that depends on a permission and shows the right guidance when that permission is not really working.

## What it does not do

- It does not grant permissions, bypass system protections or use hidden APIs.
- It does not promise to keep a service alive. It tells the truth about its state and helps the user fix it.
- The core module has no UI and no dependencies beyond AndroidX Core.

## Design principles

1. **Report what the system actually does.** `Settings.Secure` is the source of truth for what is enabled, `AccessibilityManager` for what is bound and running. When they disagree, that disagreement is the information.
2. **Detect what can be detected, guide what cannot.** Some restrictions can be checked from code; others can only be explained. The library says clearly which is which.
3. **Every manufacturer rule is backed by real reports.** Behavior is collected from public bug reports and developer complaints, grouped by brand, before it becomes code.
4. **Small, tested and boring.** Pure logic stays free of Android classes so it can be unit tested without a device.

## Modules

| Module | Purpose | Status |
| --- | --- | --- |
| `core` | Manufacturer detection, permission states, `Flow` API | In progress |
| `compose` | Permission gate composable and localized guidance | Planned |
| `app` | Sample app for manual testing on real devices | Scaffold |

## Status

Early development. The API will change until the first release. Minimum SDK is 24.

## Contributing

Reports from real devices are the most valuable contribution: brand, model, Android and skin version, which permission, and what happened. Each one makes the manufacturer rules more accurate.
