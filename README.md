# seed-automation-test

Automation test project for Bibit QA Engineer Technical Test.
Covers API, Web, and Android automation using Java, Cucumber, JUnit 4, RestAssured, Selenium, and Appium.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Test Framework | Cucumber 7 + JUnit 4 |
| API Automation | RestAssured 5.4.0 |
| Web Automation | Selenium 4.x |
| Android Automation | Appium 3.x + UIAutomator2 |
| Build Tool | Maven 3.8+ |
| Reporting | Cucumber HTML |

---

## Test Coverage

| Platform | Scenario |
|---|---|
| API | Create a new post |
| API | Retrieve all posts |
| API | Delete a post |
| API | Update a post |
| Web | Search Product Investasi in Explore |
| Android | Login success |
| Android | Buy Sauce Lab Back Pack (Blue, qty 2) |
| Android | Sort products by Name Descending |
| Android | Sort products by Price Ascending |

---

## Prerequisites

### 1. Java 17

**Mac:**
```bash
brew install openjdk@17

# add to ~/.zshrc
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH

# reload and verify
source ~/.zshrc
java -version
```

**Windows:**

Download from:
```
https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
```

Set environment variables:
```
JAVA_HOME = C:\Program Files\Java\jdk-17
PATH += %JAVA_HOME%\bin
```

---

### 2. Maven 3.8+

**Mac:**
```bash
brew install maven
mvn -version
```

**Windows:**

Download from `https://maven.apache.org/download.cgi` and set:
```
MAVEN_HOME = C:\apache-maven-3.x.x
PATH += %MAVEN_HOME%\bin
```

---

### 3. Google Chrome

Download latest from `https://www.google.com/chrome/`

Selenium 4 manages ChromeDriver automatically — no manual download needed.

---

### 4. Node.js 16+ (Android only)

**Mac:**
```bash
brew install node
node --version
npm --version
```

**Windows:**

Download from `https://nodejs.org`

---

### 5. Appium Server 3.x (Android only)

```bash
npm install -g appium
appium --version
```

Install UIAutomator2 driver:
```bash
appium driver install uiautomator2
appium driver list  # verify installed
```

Run health check:
```bash
appium driver doctor uiautomator2
```

---

### 6. Android Studio + SDK (Android only)

Download from `https://developer.android.com/studio`

After installation, set environment variables:

**Mac — add to `~/.zshrc`:**
```bash
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/emulator
export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/tools/bin

# reload
source ~/.zshrc
```

**Windows:**
```
ANDROID_HOME = C:\Users\<yourname>\AppData\Local\Android\Sdk
PATH += %ANDROID_HOME%\emulator
PATH += %ANDROID_HOME%\platform-tools
PATH += %ANDROID_HOME%\tools
```

Install required SDK tools via Android Studio:
1. Open Android Studio → `Settings` → `Languages & Frameworks` → `Android SDK`
2. Under `SDK Tools` tab, check:
   - Android SDK Command-line Tools (latest)
   - Android SDK Platform-Tools
   - Android Emulator
3. Click `Apply`

---

### 7. Appium Inspector (Android only)

Download from `https://github.com/appium/appium-inspector/releases`

If Mac blocks the app:
```bash
xattr -cr /Applications/Appium\ Inspector.app
```

---

## Project Setup

### 1. Clone the repository

```bash
git clone https://github.com/gafilianog/seed-automation-test.git
cd 
```

### 2. Configure environment

```bash
cp src/test/resources/config-dev.properties.example src/test/resources/config-dev.properties
```

Edit `config-dev.properties`:
```properties
# API
api.base.url=https://jsonplaceholder.typicode.com

# Web
web.base.url=https://app.bibit.id
web.timeout=10
browser=chrome

# Android
appium.server.url=http://127.0.0.1:4723
android.device.name=emulator-5554
android.app.path=src/test/resources/apk/mda-2.2.0-25.apk
android.app.package=com.saucelabs.mydemoapp.android
android.app.activity=com.saucelabs.mydemoapp.android.view.activities.SplashActivity
android.timeout=30
android.username=bob@example.com
android.password=10203040
```

### 3. Download APK (Android only)

Download the APK and place it at `src/test/resources/apk/`:
```bash
curl -L -o src/test/resources/apk/mda-2.2.0-25.apk \
  https://github.com/saucelabs/my-demo-app-android/releases/download/2.2.0/mda-2.2.0-25.apk
```

### 4. Install dependencies

```bash
mvn clean install -DskipTests
```

---

## Running Tests

### API tests only
```bash
mvn test -Dtest=ApiTestRunner
```

### Web tests only

> ⚠️ Complete Web Preconditions below before running

```bash
mvn test -Dtest=WebTestRunner
```

### Android tests only

> ⚠️ Complete Android Preconditions below before running

```bash
mvn test -Dtest=AndroidTestRunner
```

### All platforms (Regression)

> ⚠️ Complete ALL preconditions below before running

```bash
mvn test -Dtest=RegressionRunner
```

### Run specific platform within regression
```bash
mvn test -Dtest=RegressionRunner -Dcucumber.filter.tags="@regression and @api"
mvn test -Dtest=RegressionRunner -Dcucumber.filter.tags="@regression and @web"
mvn test -Dtest=RegressionRunner -Dcucumber.filter.tags="@regression and @android"
```

### Run against different environments
```bash
mvn test -Dtest=ApiTestRunner -Denv=staging
mvn test -Dtest=ApiTestRunner -Denv=prod
```

---

## Preconditions

### Web Preconditions

