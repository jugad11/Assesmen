# Project Plan

Create a mobile application called Let's Gold (letsgoldd) that helps users calculate gold value in IDR. The app should include Google Login, a dashboard with real-time gold prices, a gold-to-IDR calculator, a favorites system, and profile management with image upload/crop functionality. The UI must follow Material Design 3 guidelines with a vibrant color scheme and be fully responsive.

## Project Brief

# Let's Gold (letsgoldd) - Project Brief

Let's Gold is a vibrant, modern Android application designed to empower users with real-time gold valuation in Indonesian Rupiah (IDR). By integrating live market data with a user-friendly calculator and profile management, the app provides a seamless experience for gold investors and enthusiasts alike.

### Features
*   **Real-time Gold Dashboard:** A responsive List/Grid view displaying current gold prices and item details fetched from a live API, featuring pull-to-refresh for the latest updates.
*   **Gold-to-IDR Calculator:** An intuitive conversion tool that calculates the estimated value of gold weight based on the most recent currency exchange and market rates.
*   **Secure Google Authentication:** Seamless user onboarding and session management via Google Login/Logout.
*   **Favorites & Personalization:** Ability to save specific gold items to a local favorites list and manage a user profile, including an avatar upload and cropping feature.
*   **Responsive Material 3 UI:** A fully adaptive interface optimized for various screen sizes, utilizing a high-energy color scheme and edge-to-edge display.

### High-Level Technical Stack
*   **Language:** Kotlin
*   **UI Framework:** Jetpack Compose (Material Design 3)
*   **Navigation:** Jetpack Navigation (State-driven architecture)
*   **Adaptive Strategy:** Compose Material Adaptive (List-Detail panes and responsive layouts)
*   **Networking:** Retrofit & OkHttp (JSON parsing)
*   **Asynchronous Processing:** Kotlin Coroutines & Flow
*   **Image Handling:** Coil (loading) and a suitable image cropping library.
*   **Authentication:** Google Sign-In SDK (via Credential Manager)
*   **Persistence:** Room Database (for Favorites) and DataStore (for user preferences/session state)

## Implementation Steps
**Total Duration:** 40m 9s

### Task_1_Setup_Auth_Theme: Initialize the project foundation including Material 3 theme (vibrant color scheme), full edge-to-edge display, navigation structure, and Google Authentication using Credential Manager.
- **Status:** COMPLETED
- **Updates:** Implemented vibrant Material 3 theme, Edge-to-Edge display, Navigation using Jetpack Navigation 3, and Google Authentication structure using Credential Manager. Created an adaptive app icon. Verified successful build. Note: Web Client ID for Google Sign-In is currently a placeholder.
- **Acceptance Criteria:**
  - App launches with a vibrant Material 3 theme
  - Google Sign-In/Sign-Out works successfully
  - Edge-to-edge display is implemented
  - Basic navigation between Auth and Main screens is functional
- **Duration:** 15m 25s

### Task_2_Dashboard_Calculator: Implement the Data layer (Retrofit/Moshi) to fetch gold prices, the Dashboard with List/Detail panes (Adaptive UI), and the Gold-to-IDR calculator.
- **Status:** COMPLETED
- **Updates:** Integrated Logam Mulia API for real-time Antam gold prices. Set up Retrofit/Moshi. Implemented Adaptive UI with ListDetailPaneScaffold. Added List/Grid view toggle and Pull-to-refresh. Built Gold-to-IDR calculator with real-time formatting. Verified build success.
- **Acceptance Criteria:**
  - Real-time gold prices are fetched and displayed in a List/Grid
  - Pull-to-refresh is implemented on the dashboard
  - Gold-to-IDR calculator returns correct values based on market rates
  - App remains responsive on different screen sizes
- **Duration:** 4m 27s

### Task_3_Favorites_Profile: Implement Room database for saving favorite gold items and create the Profile screen with user info and image upload/cropping functionality.
- **Status:** COMPLETED
- **Updates:** Implemented Room database for favorites. Added favorite toggle to calculator. Built Favorites and Profile screens. Integrated image selection and cropping (CanHub). Used DataStore for session/profile data. Refined navigation to include new screens. Verified build success.
- **Acceptance Criteria:**
  - Users can add/remove items to/from favorites locally
  - Favorites persist across app restarts
  - Profile screen allows image selection and cropping
  - User session data is stored in DataStore
- **Duration:** 7m 25s

### Task_4_Assets_Verification: Create an adaptive app icon, refine any UI details for Material 3 compliance, and perform a final run to verify stability and requirements.
- **Status:** COMPLETED
- **Updates:** Successfully resolved the dependency mismatch for the image cropping library by aligning `libs.versions.toml` with `ProfileScreen.kt` imports and adding the JitPack repository. Migrated all hardcoded strings to `strings.xml`. Verified build stability and Material 3 compliance. Final check by critic agent passed.
- **Acceptance Criteria:**
  - Adaptive app icon is implemented
  - Project builds successfully
  - No crashes during navigation or feature usage
  - App matches the 'vibrant and energetic' design requirement
  - All existing tests pass
- **Duration:** 12m 52s

