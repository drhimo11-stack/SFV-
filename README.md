# Shield

Shield is a free, open-source Android content blocker that uses an Accessibility Service to inspect visible browser/app text and block configured content without a VPN, DNS filter, or hosts file. It includes regex blocklists and whitelists, a lock timer, device-admin protection, focus mode, social/search blocking, stats, PIN protection, and a foreground keep-alive service.

## Build with GitHub Actions
1. Create a new public GitHub repository named `shield-2`.
2. Upload the contents of this folder to the repository root, or use Git to commit and push them.
3. Push to `main` or `master`; the workflow also runs on pull requests and manual dispatch.
4. Open **Actions** and select **Build Shield 2 APK**. Wait for the job to finish.
5. Open the completed run, scroll to **Artifacts**, and download `shield-2-debug-apk`.

## First-time setup
1. Install the APK and open Shield.
2. Create a 4–8 digit PIN.
3. Enable Shield in Android Accessibility settings.
4. Enable Shield in Device Admin when desired for uninstall protection.
5. Configure blocklist, whitelist, content toggles, lock timer, and focus mode.

## Permissions
| Permission | Purpose |
|---|---|
| Accessibility service | Reads visible UI text and browser URL bars; performs Home actions for blocked screens. |
| Device Admin | Helps prevent uninstall while admin is enabled. |
| Foreground service | Keeps a small protection process alive. |
| Notifications | Shows the persistent protection notification on supported Android versions. |
| Query all packages | Lets Shield recognize the configured browser/app package set. |
| Biometric | Optional fingerprint/biometric settings unlock. |
| Boot completed | Restarts the keep-alive service after reboot when it was active. |
| Internet / network state | Declared for compatibility; Shield does not require a VPN or DNS service. |

## Limitations
- Android and individual apps control what Accessibility exposes; URL bars are not guaranteed to be readable in every browser.
- Incognito/private browsing and custom browser UI can prevent URL extraction.
- A browser not in the built-in package list is only handled when Shield can identify URL-like text and Unsupported Browsers is enabled.
- Rooted or modified devices can bypass Android security controls, and users can disable Accessibility/Admin when Android permits it outside an active lock.
- Accessibility behavior and class names can change between app versions, so social/search rules may need maintenance.

## Local build
The repository targets Kotlin 1.9.24, Compose Compiler 1.5.14, Android Gradle Plugin 8.6.1, Gradle 8.7, and Android API 34. The wrapper JAR is intentionally omitted; GitHub Actions uses the Gradle setup action. A local machine with Gradle 8.7 can run `gradle assembleDebug`.

## Install the APK
On your Android phone, allow **Install unknown apps** for the file manager you use, open the downloaded APK, and confirm installation.

## License
MIT. See `LICENSE`.
