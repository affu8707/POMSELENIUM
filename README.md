# POMSELENIUM

A Page Object Model (POM) automation framework written in Java with Selenium WebDriver to test the Rahul Shetty Academy Client e-commerce application (`https://rahulshettyacademy.com/client/`).

## Tech Stack
- **Language:** Java 17
- **Browser Automation:** Selenium WebDriver (4.38.0)
- **Test Framework:** TestNG (7.10.2)
- **Build Tool:** Maven
- **Data Parsing:** Jackson Databind (2.20.1) for JSON data-driven testing
- **Reporting:** ExtentReports (5.1.2) via TestNG Listeners

## Key Framework Features
- **Page Object Model (POM):** Decouples UI interactions and locators (in `pageObjects` package) from test assertions (in `tests` package).
- **Reusable Base Test Class:** `BaseTest` handles WebDriver initialization, properties loading, screenshots capture, and browser teardown.
- **Data-Driven Testing:** Utilizes TestNG `@DataProvider` to feed test methods with inputs parsed from `PurchaseOrder.json` using Jackson Databind.
- **Reporting & Listeners:** Custom TestNG listeners (`Listeners.java`) capture screenshots on test failure and log detailed test statuses directly into ExtentReports.

## Folder Structure
```text
src/
├── main/java/afnanacademy/
│   ├── pageObjects/          # Page classes with locators and actions (POM)
│   ├── AbstractComponents/   # Reusable Selenium utilities (waits, navigations)
│   └── resources/            # Config properties and Extent report setup
└── test/java/afnanacademy/
    ├── tests/                # Test classes containing assertions
    ├── TestComponents/       # Test setup (BaseTest, Listeners)
    └── data/                 # JSON test data and data parsing utilities
TestSuites/                   # TestNG XML suites (Purchase, Error Validation)
```

## Running the Tests
To execute the suite using Maven:
```bash
# Run all tests in the default suite (configured in pom.xml / testng.xml)
mvn clean test

# Run a specific suite from the TestSuites directory
mvn test -DsuiteXmlFile=TestSuites/Purchase.xml
```

## Test Case Count
- **Test Methods:** 4 `@Test` methods:
  - `submitOrder` (Runs **2 times** using credentials defined in `PurchaseOrder.json`)
  - `orderHistoryTest`
  - `LoginValidations`
  - `productErrorValidation`
- **Total Executions:** 5 test runs.

## Framework Limitations
- **Headless Mode:** Browser runs in headed mode by default (needs Chrome installed locally).
- **Scope:** Primarily covers login error validations, product searching, cart validation, and end-to-end checkout. Admin portal features and live payment gateways are out of scope.