The Bibit web application uses OTP-based login which **cannot be automated**. A manually authenticated Chrome session is required before running web tests.

**Step 1 — Create dedicated Chrome test profile (first time only)**

Mac:
```bash
mkdir -p ~/chrome-test-profile
```

Windows:
```bash
mkdir C:\chrome-test-profile
```

**Step 2 — Kill any existing Chrome processes**

Mac:
```bash
pkill -a -i "Google Chrome"
```

Windows:
```bash
taskkill /F /IM chrome.exe
```

**Step 3 — Launch Chrome with remote debugging**

Mac:
```bash
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome \
  --remote-debugging-port=9222 \
  --user-data-dir="$HOME/chrome-test-profile"
```

Windows:
```bash
"C:\Program Files\Google\Chrome\Application\chrome.exe" ^
  --remote-debugging-port=9222 ^
  --user-data-dir="C:\chrome-test-profile"
```

**Step 4 — Verify Chrome is listening**

Open Firefox or Edge and visit:
```
http://localhost:9222/json
```

You should see a JSON response confirming Chrome is ready.

**Step 5 — Log in to Bibit (first time only)**

1. Navigate to `https://app.bibit.id` in the remote debugging Chrome window
2. Log in with your credentials and complete OTP verification
3. Session is saved to `chrome-test-profile` and persists for future runs

> Session only needs to be re-established when it expires naturally.

---

### Android Preconditions

**Step 1 — Start Appium server**

Open a dedicated terminal tab and run:
```bash
appium
```

Keep this terminal open — Appium server must stay running during tests.

Expected output:
```
[Appium] Welcome to Appium v3.x.x
[Appium] Appium REST http interface listener started on 0.0.0.0:4723
```

**Step 2 — Start emulator**

Open another terminal tab and run:
```bash
# list available emulators
emulator -list-avds

# launch your emulator
emulator -avd <avd-name> -no-snapshot-load
```

Wait for the emulator to fully boot to the home screen.

**Step 3 — Verify ADB sees the emulator**

```bash
adb devices
```

Expected output:
```
List of devices attached
emulator-5554   device
```

If ADB daemon is not running:
```bash
adb start-server
```

**Step 4 — Install APK on emulator (first time only)**

```bash
adb install src/test/resources/apk/mda-2.2.0-25.apk

# reinstall if already installed
adb install -r src/test/resources/apk/mda-2.2.0-25.apk
```

---

### Regression Preconditions

All of the above must be completed before running the full regression suite:

```
✅ Chrome remote debugging session open  (port 9222)
✅ Bibit web session active              (logged in via OTP)
✅ Appium server running                 (port 4723)
✅ Emulator running and visible in ADB
✅ APK installed on emulator
```

**Quick start script for Mac:**

```bash
# terminal 1 — start appium
appium

# terminal 2 — start emulator
emulator -avd <avd-name> -no-snapshot-load

# terminal 3 — start chrome debug session
pkill -a -i "Google Chrome"
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome \
  --remote-debugging-port=9222 \
  --user-data-dir="$HOME/chrome-test-profile"

# terminal 4 — run regression after all above are ready
mvn test -Dtest=RegressionRunner
```

---

## Test Reports

Reports are generated automatically after each run:

```
target/reports/api-report.html         ← API test report
target/reports/web-report.html         ← Web test report
target/reports/android-report.html     ← Android test report
target/reports/regression-report.html  ← Full regression report
```

Open any report in a browser to view results.

---

## Project Structure

```
seed-automation-test/
├── pom.xml
├── README.md
└── src/
    └── test/
        ├── java/
        │   ├── api/
        │   │   ├── ApiRunner.java
        │   │   ├── steps/          # PostsSteps.java
        │   │   ├── clients/        # PostsApiClient.java
        │   │   ├── models/         # Post.java
        │   │   └── utils/          # SchemaValidator.java, PostContext.java
        │   ├── web/
        │   │   ├── WebRunner.java
        │   │   ├── locators/       # ExploreLocator.java, etc
        │   │   ├── steps/          # ExploreSteps.java
        │   │   ├── pages/          # BasePage, LoginPage, ExplorePage
        │   │   └── utils/          # DriverManager.java
        │   ├── android/
        │   │   ├── AndroidRunner.java
        │   │   ├── steps/          # LoginSteps, CartSteps, SortSteps
        │   │   ├── pages/          # BasePage, LoginPage, ProductListPage, etc.
        │   │   ├── locators/       # LoginLocator, ProductListLocator, etc.
        │   │   └── utils/          # AndroidDriverManager.java
        │   ├── RegressionRunner.java
        │   │── hooks/              # Hooks.java
        │   └── utils/              # ConfigReader.java
        └── resources/
            ├── features/
            │   ├── api/            # posts_crud.feature
            │   ├── web/            # search_product_investasi.feature
            │   └── android/        # login.feature, checkout.feature, sort.feature
            ├── schemas/            # JSON schema files for API validation
            ├── apk/                # mda-2.2.0-25.apk
            └── config-TEST.properties
```

---

## Known Limitations

- **Web OTP Login** — Bibit uses OTP authentication requiring manual login before running web tests. See Web Preconditions above.
- **Web Session Expiry** — Re-login via OTP required when Bibit session expires naturally.
- **Android Emulator** — First boot may take 2-5 minutes.
- **CDP Version Warning** — A warning about CDP version mismatch between Chrome and Selenium may appear but does not affect test execution.

---

## Contact

For questions regarding this submission please refer to the email sent alongside the repository link.
