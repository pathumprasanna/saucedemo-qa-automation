# SauceDemo QA Automation Framework

A UI Test Automation Framework built using **Java, Selenium WebDriver, TestNG, Maven, and Page Object Model (POM)** to automate the SauceDemo e-commerce application.

## Project Overview

This project automates the main user journey of the SauceDemo application, including login, product selection, cart validation, and checkout.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Git & GitHub
- IntelliJ IDEA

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
│       │   └── tests
│       │       └── LoginTest.java
│       │
│       └── resources
│           ├── config.properties
│           └── testng.xml
│
├── .gitignore
└── pom.xml
```

## Framework Features

- Page Object Model (POM)
- Reusable page classes and methods
- Positive and Negative test scenarios
- TestNG DataProvider
- External test configuration using properties
- TestNG Groups
- TestNG Listeners
- Maven build management
- Surefire test reports

## How to Run

1. Clone the repository.
2. Open the project using IntelliJ IDEA.
3. Ensure Java and Maven are configured.
4. Install the Maven dependencies.
5. Run the TestNG test suite using `testng.xml` or execute:

```bash
mvn clean test
```

## Test Reports

Test execution reports are generated in:

```text
target/surefire-reports/
```

## Application Under Test

https://www.saucedemo.com/

## Author

Pathum Prasanna

GitHub: https://github.com/pathumprasanna
