# DrumBeats

**Find. Book. Celebrate.**

DrumBeats is intended to become a global entertainment booking marketplace connecting customers with performers and other entertainment providers.

## Android starter

This repository is being prepared for a native Android app. The first build packages the current DrumBeats preview inside a simple Android WebView app. It is a starting point for testing the interface on an Android phone—not a finished marketplace.

## Current limitations

- Performer listings in the preview are sample content.
- Sign-in, accounts, real performer video uploads, bookings, messaging, payments, and the AI assistant are not connected to production services yet.
- User actions in the preview may be local/demo-only.
- A real launch requires secure backend services, data storage, moderation, and payment integration.

## Build an APK

The GitHub Actions workflow in `.github/workflows/android.yml` builds a debug APK when code is pushed to the `main` branch. Open the repository's **Actions** tab, select the latest successful **Build DrumBeats Android APK** run, and download the `DrumBeats-debug-apk` artifact.

The workflow uses GitHub-hosted build minutes and Android/Gradle dependencies. Free usage is subject to GitHub's current limits and policies; this does not guarantee that all future hosting, video, database, payment, or publishing costs will be zero.

## Branding

The app uses a dark interface with muted gold accents, matching the DrumBeats design direction.
