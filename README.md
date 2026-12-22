# Steam AI Blocker — Android prototype 0.1

Experimental Android accessibility-based blocker.

- Watches visible accessibility text in the official Steam Android app.
- Detects Steam's AI Generated Content Disclosure heading.
- Covers the matching screen with a black blocking overlay.
- Processes text locally; no Internet permission or data collection.

Limitations: this is an early prototype, not yet verified on a physical device. It only detects text exposed through Android's accessibility tree and blocks the whole screen, not individual game tiles. Store listing tiles may not contain the disclosure itself.

## Build
A GitHub Actions workflow builds a debug APK automatically when code is pushed. Download the APK from the workflow's Artifacts section, install it, open Steam AI Blocker, and enable its Accessibility service.

The service reads visible accessibility text and adds a blocking overlay. It does not click, type, or control Steam.

## Build fix
The accessibility service description is stored in an Android string resource and referenced from the service XML configuration.
