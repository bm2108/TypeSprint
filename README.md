# TypeSprint

TypeSprint is a mobile typing practice app built with Jetpack Compose that helps users improve their typing speed and accuracy through timed tests and real-time feedback. The app focuses on simplicity, responsiveness, and meaningful performance tracking, making it easy to practice consistently and monitor progress over time.

## Features

- **Timed Typing Tests**  
  Start typing sessions with a selected duration and receive detailed results at the end.

- **Real-Time Feedback**  
  As you type, each character is compared against the target text and highlighted to show correct and incorrect input instantly.

- **Accuracy & WPM Calculation**  
  The app tracks mistakes and calculates accuracy and words per minute in real time.

- **Difficulty Levels**  
  Choose between Easy, Medium, and Hard texts, varying in complexity and length.

- **Practice Mode**  
  Practice freely without affecting your saved performance statistics.

- **Progress Tracking**  
  All non-practice runs are stored locally and used to calculate averages and trends.

- **Results History & Chart Visualization**  
  View past runs and track improvement over time with a WPM chart.

- **Language Support (EN / HR)**  
  The app supports both English and Croatian for UI and typing content.

## Tech Stack

- **Kotlin**
- **Jetpack Compose** (UI)
- **Navigation Compose**
- **DataStore** (local persistence)
- **Vico** (chart visualization)

## Architecture

The app follows a clean and simple structure:

- **UI Layer** → Compose screens (`Dashboard`, `PrepareTest`, `StartTest`, `Progress`)
- **Data Layer** → Local storage using DataStore
- **Logic Layer** → Typing calculations, text generation, and state handling

The design emphasizes separation of concerns, reusable components, and clear state management.

## Goal

The goal of TypeSprint is to provide a focused typing experience that prioritizes:
- Immediate feedback
- Measurable improvement
- Simple, distraction-free interaction

## Screens

- Dashboard (main menu)
- Prepare Test (settings)
- Typing Screen (live test)
- Progress Screen (stats + chart)
