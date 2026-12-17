# Selenium Cucumber BDD Automation Framework

UI test automation framework for the [SauceDemo](https://www.saucedemo.com/) e-commerce site, built with **Selenium WebDriver, Java, Cucumber BDD and TestNG**, with CI in **Jenkins** and **GitHub Actions**.

## Tech stack

| Area | Tool |
|---|---|
| Language | Java 17 |
| UI automation | Selenium WebDriver 4 (Selenium Manager handles drivers) |
| BDD | Cucumber 7 (Gherkin feature files, step definitions, hooks, tags) |
| Test runner | TestNG (Cucumber-TestNG runner, parallel scenarios) |
| Build | Maven |
| Test data | Scenario Outlines + Excel (Apache POI) + config.properties |
| Reports | Cucumber HTML / JSON reports, screenshots on failure |
| CI/CD | Jenkins (Jenkinsfile), GitHub Actions |

## Project structure

```
src/test/java/com/qa
├── factory/DriverFactory.java      # ThreadLocal WebDriver for Chrome / Firefox / Edge
├── pages/                          # Page Object Model
│   ├── BasePage.java               # common actions with explicit waits
│   ├── LoginPage.java
│   ├── ProductsPage.java
│   ├── CartPage.java
│   └── CheckoutPage.java
├── stepdefinitions/                # Login, Product and Checkout steps
├── hooks/Hooks.java                # open browser before, screenshot + quit after
├── runners/
│   ├── TestRunner.java             # main runner, parallel scenarios
│   └── FailedTestRunner.java       # re-runs failed scenarios
└── utils/
    ├── ConfigReader.java           # config.properties, overridable with -D
    └── ExcelReader.java            # reads Excel test data

src/test/resources
├── features/                       # login, products, checkout feature files
├── config/config.properties
└── testdata/TestData.xlsx
```

## Test coverage

- **Login** – valid login, locked / invalid / empty credentials (Scenario Outline), Excel data-driven login, logout
- **Products** – sort by price and name, add and remove items, cart badge count
- **Checkout** – end-to-end order placement, checkout form validation

## How to run

```bash
# All tests (default: Chrome)
mvn clean test

# Only smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Another browser, headless
mvn clean test -Dbrowser=firefox -Dheadless=true

# Re-run only the scenarios that failed last time
mvn test -DsuiteXmlFile=testng-rerun.xml
```

Parallel thread count is set in `testng.xml` (`data-provider-thread-count`).

## Reports

- Cucumber HTML report: `target/cucumber-reports/cucumber.html`
- Screenshots of failed scenarios: attached in the HTML report and saved in `target/screenshots/`

## CI/CD

- **GitHub Actions** (`.github/workflows/ci.yml`) runs the suite in headless Chrome on every push and pull request to `main`, and can be started by hand with a tag. Reports are uploaded as build artifacts.
- **Jenkins** (`Jenkinsfile`) is a parameterised pipeline (browser, tags, headless) with a nightly trigger, JUnit results, the Cucumber HTML report and archived screenshots. It expects tools named `Maven` and `JDK17` and the HTML Publisher plugin.
