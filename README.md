# Darts - 501 Scorer

This application was born out of frustration with traditional darts calculators that require manual addition and multiplication. 
I developed a solution that automates the scoring process through a visual interface. 
By simply tapping the screen where the three darts landed, the app parses the input and does all the math automatically.

## Features
- **Score Tracking**: Easily track scores for multiple players.
- **Dynamic Calculation**: Real-time score updates and round totals.
- **Undo Functionality**: Mistakes happen! Undo individual throws or entire rounds.
- **Leg Support**: Track who won each leg and set the winning condition.
- **Comfortable UI**: The sectors of the table are big enough for a regular sized finger, but you can zoom in too, if you need to be more precise.
- **Checkout Hints**: Provides real-time checkout recommendations based on the remaining score.

## Screenshots
<p align="center">
  <img src="settings.png" width="30%" alt="Setup Screen" />
  <img src="game.png" width="30%" alt="Game Screen" />
</p>

## Getting Started
1. **Clone the repo**:
   ```bash
   git clone https://github.com/somavik/Darts.git
   ```
2. **Open in Android Studio**:
   Import the project and wait for Gradle sync to complete.
3. **(Optional) Connect to the player profile server**:
   Add the server address to `local.properties` in the project root:
   ```properties
   darts.apiBaseUrl=https://your-worker.workers.dev
   ```
   For a local server started with `npx wrangler dev`, use `http://10.0.2.2:8787` on the emulator.
   Without this setting, players can still be added by name.
4. **Run the app**:
   Deploy to an emulator or a physical Android device.

## Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Theme**: Material Design 3
- **State Management**: StateFlow & CollectAsState

## Author
**somavik**
