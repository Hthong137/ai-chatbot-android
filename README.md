# AI Chatbot Android

Simple public demo repository based on a Kotlin + Compose Android app structure.

It includes:

- Kotlin + Compose setup
- MVVM clean architecture skeleton
- `data`, `domain`, `presentation`, `app` packages
- Gradle configuration and `AndroidManifest.xml`

It does not include:

- business logic
- private source code
- API keys
- backend details

## Screenshot

![Demo screenshot](docs/demo-screenshot.svg)

## Architecture

- `app/host`: entry activity
- `domain`: models, repository contracts, use cases
- `data`: placeholder repository implementation
- `presentation`: navigation, theme, screen, view model
