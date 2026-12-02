# SauceDemo QA Automation Framework

A UI Test Automation Framework built using **Java, Selenium WebDriver, TestNG, Maven, and Page Object Model (POM)** to automate the SauceDemo e-commerce application.

## Project Overview

This project automates the main user journey of the SauceDemo application, including login, product selection, cart validation, and checkout.

The framework is designed to improve code reusability, maintainability, and test execution reporting.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- IntelliJ IDEA
- Log4j2
- Extent Reports
- Git & GitHub

## Framework Features

- Page Object Model (POM)
- Reusable Wait Utilities
- Positive and Negative Test Scenarios
- Data-Driven Testing
- TestNG Annotations and Groups
- TestNG Listeners
- Log4j2 Logging
- Automatic Screenshot Capture on Test Failure
- Extent HTML Reports
- Screenshot Attachment to Extent Reports
- Maven Build Management

## Test Scenarios

### Positive Testing

- Verify successful login.
- Verify product selection.
- Verify adding products to the cart.
- Verify checkout information.
- Verify payment and shipping details.
- Verify successful order completion.

### Negative Testing

- Verify login with an invalid password.
- Verify login with an empty username.
- Verify login with an empty password.
- Data-driven login testing.

### Product and Checkout Testing

- Verify Products page.
- Select Sauce Labs Backpack.
- Add product to cart.
- Verify shopping cart badge.
- Verify cart details.
- Complete checkout information.
- Verify checkout overview.
- Verify payment information.
- Verify shipping information.
- Verify total amount.
- Complete the order.
- Verify order confirmation message.

## Project Structure

```text
SauceDemo-Automation
│
├── src
│   └── test
│       ├── java
│       │   ├── base
│       │   │   └── BaseTest.java
│       │   ├── listeners
│       │   │   └── TestListener.java
│       │   ├── pages
│       │   │   ├── LoginPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── CartPage.java
│       │   │   └── CheckoutPage.java
│       │   ├── reports
│       │   │   └── ExtentManager.java
│       │   ├── tests
│       │   │   └── LoginTest.java
│       │   └── utils
│       │       └── WaitUtils.java
│       │
│       └── resources
│           ├── config.properties
│           ├── testdata.properties
│           ├── testng.xml
│           └── log4j2.xml
│
├── pom.xml
├── .gitignore
└── README.md
```

## How to Run

### Prerequisites

- Java JDK
- Maven
- IntelliJ IDEA
- Google Chrome

### Clone the Repository

```bash
git clone https://github.com/pathumprasanna/saucedemo-qa-automation.git
```

### Navigate to the Project Directory

```bash
cd saucedemo-qa-automation
```

### Run Tests

```bash
mvn clean test
```

## Test Reports

Extent Reports generates an HTML report containing:

- Test execution results
- Passed tests
- Failed tests
- Skipped tests
- Failure details
- Screenshots of failed tests

Report location:

```text
reports/ExtentReport.html
```

TestNG Surefire reports are also generated under:

```text
target/surefire-reports/
```

## Application Under Test

https://www.saucedemo.com/

## Author

**Pathum Prasanna**

GitHub: https://github.com/pathumprasanna

## Project Status

Completed – Selenium Automation Framework with TestNG, POM, Logging, Screenshot Capture, and Extent Reports.