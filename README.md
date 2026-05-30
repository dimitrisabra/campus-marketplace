# Campus Marketplace

![Android](https://img.shields.io/badge/Android-Mobile%20App-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-Application-007396?style=for-the-badge&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-Build%20System-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![APK](https://img.shields.io/badge/APK-Included-1E88E5?style=for-the-badge)

## Overview

Campus Marketplace is an Android application built for students to browse, list, and share campus-related items. The app organizes items into clear marketplace categories and supports adding new listings with images, prices, descriptions, and seller contact information.

The repository includes the Android Studio project, screenshots, and a ready-to-install debug APK for testing.

## Login Credentials

| Email | Password |
| --- | --- |
| `student@aku.edu.lb` | `123` |

## Download APK

The debug APK is included in the repository:

```text
dist/campus-marketplace-debug.apk
```

You can download it from GitHub and install it on an Android device or emulator for testing.

## Features

- Student login screen with credential validation
- Category dashboard for Books, Electronics, Accessories, and Study Tools
- Preloaded marketplace items with images, prices, descriptions, and seller phone numbers
- Category item lists with search support
- Add new item listings with title, category, price, description, contact number, and image
- Pick an image from device storage or take a photo with the camera
- View item details with contact, share, edit, and delete actions
- Share listings through Android's native share menu
- Dial seller phone numbers directly from item details
- Persist listings locally using `SharedPreferences` and JSON

## Screenshots

| Login | Dashboard |
| --- | --- |
| ![Login Screen](docs/screenshots/login.jpg) | ![Dashboard](docs/screenshots/dashboard.jpg) |

| Books Listing | Add Item |
| --- | --- |
| ![Books Listing](docs/screenshots/books.jpg) | ![Add Item](docs/screenshots/add-item.jpg) |

## Tech Stack

- **Language:** Java
- **Platform:** Android
- **Build System:** Gradle Kotlin DSL
- **UI:** Android XML layouts, AppCompat, Material Components, ConstraintLayout, CardView
- **Storage:** SharedPreferences with JSON serialization
- **Package:** `com.example.campusmarketplace`
- **Minimum SDK:** 24
- **Target SDK:** 36

## Run the Project

1. Clone the repository.
2. Open the project in Android Studio.
3. Let Gradle sync the project.
4. Build and run the app on an Android emulator or physical device.
5. Log in using:

```text
Email: student@aku.edu.lb
Password: 123
```

## Build APK

To build a debug APK from the command line:

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

The generated APK is created at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Project Structure

```text
CampusMarketplace/
+-- app/
|   +-- src/main/java/com/example/campusmarketplace/
|   |   +-- LoginActivity.java
|   |   +-- MainActivity.java
|   |   +-- CategoryActivity.java
|   |   +-- AddItemActivity.java
|   |   +-- EditItemActivity.java
|   |   +-- ItemDetailActivity.java
|   |   +-- ItemAdapter.java
|   |   +-- Item.java
|   +-- src/main/res/
+-- dist/
|   +-- campus-marketplace-debug.apk
+-- docs/screenshots/
|   +-- login.jpg
|   +-- dashboard.jpg
|   +-- books.jpg
|   +-- add-item.jpg
+-- gradle/
+-- build.gradle.kts
+-- settings.gradle.kts
+-- README.md
```

## Author

Developed by **Dimitri Sabra**.
