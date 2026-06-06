# NeuroRush

Train Faster. Think Faster. React Faster.

## Overview
NeuroRush is a premium, offline-first brain-training application utilizing material design glassmorphism aesthetics. It enables users to enhance their cognitive capabilities, particularly reaction time, focus, and decision speed, through an array of gamified exercises. This application uses purely deterministic logic and operates independently of external AI services, providing a completely private, offline, and snappy experience.

## Features
- **Modern UI/UX**: Built entirely in Jetpack Compose, emphasizing a dark glassy theme, smooth animations, and premium typography.
- **Progress Tracking**: Gain XP from training, monitor performance trends, and climb the ranks from "Beginner" to "Neuro Titan" as you log more sessions.
- **Offline First**: All game sessions, logic sprints, and analytics are stored securely on your device using a local Room Database.
- **Multiple Training Modes**: Covering Reflexes, Focus, and Decision making.

## Screenshots

*(Screenshots to be added here)*

## Training Categories

1. **Lightning Reflex** - Tap targets as fast as possible to hone raw physical reaction time.
2. **Color Conflict** - A digital implementation of the classic Stroop Test.
3. **Decision Speed** - Fast decision making under a rapidly decreasing timer.

## Installation

You can build and run this Android project directly using Gradle.
```bash
./gradlew :app:assembleDebug
```
Then install the generated APK on your device or emulator.

## Project Structure
- `com.example.ui.screens`: Contains all Jetpack Compose screens.
- `com.example.ui.components`: Specialized reusable Compose widgets (e.g. `GameCard`).
- `com.example.viewmodel`: MVVM architectural view models regulating game states.
- `com.example.data`: Contains Room Database entities and repositories for offline persistence.

## Roadmap
- Integrate daily missions and achievements.
- Expand focus modules (Pattern Focus).
- Expand memory modules (Memory Matrix, Sequence Memory).

## Contributing
Contributions to expand game modules or refine the UI are welcome. Please open an issue before creating a pull request.

## License
MIT License
