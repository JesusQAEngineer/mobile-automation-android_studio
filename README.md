# 🧪 Swag Labs Mobile Automation Project

## 📝 Overview
This repository contains an automated **End-to-End (E2E)** test suite for the **Swag Labs Mobile Application** (Android). The project focuses on validating the complete purchase funnel, ensuring that users can successfully log in, select products, and complete the checkout process.

---

## 🛠 Tech Stack
* **Language:** ![Kotlin](https://img.shields.io/badge/kotlin-%237F52FF.svg?style=flat&logo=kotlin&logoColor=white) **Kotlin**
* **Framework:** ![Android](https://img.shields.io/badge/Android-3DDC84?style=flat&logo=android&logoColor=white) **UI Automator**
* **Architecture:** **Page Object Model (POM)**
* **Test Runner:** **JUnit 4**

---

## 📂 Project Structure
The project follows the **POM** pattern to ensure maintainability and high readability:

* **`src/androidTest/java/pages/`**: Contains class definitions for each screen (**Login**, **Inventory**, **Cart**, and **Checkout**).
* **`src/androidTest/java/tests/`**: Contains the functional test cases that execute the business logic.
* **`src/androidTest/java/utils/`**: Utility classes for screenshots and reporting.

---

## 🚀 Test Case: Complete Checkout Flow
The main test suite (`CheckoutTest.kt`) performs the following automated steps:

1. **Authentication**: Logs in with standard user credentials.
2. **Product Management**: Selects the first available item and adds it to the cart.
3. **Cart Navigation**: Proceeds from the cart to the Checkout entry screen.
4. **Information Entry**: Inputs shipping details (**First Name**, **Last Name**, **Zip Code**).
5. **Finalization**: Uses a custom scroll mechanism to reach the **"Finish"** button and confirms the order.
6. **Assertion**: Verifies the presence of the **"THANK YOU"** success message.

---

## 💻 How to Run the Tests
1. Connect an Android device or start an emulator (e.g., **Pixel 8, Android 14**).
2. Ensure the **Swag Labs APK** is installed.
3. Open a terminal in the project root directory and run:

```bash
./gradlew connectedDebugAndroidTest
```
---

## 📸 Test Evidences
Note: After execution, screenshots are automatically saved to the device for both success and failure cases.

To extract the reports to your local machine, use the following ADB command:

```bash
adb pull /sdcard/Download/SwagLabsReports/ ./MyTestReport
```

---

### 👤 Author: Jesus Hernandez

---

