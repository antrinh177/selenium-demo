# Selenium Java TestNG Automation Framework

A modular, data-driven test automation framework built with Selenium WebDriver, Java, TestNG and Maven, following the Page Object Model (POM) design pattern.
The framework automates login scenarios on [SauceDemo](https://www.saucedemo.com/).

## Features

- Page Object Model (POM) with reusable page objects and common browser actions
- Data-driven testing using Apache POI, Excel and TestNG DataProvider
- Centralized browser configuration and element locators
- Group-based execution (ex: TestNG smoke and regression groups)
- Execution logging using Log4j2 and SLF4J
- Event-driven reporting using TestNG listeners and ExtentReports

## Project Structure

```text
Selenium/
├── src/test/java/
│   ├── base/
│   │   └── BaseTest.java
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   └── ProductsPage.java
│   ├── listeners/
│   │   └── TestListener.java
│   ├── testcase/
│   │   └── LoginTest.java
│   └── utilities/
│       ├── ReadExcelData.java
│       └── ExtentReportManager.java
├── src/test/resources/
│   ├── configfiles/
│   │   ├── config.properties
│   │   └── locators.properties
│   ├── logs/
│   │   └── automation.log
│   ├── reports/
│   │   └── report.html
│   ├── testdata/
│   │   └── testdata.xlsx
│   └── log4j2.xml
├── testrunner/
│   └── testng.xml
├── test-output/
├── target/
├── pom.xml
└── README.md
```

## Framework Components

1. pom.xml: Manages project dependencies and build configuration.
2. testng.xml: Defines test suites, test classes, execution groups and registered listeners.
3. BaseTest.java: Loads configuration and manages browser setup and teardown using TestNG lifecycle annotations.
4. BasePage.java: Provides reusable Selenium actions and explicit waits.
5. LoginPage.java / ProductsPage.java: Encapsulates Login/Products page locators and actions.
6. LoginTest.java: Defines login test scenarios and assertions using page objects.
7. config.properties: Stores browser selection and application URL.
8. locators.properties: Stores centralized XPath locators used by page objects.
9. testdata.xlsx: Stores external test data in method-specific worksheets.
10. ReadExcelData.java: Reads Excel data using Apache POI and supplies test parameters through DataProvider.
11. log4j2.xml: Defines logging levels, formats and output destinations.
12. TestListener.java: Monitors test execution events and updates reporting.
13. ExtentReportManager.java: Initializes and configures the ExtentReports HTML reporter.


## Running Tests

1. Open `testrunner/testng.xml`.
2. Configure the required test groups and browser in the appropriate configuration files.
3. Right-click the file and select **Run As → TestNG Suite**.
4. Monitor execution in the Console.
5. Refresh the project to view generated files.


## Author

An Trinh
