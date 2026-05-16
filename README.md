# 🤖 FormBot Automation

![Java](https://img.shields.io/badge/Java-1.8-orange?style=for-the-badge&logo=java)
![Selenium](https://img.shields.io/badge/Selenium-4.x-green?style=for-the-badge&logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.x-red?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-3.x-blue?style=for-the-badge&logo=apachemaven)
![CI](https://img.shields.io/badge/CI-GitHub_Actions-black?style=for-the-badge&logo=githubactions)

> Selenium automation framework for testing complex web form interactions — alerts, file uploads, radio buttons, and text boxes — built with Page Object Model and TestNG.

---

## 📌 Project Structure

```
formbot-automation/
├── src/
│   ├── main/java/
│   │   └── pages/
│   │       ├── AlertsPage.java         ← Alert handling locators & actions
│   │       ├── FileUploadPage.java     ← File upload locators & actions
│   │       ├── RadioButtonPage.java    ← Radio button locators & actions
│   │       └── TextBoxPage.java        ← Text box locators & actions
│   └── test/java/
│       ├── tests/
│       │   ├── AlertsTest.java         ← Alert test scenarios
│       │   ├── FileUploadTest.java     ← File upload test scenarios
│       │   ├── RadioButtonTest.java    ← Radio button test scenarios
│       │   └── TextBoxTest.java        ← Text box test scenarios
│       └── utils/
│           └── basetest.java           ← WebDriver setup & teardown
├── src/test/resources/
│   └── testng.xml                      ← Test suite runner config
├── .github/workflows/
│   └── ci.yml                          ← GitHub Actions CI pipeline
└── pom.xml                             ← Maven dependencies
```

---

## ⚙️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 1.8 | Core programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test framework & annotations |
| Maven | Build tool & dependency management |
| Page Object Model | Clean, maintainable design pattern |
| GitHub Actions | CI/CD pipeline automation |

---

## 🧪 Test Scenarios

### Alerts Tests (`AlertsTest.java`)
| Test Case | Type |
|---|---|
| Accept simple alert | ✅ Positive |
| Dismiss confirm alert | ✅ Positive |
| Get alert message text | ✅ Positive |
| Handle prompt alert with input | ✅ Positive |

### File Upload Tests (`FileUploadTest.java`)
| Test Case | Type |
|---|---|
| Upload valid file successfully | ✅ Positive |
| Verify uploaded file name displayed | ✅ Positive |
| Upload unsupported file type | ❌ Negative |

### Radio Button Tests (`RadioButtonTest.java`)
| Test Case | Type |
|---|---|
| Select radio button and verify | ✅ Positive |
| Verify only one radio selected at a time | ✅ Positive |
| Verify disabled radio button not clickable | ❌ Negative |

### Text Box Tests (`TextBoxTest.java`)
| Test Case | Type |
|---|---|
| Enter valid data in all fields | ✅ Positive |
| Submit form and verify output | ✅ Positive |
| Enter special characters | ✅ Positive |
| Submit empty form | ❌ Negative |

---

## 🎨 Design Pattern — Page Object Model

Each UI component/page has a dedicated Java class. Tests stay clean — no locators, just method calls.

```java
// Clean test code — no locators, just actions
AlertsPage alertsPage = new AlertsPage(driver);
alertsPage.clickAlertButton();
alertsPage.acceptAlert();
```

---

## 🚀 How to Run

### Prerequisites
- Java 1.8+
- Maven 3.x
- Google Chrome (latest)

### Run All Tests
```bash
git clone https://github.com/SathvikSolomonS/formbot-automation.git
cd formbot-automation
mvn clean test
```

### Run Specific Test
```bash
mvn test -Dtest=AlertsTest
mvn test -Dtest=FileUploadTest
mvn test -Dtest=RadioButtonTest
mvn test -Dtest=TextBoxTest
```

### Run via TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

---

## 🔄 CI/CD Pipeline

GitHub Actions automatically runs all tests on every push to `main`.

```
Push code → GitHub Actions triggers → Maven builds → TestNG runs all tests → Results shown
```

✅ Zero manual intervention needed
✅ Test results visible in GitHub Actions tab

---

## 🔑 Key Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Page Object Model | `pages/` — one class per UI component |
| Base Test Class | `basetest.java` — WebDriver lifecycle |
| Alert Handling | `driver.switchTo().alert()` |
| File Upload | `sendKeys()` on file input element |
| Radio Button Selection | `findElement()` + `click()` with verification |
| TestNG Annotations | `@Test`, `@BeforeMethod`, `@AfterMethod` |
| CI/CD Pipeline | GitHub Actions on every push |

---

## 👤 Author

**Sathvik Solomon S**
- GitHub: [@SathvikSolomonS](https://github.com/SathvikSolomonS)

