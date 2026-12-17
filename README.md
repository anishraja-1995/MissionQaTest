# MissionQA – UI & API Automation Framework

## 1. Project Overview

MissionQA is an automation testing framework developed using Java, Selenium WebDriver, RestAssured, Cucumber BDD, and TestNG.

The framework is designed to automate both Web UI and REST API test scenarios using a reusable, maintainable, and scalable architecture.

The framework follows industry-standard automation practices, including Page Object Model, reusable utilities, centralized configuration, and BDD-based test execution.

## 2. Project Objectives

- Automate end-to-end web application test scenarios.
- Automate REST API operations and validate API responses.
- Implement reusable methods for UI and API automation.
- Support data-driven testing using Cucumber DataTables and Scenario Outlines.
- Generate execution reports in HTML and JSON formats.
- Maintain a modular framework architecture.
- Support easy execution and maintenance of test scenarios.

## 3. Technologies & Tools

| Technology | Version / Details |
|---|---|
| Programming Language | Java 8 |
| Automation Tool | Selenium WebDriver 4.55.0 |
| API Automation | RestAssured 5.5.0|
| BDD Framework | Cucumber 7.20.1 |
| Test Runner | TestNG 7.10.2 |
| Build Tool | Maven |
| Reporting | Cucumber HTML & JSON Reports |
| Version Control | Git & GitHub |


### Main Components

- **Pages:** Contains Page Object classes and web element locators.
- **Tasks:** Contains reusable UI and API business operations.
- **StepDefinition:** Contains Cucumber step implementations.
- **Features:** Contains BDD feature files written in Gherkin.
- **Utilities:** Contains reusable methods for browser management, waits, specifications, JSON handling, and common operations.
- **JsonToPojo:** Contains POJO classes for request and response serialization/deserialization.
- **Runner:** Controls Cucumber test execution and reporting.

### Design Patterns Implemented

#### 1. Page Object Model (POM)
- Separates web locators and page actions from test logic.
- Improves maintainability and reusability.
- Each application page has its own Page Object class.

#### 2. Singleton Pattern
- Used for centralized WebDriver management.
- Helps maintain a single browser driver instance during a test execution lifecycle.

#### 3. Builder Pattern
- Used through RestAssured RequestSpecBuilder and ResponseSpecBuilder.
- Helps create reusable API request and response specifications.

#### 4. Utility / Helper Pattern
- Common operations are maintained in reusable utility classes.
- Reduces duplicate code across test scenarios.

## 5. UI Automation

UI automation is implemented using Selenium WebDriver and Cucumber.

Key capabilities:
- Browser initialization and configuration.
- Chrome browser execution in maximized and Incognito mode.
- Page Object Model implementation.
- Reusable explicit wait methods.
- Element identification and interaction.
- Login and application navigation.
- Add-to-cart functionality.
- Cucumber DataTable-based test data handling.
- Screenshot capture and validation.

**Sample Application:** https://www.saucedemo.com/

**Sample API:** https://reqres.in/


### Import the Project
1. Open Eclipse or IntelliJ IDEA.
2. Import the project as an existing Maven project.
3. Allow Maven to download all dependencies.
4. Verify the JDK configuration.
5. Update the project if necessary.

## 6. How to Execute the Tests

### Execute Using Maven

Open the terminal in the project root directory and execute:

```bash
mvn clean test -DTest=RunnerTest
```

### Execute Using IDE

1. Navigate to `RunnerTest.java`.
2. Right-click the runner class.
3. Select Run

## 7. Test Execution Reports

Cucumber reporting is configured through the RunnerTest class.

The expected report directory is:

```text
target/
   cucumber-reports/
       cucumber.html
       cucumber.json
       rerun.txt
```

### HTML Report

Location:

```text
target/cucumber-reports/cucumber.html
```

Open the HTML file in any browser to view:
- Total scenarios executed.
- Passed scenarios.
- Failed scenarios.
- Skipped scenarios.
- Step-level execution results.
- Failure details and error messages.

### JSON Report

Location:

```text
target/cucumber-reports/cucumber.json
```

Contains structured execution results that can be used for further reporting and integrations.

### Rerun Report

Location:

```text
target/cucumber-reports/rerun.txt
```

Contains the failed scenario locations when the rerun plugin is configured.

**Note:** The report paths above must match the plugin paths configured in RunnerTest.java. Reports are generated only after successful runner execution.


 