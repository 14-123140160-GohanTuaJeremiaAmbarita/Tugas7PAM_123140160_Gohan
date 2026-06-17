# Project Plan

A Notes App Pro with SQLDelight, DataStore, and API sync.

## Project Brief

# Project Brief: tugas7pam (Notes App Pro)

This project is a high-performance "Notes App Pro" designed for efficient personal information management with a vibrant, financial-inspired aesthetic. It implements an offline-first architecture, ensuring data persistence and seamless synchronization with remote services.

## Features
1. **Identity Splash Screen**: A high-impact entry screen displayed for 2 seconds featuring specific developer credentials: 
    * **Nama**: Gohan Tua Jeremia Ambarita
    * **NIM**: 123140160
    * **Mata Kuliah**: Pengembangan Aplikasi Mobile
    * **Tugas**: Praktikum Minggu 7 – Local Data Storage
2. **Integrated Home & Search**: A centralized dashboard featuring a real-time search bar, a categorized list of notes with vibrant visual motifs (e.g., light-green financial theme), and a 'Sync From Server' action.
3. **Note Composer**: A streamlined Add/Edit interface for creating and managing notes with a focus on Material Design 3 ergonomics.
4. **Offline-First Synchronization**: A robust data layer that allows for full offline functionality with manual or automatic syncing to a remote API.
5. **Preference Management**: A dedicated settings module to manage application behavior and user preferences persistently.

## High-Level Tech Stack
- **Language**: Kotlin
- **Concurrency**: Kotlin Coroutines & Flow
- **UI Framework**: Jetpack Compose (Material Design 3) with full Edge-to-Edge support.
- **Navigation**: Jetpack Navigation 3 (state-driven architecture).
- **Adaptive Strategy**: Compose Material Adaptive library for multi-pane and responsive layouts.
- **Architecture**: MVVM + Repository Pattern.
- **Local Persistence**: SQLDelight for type-safe database management and DataStore for user settings.
- **Networking**: Retrofit for synchronization with the JSONPlaceholder API.

## Implementation Steps

### Task_1_Data_Layer: Set up the data persistence layer using Room for local notes, DataStore for user settings, and Retrofit for API synchronization (JSONPlaceholder). Implement the Repository pattern to manage data flow.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Room database and DAO are functional
  - DataStore is configured for preferences
  - Retrofit service is ready for sync
  - Repository integrates local and remote sources
- **StartTime:** 2026-06-17 13:23:20 WIB

### Task_2_UI_Base_Splash: Configure Material 3 theme with a vibrant green financial aesthetic, set up Navigation 3, and implement the Identity Splash screen displaying developer credentials (Nama, NIM, etc.) for 2 seconds.
- **Status:** PENDING
- **Acceptance Criteria:**
  - Material 3 theme with energetic green colors applied
  - Navigation 3 host is set up
  - Splash screen shows correct info for 2 seconds
  - Edge-to-edge display is enabled

### Task_3_Core_Features: Develop the Home screen with real-time search and note list, and the Note Composer for adding and editing notes. Implement MVVM logic and the 'Sync From Server' functionality.
- **Status:** PENDING
- **Acceptance Criteria:**
  - Home screen displays notes and search works
  - Note Composer allows adding/editing notes
  - Sync action successfully fetches and merges data from API
  - App builds and runs without crashes

### Task_4_Final_Polish: Implement adaptive layouts for multi-pane support, create an adaptive app icon, and perform a final verification of the application stability and requirements alignment.
- **Status:** PENDING
- **Acceptance Criteria:**
  - Adaptive layout works on various screen sizes
  - Adaptive app icon is present
  - All existing tests pass and build is successful
  - App is stable and matches project brief requirements

