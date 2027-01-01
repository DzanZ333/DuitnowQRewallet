<div align="center">

<br />

# DuitNow QR Wallet

<p>Modern offline-first Android app for organizing and paying with multiple Malaysian DuitNow QR codes.</p>

</div>

## Features

- Dark-mode first Material 3 UI with stacked swipeable DuitNow QR card deck
- Profiles / contacts with multiple QR codes per profile
- Synchronized bank chips + two-way selection with the card deck
- Temporary gallery copy + launch Malaysian banking / e-wallet apps
- Offline-first Room database (no cloud upload)
- EMVCo / DuitNow QR TLV parser
- Import via camera (ML Kit) or gallery

## Tech Stack

- Kotlin
- Jetpack Compose + Material 3
- Room Database
- CameraX + ML Kit Barcode Scanning
- ZXing (QR generation)

## Getting Started

1. Clone the repo
2. Open in Android Studio
3. Sync Gradle and run on a device / emulator (API 26+)

## Project Structure

```
app/src/main/java/com/example/duitnowwallet/
├── data/
├── ui/
└── util/
```

See the source under `app/` for the full implementation of the card deck, Room entities, parser, and gallery helper.
