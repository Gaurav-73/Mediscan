# MediScan

An Android app built with Java and Firebase that tracks medicines across the supply chain using QR codes. It supports **Company**, **Distributor**, **Dealer**, and **User** roles, plus an offline symptom checker.

---

## Technology Stack

| Layer | Technology |
| --- | --- |
| **Language** | Java 11 |
| **Build System** | Gradle `8.13` (Kotlin DSL), AGP `8.13.2`, JDK `21` |
| **Android SDK** | `minSdk 28`, `targetSdk 35`, `compileSdk 35` |
| **UI** | AndroidX AppCompat `1.7.0`, Material `1.12.0`, Activity `1.10.1`, ConstraintLayout `2.2.1` |
| **Backend** | Firebase BoM `33.12.0` (`firebase-auth`, `firebase-firestore`, `firebase-analytics`, `firebase-messaging`) |
| **QR Codes** | ZXing Android Embedded `4.3.0`, ZXing Core `3.5.0` |
| **Vision / Camera** | ML Kit Barcode Scanning `17.2.0`, CameraX `1.4.0` |
| **Dialogs** | SweetAlert `1.6.2` |

---

## Installation & Setup

1. **Clone or open the repository**
   ```bash
   git clone <repository-url>
   cd MediScan
   ```
2. **Android SDK (`local.properties`)**
   Ensure `local.properties` in the project root points to your Android SDK (Android Studio creates this automatically):
   ```properties
   sdk.dir=C\:\\Users\\<user>\\AppData\\Local\\Android\\Sdk
   ```
3. **Firebase Config (`app/google-services.json`)**
   The project includes `app/google-services.json`. To use your own Firebase project:
   - Create a project in the [Firebase Console](https://console.firebase.google.com/) and register package `com.example.mediscan`.
   - Download `google-services.json` into `app/google-services.json`.
   - Enable **Email/Password** in Firebase Authentication and create a **Cloud Firestore** database.
4. **Sync Gradle**
   In Android Studio, verify **Gradle JDK** is **JDK 21** (**File → Settings → Build, Execution, Deployment → Build Tools → Gradle**) and click **Sync Project with Gradle Files**.

---

## How to Run

### Android Studio (Recommended)
1. Open the `MediScan` root folder in Android Studio.
2. Start an emulator (**Tools → Device Manager**, API 28+) or connect a physical Android phone with USB debugging enabled.
3. Select the **`app`** configuration and your device, then click **Run (▶)** (`Shift + F10`).

### Command Line (Gradle + ADB)
```powershell
# Build debug APK
.\gradlew.bat assembleDebug

# Install & launch on a connected device/emulator
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r app\build\outputs\apk\debug\app-debug.apk
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -n com.example.mediscan/.MainActivity
```

---

## Usage

- **Company (`Company_Login`):** Sign in with `Admin` / `Admin@123`. Add medicines (generates a QR code in format `<name> | <manufacturer> | <expiryDate>` and saves PNG to `Downloads/FakeMedicine/`), scan to mark `Companyscan = "True"`, view/delete inventory, and create Distributor/Dealer accounts via **Add Vendor**.
- **Distributor / Dealer:** Sign in with Firebase Auth (created by Company). Scan QR codes to mark `Distributorscan` / `Dealerscan` as `"True"`, view all or **Expired** medicines, and tap/long-press to return or delete items.
- **User:** Register or sign in with Firebase Auth. Use **Scan** for read-only authenticity verification, or **Symptom Checker** to view offline medicine suggestions for 10 common symptoms.

> **Note:** Company login uses hardcoded demo credentials (`Admin` / `Admin@123`). Replace with Firebase Auth before production use.
