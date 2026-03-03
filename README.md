# Selenium TestNG Automation Framework

A scalable Web Test Automation Framework built using **Selenium WebDriver (Java)**, **TestNG**, and **Maven** following the **Page Object Model (POM)** design pattern.

## Tech Stack
| Tool | Version |
|---|---|
| Java | 11 |
| Selenium WebDriver | 4.18.1 |
| TestNG | 7.9.0 |
| Maven | 3.9.12 |
| WebDriverManager | 5.7.0 |
| Apache POI (Excel) | 5.2.3 |

## Framework Features
- Page Object Model (POM) design pattern
- Data-driven testing using Excel files with Apache POI
- ThreadLocal WebDriver for parallel execution safety
- Config-driven browser and URL via config.properties
- WebDriverManager for automatic ChromeDriver setup
- 13 automated test cases with 100% pass rate

## Project Structure
```
selenium-testng-framework/
+-- pom.xml
+-- src/
¦   +-- main/java/com/framework/
¦   ¦   +-- pages/
¦   ¦   ¦   +-- LoginPage.java
¦   ¦   ¦   +-- ProductsPage.java
¦   ¦   +-- utils/
¦   ¦       +-- DriverFactory.java
¦   ¦       +-- ConfigReader.java
¦   ¦       +-- ExcelReader.java
¦   +-- test/
¦       +-- java/com/tests/
¦       ¦   +-- LoginTest.java
¦       ¦   +-- ProductsTest.java
¦       ¦   +-- DataDrivenLoginTest.java
¦       +-- resources/
¦           +-- config.properties
¦           +-- testng.xml
¦           +-- testdata/LoginData.xlsx
```

## Test Cases
| Test Class | No. of Tests | Description |
|---|---|---|
| LoginTest | 6 | Valid login, invalid credentials, locked user, empty fields |
| ProductsTest | 7 | Page load, add to cart, sorting, logout |
| DataDrivenLoginTest | 6 | Excel data-driven login scenarios |
| **Total** | **13** | **100% pass rate** |

## How to Run

### Prerequisites
- Java 11+
- Maven 3.x
- Chrome browser installed

### Run all tests
```bash
mvn clean test
```

### Run specific test class
```bash
mvn clean test -Dtest=LoginTest
```

### Run specific test method
```bash
mvn clean test -Dtest=LoginTest#testValidLogin
```

## Test Results
- Tests run: 13
- Failures: 0
- Errors: 0
- Pass Rate: 100%

## Author
Ramya — QA Automation Engineer
