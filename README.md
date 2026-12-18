# 📚 Bookshelf

**Bookshelf** is a native Android application designed to help users manage their personal book collections with ease. Built with Java and SQLite, the app offers full CRUD (Create, Read, Update, Delete) capabilities, real-time search filtering, input validation, and offline data persistence.

---

## ✨ Features

- ➕ **Add New Books**: Save title, author, publication year, and availability status.
- ✏️ **Update Book Details**: Select any existing book from the list to modify its details.
- 🗑️ **Delete Books**: Remove books from the collection with confirmation dialog protection.
- 🔍 **Real-Time Search**: Filter books dynamically by title as you type.
- 📊 **Book Count Tracker**: Displays the total count of stored books in real time.
- ✅ **Input Validation**: Ensures valid titles, authors, and realistic publication years (1000 – current year).
- 💾 **Offline Storage**: Persistent SQLite database storing book records locally.
- 📦 **Pre-populated Sample Data**: Seeds initial sample books upon first install for quick testing.

---

## 🛠️ Tech Stack & Architecture

- **Language**: Java 11
- **Platform**: Android SDK (Min SDK: `24`, Target SDK: `37`)
- **UI Framework**: Android XML Views, `AppCompatActivity`, Material Components
- **Database**: Native SQLite via `SQLiteOpenHelper`
- **Build System**: Gradle with Kotlin DSL (`build.gradle.kts`) & Version Catalog (`libs.versions.toml`)

---

## 📂 Project Structure

```
Bookshelf/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/bookshelf/
│   │   │   │   ├── MainActivity.java     # Main UI controller & user interaction logic
│   │   │   │   └── DatabaseHelper.java   # SQLite database operations & Book data model
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml # Primary layout file
│   │   │   │   └── values/               # Colors, strings, and theme definitions
│   │   │   └── AndroidManifest.xml
│   │   └── test/                         # Unit & Instrumentation tests
│   └── build.gradle.kts
├── gradle/
│   └── libs.versions.toml                # Dependency management catalog
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 🚀 Getting Started

### Prerequisites

- [Android Studio](https://developer.android.com/studio) (Ladybug or newer recommended)
- Android SDK 37 (or configured SDK matching project setup)
- Java Development Kit (JDK) 11 or higher

### Installation & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Mumo-09/Bookshelf.git
   cd Bookshelf
   ```

2. **Open in Android Studio:**
   - Launch Android Studio.
   - Select **Open** and choose the `Bookshelf` folder.

3. **Sync & Build:**
   - Allow Gradle to sync dependencies automatically.
   - Run the app on an Android Emulator or physical device (`Shift + F10` or click **Run** ▶️).

---

## 📖 Usage Guide

1. **Adding a Book**: Fill in Title, Author, Year Published, toggle the Availability checkbox, and click **Add Book**.
2. **Selecting a Book**: Tap any book in the list to populate the form fields.
3. **Updating a Book**: Edit the populated form fields and tap **Update Selected Book**.
4. **Deleting a Book**: Select a book and tap **Delete Selected Book**, then confirm deletion in the popup dialog.
5. **Searching**: Type a query into the **Search by book title** field to filter books live.
6. **Clearing the Form**: Tap **Clear Form** to reset selection and input fields.

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
