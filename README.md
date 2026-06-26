# Selenium WebDriver Automation Framework
### Java | POM Page Factory | TestNG | ExtentReports | Maven

A production-ready test automation framework built for the **SauceDemo** web application demonstrating industry best practices.

---

## Tech Stack

| Tool | Purpose |
|---|---|
| Java 11 | Programming Language |
| Selenium WebDriver 4.x | Browser Automation |
| Page Object Model (Page Factory) | Design Pattern |
| TestNG | Test Runner & Assertions |
| ExtentReports 5 | HTML Test Reporting |
| WebDriverManager | Auto Browser Driver Management |
| Maven | Build & Dependency Management |
| Log4j2 | Logging |
| Apache POI | Excel Data-Driven (ready to extend) |

---

## Project Structure

```
selenium-pom-framework/
├── src/
│   ├── main/java/com/automation/
│   │   ├── config/
│   │   │   └── ConfigReader.java        # Reads config.properties (Singleton)
│   │   ├── pages/
│   │   │   ├── BasePage.java            # Parent Page with common actions
│   │   │   ├── LoginPage.java           # Login Page Object
│   │   │   ├── ProductsPage.java        # Products/Inventory Page Object
│   │   │   ├── CartPage.java            # Shopping Cart Page Object
│   │   │   └── CheckoutPage.java        # Checkout Page Object
│   │   └── utils/
│   │       ├── DriverManager.java       # ThreadLocal WebDriver management
│   │       ├── WaitUtil.java            # Explicit Wait helpers
│   │       ├── ScreenshotUtil.java      # Screenshot capture utility
│   │       └── ExtentReportManager.java # Extent Reports setup
│   └── test/
│       ├── java/com/automation/
│       │   ├── tests/
│       │   │   ├── BaseTest.java        # TestNG @Before/@After setup
│       │   │   ├── LoginTest.java       # Login test cases
│       │   │   ├── ProductsTest.java    # Products page test cases
│       │   │   └── CheckoutTest.java    # End-to-end checkout tests
│       │   └── listeners/
│       │       └── TestListener.java    # ITestListener for reports & screenshots
│       └── resources/
│           ├── config.properties        # All configurable parameters
│           ├── testng.xml               # TestNG suite definition
│           └── log4j2.xml              # Logging configuration
└── pom.xml                             # Maven dependencies
```

---

## Test Coverage

### Login Tests (5 cases)
- Valid login with correct credentials
- Invalid login with wrong credentials
- Login with empty username
- Login with empty password
- Logout functionality

### Products Tests (6 cases)
- Products page title verification
- Product count validation
- Add single product to cart (badge check)
- Add multiple products to cart
- Product sorting (Price low to high)
- Navigate to cart from products page

### Checkout Tests (4 cases)
- Complete end-to-end checkout flow
- Checkout validation - empty first name
- Checkout validation - empty postal code
- Remove item from cart before checkout

---

## How to Run

### Prerequisites
- Java 11+
- Maven 3.6+
- Chrome / Firefox / Edge browser

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=LoginTest
```

### Run with Different Browser
```bash
mvn clean test -Dbrowser=firefox
```

### Run in Headless Mode
Edit `config.properties` → set `headless=true`

---

## Reports

After execution, HTML report is generated at:
```
test-output/ExtentReport.html
```
Open in any browser to view detailed results with screenshots.

---

## Key Design Patterns Used

- **Page Object Model (POM)** with `PageFactory.initElements()` for clean element management
- **ThreadLocal WebDriver** for parallel test execution support
- **Singleton ConfigReader** for centralized configuration
- **ITestListener** for automatic screenshot capture on failure
- **Base classes** (BasePage, BaseTest) to eliminate code duplication

---

## Application Under Test

**SauceDemo** — https://www.saucedemo.com  
A publicly available demo e-commerce site designed for automation practice.

Test Credentials used:
- Username: `standard_user`
- Password: `secret_sauce`
