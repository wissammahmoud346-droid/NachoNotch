# Nacho Notch Fork

This is an independently maintained fork of Nacho Notch. The original project's MIT license and copyright notice are retained in the repository's `LICENSE` file.

## Terms and privacy

Please read this document before enabling the overlay. This fork does not include Bugsnag or another crash-reporting/analytics SDK; diagnostic breadcrumbs are written to the local Android log only in debug builds. The app does not intentionally upload personal data.

## Usage

Install the app, grant Android's **Display over other apps** permission, then enable the included Quick Settings tile or the switch in the app. Hold the Quick Settings tile to open settings. You can adjust status/navigation overlay dimensions, corner masks, and icon styling.

The optional **Try overlay in fullscreen apps** setting is experimental and off by default. When enabled, the top black bar is attempted in ordinary apps that hide the status bar. Because the bar spans the top edge, it may cover or obscure app content. Turn the setting off if an app becomes difficult to use.

## Permissions

- `SYSTEM_ALERT_WINDOW` is required for the overlay and must be granted by the user in Android settings.
- `RECEIVE_BOOT_COMPLETED` allows the app to attempt restoring the enabled state after a normal boot or app update.
- A foreground-service notification is used while the overlay service runs.

## Behavior and limitations

The enabled state is stored locally. After a normal reboot or app update, the app attempts to restore the overlay if it was enabled, the overlay permission remains granted, and Android allows the background service to start. This is best-effort: OEM battery/auto-start controls, Android background-start restrictions, and notification/service policies can delay or prevent restoration. You may need to open the app and allow background activity in the phone's settings. This does not promise restoration before the first unlock.

**The overlay does not work on the lock screen.** A regular third-party app cannot force an overlay above a secure keyguard or privileged system surfaces. Android can also hide normal overlays in permission screens, protected/sensitive apps, and other system-controlled windows. No setting in this fork bypasses those protections.

The app does not guarantee operation in every fullscreen app or orientation. The optional fullscreen setting is only a best-effort attempt for ordinary apps; landscape remains disabled by design because the overlay geometry is not calibrated for every device's camera position. The overlay does not move application content below a camera cutout.

This app uses public Android overlay and boot-receiver permissions. It does not require Root or ADB. Results vary by Android version and device manufacturer, including Samsung One UI.
