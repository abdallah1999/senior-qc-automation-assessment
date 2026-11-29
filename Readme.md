# GUI Automation Framework

## 1. Project Overview

This project is a GUI Automation Testing Framework developed as part of the Senior Software QC Automation Assessment.

The framework automates two scenarios on [The Internet](https://the-internet.herokuapp.com/) website:

1. **File Upload:** Navigate to the File Upload page, upload an image, submit the file, and verify that the upload is successful.
2. **Dynamic Loading:** Navigate to Dynamic Loading – Example 2, click the Start button, wait for the loading process to finish, and verify that the expected text is displayed.

The framework is designed with maintainability, reusability, readability, and scalability in mind.

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and test management |
| Maven | Dependency and build management |
| Page Object Model (POM) | Test automation design pattern |
| IntelliJ IDEA | Development environment |
| Git | Version control |

## 3. Project Structure

The project follows a layered structure to separate test logic, page interactions, browser management, and configuration.

```text
Assignment/
│
├── pom.xml
├── testng.xml
├── README.md
│
└── src/
    ├── main/
    │   └── java/
    │       ├── config/
    │       │   └── ConfigReader.java
    │       │
    │       ├── driver/
    │       │   └── DriverFactory.java
    │       │
    │       ├── pages/
    │       │   ├── BasePage.java
    │       │   ├── HomePage.java
    │       │   ├── UploadfilePage.java
    │       │   └── DynamicLoadPage.java
    │       │
    │       └── utilities/
    │           └── ScreenShotUtils.java
    │
    └── test/
        ├── java/
        │   ├── base/
        │   │   └── BaseTest.java
        │   │
        │   └── tests/
        │       ├── UploadfileTest.java
        │       └── DynamicLoadTest.java
        │
        └── resources/
            ├── config.properties
            │
            └── testdata/
                └── Simpleimage.jpeg
```

## 4. Framework Design

### Page Object Model (POM)

The framework implements the Page Object Model design pattern.

Each web page has a dedicated page class containing its locators and related actions. This separates page interactions from test logic and makes the framework easier to maintain.

### BasePage

`BasePage` provides reusable Selenium methods that can be shared across page classes, including:

- Clicking elements.
- Entering text.
- Retrieving element text.
- Checking element visibility.
- Waiting for elements to become visible or clickable.
- Uploading files.
- Waiting for elements to disappear.

### DriverFactory

`DriverFactory` is responsible for WebDriver initialization and management.

It uses `ThreadLocal<WebDriver>` to maintain a separate WebDriver instance for each execution thread, supporting future parallel test execution.

### BaseTest

`BaseTest` manages the test execution lifecycle:

- Initializes the WebDriver before each test.
- Navigates to the configured base URL.
- Closes the browser after each test.

### ConfigReader

`ConfigReader` reads framework configuration from the external `config.properties` file, avoiding unnecessary hardcoding of configuration values.

## 5. Configuration

The framework configuration is stored in:

`src/test/resources/config.properties`

Example:

```properties
base.url=https://the-internet.herokuapp.com/
browser=chrome
explicit.wait=15
```

| Property | Description |
|---|---|
| `base.url` | Application base URL |
| `browser` | Browser used for execution |
| `explicit.wait` | Explicit wait timeout in seconds |

Configuration values can be updated without modifying the test classes.

## 6. Test Scenarios

### Test Case 1: File Upload

**Test Class:** `UploadfileTest`

**Test Steps:**

1. Navigate to The Internet website.
2. Open the File Upload page.
3. Select the test image from the test data directory.
4. Click the Upload button.
5. Verify that the success message is displayed.
6. Verify that the uploaded file name matches the expected file name.

**Expected Result:**

- The file should be uploaded successfully.
- The success message should display `File Uploaded!`.
- The uploaded file name should match `Simpleimage.jpeg`.

### Test Case 2: Dynamic Loading

**Test Class:** `DynamicLoadTest`

**Test Steps:**

1. Navigate to The Internet website.
2. Open the Dynamic Loading section.
3. Select Example 2.
4. Click the Start button.
5. Wait until the loading indicator disappears.
6. Verify that the expected text is displayed.

**Expected Result:**

The displayed text should be:

`Hello World!`

## 7. Prerequisites

Before running the project, ensure that the following are installed:

- Java JDK 17 or higher.
- IntelliJ IDEA or another Java IDE.
- Google Chrome browser.
- Maven.
- Git (optional, for version control).

**Note:** The project uses Maven for dependency management. Selenium Manager handles the required browser driver management automatically.

## 8. How to Run the Tests

### Option 1: Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Allow Maven to load and resolve the project dependencies.
3. Open the Maven tool window.
4. Navigate to:

   `Lifecycle → clean`

5. Execute `clean`.
6. Navigate to:

   `Lifecycle → test`

7. Execute `test`.

Alternatively, execute the Maven goal:

```bash
mvn clean test
```

### Option 2: Using the TestNG Suite

The project includes `testng.xml` in the root directory.

The suite contains both GUI test classes:

- `tests.UploadfileTest`
- `tests.DynamicLoadTest`

You can execute the suite directly from IntelliJ IDEA by opening `testng.xml` and running it.

## 9. Test Results

After execution, Maven Surefire generates test execution reports under:

```text
target/surefire-reports/
```

These reports contain test execution results, including passed, failed, and skipped tests.

## 10. Design Considerations

The framework follows these principles:

- **Reusability:** Common browser interactions are implemented in `BasePage`.
- **Maintainability:** Page locators and actions are maintained separately from test classes.
- **Separation of Concerns:** Driver management, configuration, page interactions, and test execution are separated into dedicated components.
- **Externalized Configuration:** Application URL, browser, and wait timeout are maintained outside the test classes.
- **Explicit Waits:** Explicit waits are used to handle dynamic elements and reduce synchronization issues.
- **Clean Code:** Meaningful class and method names are used to improve readability.

## 11. Future Enhancements

Potential improvements to extend the framework include:

- TestNG listeners for centralized test execution reporting.
- Automatic screenshot capture when a test fails.
- Data-driven testing using TestNG DataProviders.
- HTML test reports.
- Parallel execution.
- CI/CD pipeline integration.

---

**Project:** Senior Software QC Automation Assessment  
**Automation Scope:** GUI Automation  
**Framework:** Java + Selenium WebDriver + TestNG + Maven