# Catalist

A native Android app for browsing cat breeds, built with Kotlin and Jetpack Compose on top of [TheCatAPI](https://thecatapi.com/).

<p align="center">
  <img src="docs/screenshots/breed-list.png" width="240" alt="Breed list" />
  <img src="docs/screenshots/breed-details.png" width="240" alt="Breed details" />
  <img src="docs/screenshots/search.png" width="240" alt="Search" />
</p>

## Features

- **Breed catalog**: scrollable list of all breeds with a photo, short description and temperament chips
- **Breed details**: full description, origin, life span, weight and behavioral-trait bars
- **Search**: filter breeds by name as you type
- Material Design 3 UI with loading and error states

## Architecture

The app follows **MVI** (Model–View–Intent): each screen has a `Contract` (UI state, events and side effects), a `ViewModel` that reduces events into a new state, and a stateless Compose `Screen`.

```
app/src/main/java/com/example/catalist/
├── api/          # Retrofit service + DTOs for TheCatAPI
├── repository/   # CatRepository interface + implementation
├── di/           # Hilt modules (network, repository)
├── navigation/   # Compose Navigation graph and routes
├── screens/
│   ├── breedlist/      # Contract, ViewModel, Screen, list item
│   ├── breeddetails/   # Contract, ViewModel, Screen
│   └── search/         # Contract, ViewModel, Screen
└── ui/theme/     # Material 3 theme
```

## Tech stack

Kotlin · Jetpack Compose · Material 3 · Hilt · Retrofit + OkHttp · kotlinx.serialization · Coroutines/Flow · Navigation Compose · Coil

## Running locally

1. Get a free API key at [thecatapi.com](https://thecatapi.com/).
2. Add it to `local.properties` in the project root (this file is git-ignored):
   ```properties
   CAT_API_KEY=your-api-key
   ```
3. Open the project in Android Studio and run the `app` configuration (min SDK 25, target SDK 35).

---

Built as a project for the *Mobile Application Development* course at the School of Computing (RAF), Belgrade.
