# 📘 QuickRevision

QuickRevision is a lightweight **Android app** built with **Kotlin** and **Jetpack Compose** to help users quickly organize and access study materials, categories, subcategories, and links in one place.

---

## 🚀 Features

* 📂 **Category & Subcategory Management** – Create and manage categories for organizing notes and resources.
* 🔗 **Quick Links** – Save and access important reference links.
* 📝 **Edit Dialogs** – Add or update items with an easy-to-use UI.
* 🎨 **Modern UI** – Built with **Jetpack Compose** and **Material 3** design.
* 🗄 **Local Data Persistence** – Powered by **Room Database** for offline access.
* 🌐 **In-App Browser** – Open saved links directly without leaving the app.
* 🧭 **Navigation Component** – Smooth transitions across different screens.

---

## 🛠 Tech Stack

* **Language:** Kotlin
* **UI:** Jetpack Compose, Material 3
* **Architecture:** MVVM (Model–View–ViewModel)
* **Database:** Room (SQLite)
* **Navigation:** Jetpack Navigation
* **Dependency Injection:** Kapt (for Room)
* **Build System:** Gradle (KTS DSL)

---

## 📂 Project Structure

```
QuickRevision/
│── app/
│   ├── src/main/
│   │   ├── java/com/example/quickrevision/
│   │   │   ├── MainActivity.kt         # Entry point
│   │   │   ├── QuickRevisionApp.kt     # Application class
│   │   │   ├── data/                   # Room entities, DAOs & Repositories
│   │   │   ├── ui/screens/             # Jetpack Compose screens (Category, Links, Subcategory, etc.)
│   │   │   ├── ui/theme/               # Theme & colors
│   │   │   └── util/                   # Browser utilities
│   │   ├── res/                        # Layouts, Drawables, Icons
│   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

---

## ⚙️ Setup & Installation

1. **Clone the repository**

   ```bash
   git clone https://github.com/yourusername/QuickRevision.git
   cd QuickRevision
   ```

2. **Open in Android Studio**

    * Use Android Studio Hedgehog or newer.
    * Ensure **Kotlin 1.9+** and **Compose Compiler Extension 1.5+** are installed.

3. **Build the project**

   ```bash
   ./gradlew build
   ```

4. **Run the app** on an emulator or connected device (Android 7.0+, API 24+).

---

## 🧪 Testing

* **Unit Testing:** JUnit
* **UI Testing:** Espresso, Robolectric

Run tests with:

```bash
./gradlew test
./gradlew connectedAndroidTest
```