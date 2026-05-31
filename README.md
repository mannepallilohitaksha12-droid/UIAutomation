# Playwright BDD Cucumber Automation Framework

A comprehensive test automation framework for the SauceDemo website built with **Playwright**, **Cucumber BDD**, **POM (Page Object Model)**, and **Maven**.

## Project Structure

```
PlaywrightDemo/
├── src/
│   ├── test/
│   │   ├── java/
│   │   │   ├── pageObjects/          # Page Object Model classes
│   │   │   │   ├── BasePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── InventoryPage.java
│   │   │   │   ├── CartPage.java
│   │   │   │   └── CheckoutPage.java
│   │   │   ├── stepDefinitions/      # Cucumber step definitions
│   │   │   │   ├── Hooks.java
│   │   │   │   ├── LoginSteps.java
│   │   │   │   └── ShoppingSteps.java
│   │   │   ├── runners/              # Test runners
│   │   │   │   ├── TestRunner.java
│   │   │   │   ├── LoginTestRunner.java
│   │   │   │   └── ShoppingTestRunner.java
│   │   │   └── utils/                # Utility classes
│   │   │       ├── BrowserFactory.java
│   │   │       └── ScenarioContext.java
│   │   └── resources/
│   │       └── features/             # Cucumber feature files
│   │           ├── login.feature
│   │           └── shopping.feature
│   └── main/
│       └── resources/
├── pom.xml                           # Maven configuration
├── README.md                         # This file
└── target/                          # Generated reports and builds
```

## Technologies Used

- **Playwright** - Modern web automation library
- **Cucumber** - BDD framework for writing tests in Gherkin language
- **JUnit** - Unit testing framework
- **Maven** - Build and dependency management tool
- **Java 11** - Programming language
- **PicoContainer** - Dependency injection for Cucumber

## Prerequisites

- Java 11 or higher
- Maven 3.8.0 or higher
- Git (optional)

## Installation & Setup

### 1. Clone or Download the Project
```bash
cd PlaywrightDemo
```

### 2. Install Maven Dependencies
```bash
mvn clean install
```

This command will:
- Download all required dependencies
- Install Playwright browsers automatically
- Compile the Java code
- Build the project

### 3. Verify Installation
```bash
mvn --version
java -version
```

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Suite

#### Basic Tests
```bash
# Run all basic tests (Login + Shopping)
mvn clean test -Dtest=TestRunner

# Run only Login Tests
mvn clean test -Dtest=LoginTestRunner

# Run only Shopping Tests
mvn clean test -Dtest=ShoppingTestRunner
```

#### Data-Driven Tests (Multiple data inputs)
```bash
# Test same scenario with multiple datasets (3+ users, products, checkouts)
mvn clean test -Dtest=DataDrivenTestRunner
```

#### Negative Tests (Error handling & security)
```bash
# Test invalid inputs, SQL injection, XSS, unauthorized access
mvn clean test -Dtest=NegativeTestRunner
```

#### End-to-End Tests (Complete workflows)
```bash
# Test full user journeys from login to purchase confirmation
mvn clean test -Dtest=E2ETestRunner
```

#### Integration Tests (Component interaction)
```bash
# Test interactions between login, cart, inventory, and checkout
mvn clean test -Dtest=IntegrationTestRunner
```

### Run Multiple Test Suites
```bash
# Run Data-Driven and Negative tests
mvn clean test -Dtest=DataDrivenTestRunner,NegativeTestRunner

# Run E2E and Integration tests
mvn clean test -Dtest=E2ETestRunner,IntegrationTestRunner

# Run all advanced tests
mvn clean test -Dtest=DataDrivenTestRunner,NegativeTestRunner,E2ETestRunner,IntegrationTestRunner
```

### Run Specific Feature File
```bash
# Run specific feature from TestRunner
mvn clean test -Dtest=TestRunner -Dcucumber.options="src/test/resources/features/login.feature"

# Run data-driven features
mvn clean test -Dtest=DataDrivenTestRunner -Dcucumber.options="src/test/resources/features/datadriven/user-validation.feature"

# Run negative tests features
mvn clean test -Dtest=NegativeTestRunner -Dcucumber.options="src/test/resources/features/negative/negative-tests.feature"

# Run E2E features
mvn clean test -Dtest=E2ETestRunner -Dcucumber.options="src/test/resources/features/e2e/e2e-tests.feature"

# Run integration features
mvn clean test -Dtest=IntegrationTestRunner -Dcucumber.options="src/test/resources/features/integration/integration-tests.feature"
```

### Run Tests with Tags
```bash
# Run specific tagged scenarios
mvn clean test -Dtest=TestRunner -Dcucumber.options="--tags @login"

# Run with multiple tags
mvn clean test -Dtest=TestRunner -Dcucumber.options="--tags @login or @shopping"

# Run excluding certain tags
mvn clean test -Dtest=TestRunner -Dcucumber.options="--tags 'not @skip'"
```

### Dry Run Mode (Validate syntax only)
```bash
# Check feature file syntax without executing
mvn clean test -Dtest=TestRunner -Dcucumber.options="--dry-run"
```

### Run with Custom Options
```bash
# Verbose output
mvn clean test -e -X

# Skip tests during build
mvn clean install -DskipTests

# Run with specific number of threads
mvn test -DthreadCount=4

# Run without recompiling
mvn test -npu
```

## Available Test Scenarios

### Basic Tests

#### Login Tests (`login.feature`)
1. ✅ Successful login with valid credentials
2. ✅ Login with invalid username
3. ✅ Login with invalid password
4. ✅ Login with locked out user

#### Shopping Tests (`shopping.feature`)
1. ✅ View products on inventory page
2. ✅ Add single product to cart
3. ✅ Add multiple products to cart
4. ✅ Remove product from cart
5. ✅ Complete purchase with checkout
6. ✅ Sort products by name
7. ✅ Filter products by price

### Data-Driven Tests (`datadriven/user-validation.feature`) - 12+ Scenarios
Tests the same scenario with multiple data inputs:
- ✅ Login with multiple valid users (3 users with different profiles)
- ✅ Checkout with various customer data (3 different profiles)
- ✅ Product price validation (6 products)
- ✅ Cart total calculations (3 product combinations)

**Run Command:**
```bash
mvn clean test -Dtest=DataDrivenTestRunner
```

### Negative Tests (`negative/negative-tests.feature`) - 10+ Scenarios
Tests error handling, security, and boundary conditions:
- ✅ Invalid login credentials (6 variations)
- ✅ SQL Injection attempts (4 payloads)
- ✅ XSS attack validation (4 payloads)
- ✅ Invalid checkout data (5 scenarios)
- ✅ Unauthorized access attempts
- ✅ Session timeout handling
- ✅ Boundary value testing (255+ characters)

**Run Command:**
```bash
mvn clean test -Dtest=NegativeTestRunner
```

### End-to-End Tests (`e2e/e2e-tests.feature`) - 7+ Scenarios
Complete user workflows from login to purchase confirmation:
- ✅ Single product purchase flow
- ✅ Multiple products purchase
- ✅ Add/remove/re-add product workflow
- ✅ Product sorting and filtering
- ✅ Continue shopping workflow
- ✅ Full customer journey with browsing
- ✅ Order confirmation validation

**Run Command:**
```bash
mvn clean test -Dtest=E2ETestRunner
```

### Integration Tests (`integration/integration-tests.feature`) - 10+ Scenarios
Component interaction and data flow validation:
- ✅ Login → Cart → Checkout integration
- ✅ Authentication and authorization flow
- ✅ Inventory and cart synchronization
- ✅ Product data consistency across pages
- ✅ Multiple user session isolation
- ✅ Data persistence across navigation
- ✅ Error handling and recovery
- ✅ Product availability verification
- ✅ Form validation integration

**Run Command:**
```bash
mvn clean test -Dtest=IntegrationTestRunner
```

### Test Summary
| Test Type | Count | Focus | Command |
|-----------|-------|-------|---------|
| Basic | 11 | Core functionality | `mvn clean test -Dtest=TestRunner` |
| Data-Driven | 12+ | Multiple inputs | `mvn clean test -Dtest=DataDrivenTestRunner` |
| Negative | 10+ | Error & security | `mvn clean test -Dtest=NegativeTestRunner` |
| E2E | 7+ | Complete workflows | `mvn clean test -Dtest=E2ETestRunner` |
| Integration | 10+ | Component interaction | `mvn clean test -Dtest=IntegrationTestRunner` |
| **TOTAL** | **50+** | **Comprehensive** | `mvn clean test` |

## Test Data

### Valid Credentials
- **Username:** `standard_user`
- **Password:** `secret_sauce`

### Other Test Users
- **Locked Out User:** `locked_out_user` (locked out from using the website)
- **Problem User:** `problem_user` (causes some UI issues)
- **Performance Glitch User:** `performance_glitch_user` (slow loading)

## Project Features

### Page Object Model (POM)
Each page is represented as a class with:
- Locators defined as private static final Strings
- Methods for interactions (click, type, verify)
- Encapsulation of page-specific logic

### BDD with Cucumber
- Feature files written in Gherkin language
- Step definitions in Java
- Natural language test scenarios
- Background setups for common conditions

### Dependency Injection
- PicoContainer for dependency injection
- ScenarioContext to share data between step definitions
- Clean separation of concerns

### Hooks
- `@Before` hook for setup before each scenario
- `@After` hook for cleanup after each scenario
- Browser initialization and closure

### Browser Factory
- Centralized browser management
- Single instance pattern
- Support for headless/headed mode

## Report Generation

Reports are automatically generated in:
```
target/
├── cucumber-reports/                    # HTML reports
│   ├── index.html                       # Master report (all tests)
│   ├── login-report.html                # Login tests report
│   ├── shopping-report.html             # Shopping tests report
│   ├── data-driven-report.html          # Data-driven tests report
│   ├── negative-tests-report.html       # Negative tests report
│   ├── e2e-tests-report.html           # E2E tests report
│   └── integration-tests-report.html    # Integration tests report
└── cucumber-json/                       # JSON reports for CI/CD
    ├── cucumber.json                    # Main JSON report
    ├── login.json
    ├── shopping.json
    ├── data-driven.json
    ├── negative-tests.json
    ├── e2e-tests.json
    ├── integration-tests.json
    └── cucumber.xml                     # JUnit format
```

### View HTML Reports
After running tests, open the HTML reports:

```bash
# Open master report (all test results)
target/cucumber-reports/index.html

# Open specific test suite reports
target/cucumber-reports/data-driven-report.html
target/cucumber-reports/negative-tests-report.html
target/cucumber-reports/e2e-tests-report.html
target/cucumber-reports/integration-tests-report.html
```

### Report Contents
Each report includes:
- Scenario-by-scenario execution details
- Step-by-step breakdown
- Pass/fail statistics
- Execution time per step
- Error messages and stack traces
- Feature coverage summary

## Configuration

### Change Browser Mode
Edit `BrowserFactory.java`:
```java
browser = playwright.chromium().launch(
    new Browser.LaunchOptions().setHeadless(true)  // Set to false for headed mode
);
```

### Change Viewport Size
Edit `BrowserFactory.java`:
```java
page.setViewportSize(1280, 720);  // Change dimensions as needed
```

### Change Website URL
Edit `LoginPage.java`:
```java
navigateTo("https://www.saucedemo.com/");
```

## Troubleshooting

### Issue: "Playwright browsers not installed"
**Solution:**
```bash
mvn clean install -U
```

### Issue: "Port already in use"
**Solution:** Close other instances or change the port configuration.

### Issue: Tests timeout
**Solution:** Increase timeout in page methods:
```java
page.waitForSelector(selector, new Page.WaitForSelectorOptions().setTimeout(10000));
```

### Issue: Element not found
**Solution:** Ensure selectors are correct by inspecting the website with browser DevTools.

## Best Practices

1. **Locators:** Use `data-test` attributes when available
2. **Waits:** Use explicit waits instead of hard sleeps
3. **POM:** Keep page objects focused on a single page
4. **Steps:** Write steps that are reusable and maintainable
5. **Names:** Use clear, descriptive names for steps and methods
6. **Assertions:** Use meaningful assertion messages

## Maven Commands Reference

### Build Commands
```bash
# Clean and build entire project
mvn clean install

# Build without running tests
mvn clean install -DskipTests

# Package the project
mvn clean package

# Deploy to repository
mvn clean deploy
```

### Test Execution Commands
```bash
# Run all tests
mvn clean test

# Run all tests with verbose output
mvn clean test -e -X

# Run specific test runner
mvn clean test -Dtest=DataDrivenTestRunner

# Run multiple test runners
mvn clean test -Dtest=DataDrivenTestRunner,NegativeTestRunner,E2ETestRunner,IntegrationTestRunner

# Run specific feature file
mvn test -Dtest=TestRunner -Dcucumber.options="src/test/resources/features/login.feature"

# Run with specific tags
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @login"

# Dry run (validate syntax only)
mvn test -Dtest=TestRunner -Dcucumber.options="--dry-run"

# Run with custom thread count
mvn test -DthreadCount=4

# Run without recompiling
mvn test -npu
```

### Dependency Commands
```bash
# View dependency tree
mvn dependency:tree

# Check for dependency updates
mvn versions:display-dependency-updates

# Update all dependencies to latest minor version
mvn versions:update-properties

# Download all dependencies
mvn dependency:resolve
```

### Validation Commands
```bash
# Validate Maven project structure
mvn validate

# Check code quality
mvn clean verify

# Run all lifecycle phases up to verify
mvn verify

# Compile the project
mvn compile
```

### Reporting Commands
```bash
# Generate reports
mvn site

# Generate test report
mvn surefire-report:report

# Generate Cucumber reports
mvn verify
```

### Clean Commands
```bash
# Clean build directory
mvn clean

# Clean and remove all generated files
mvn clean -X

# Clean specific directory
mvn clean -DskipTests
```

## CI/CD Integration

For Jenkins, GitHub Actions, or other CI tools, use:
```bash
mvn clean test -DskipITs
```

The JSON and XML reports in `target/cucumber-json/` can be parsed for CI/CD reporting.

## Contributing

To add new test cases:
1. Create a new scenario in the `.feature` file
2. Implement corresponding step definitions
3. Update page objects if new pages are needed
4. Run tests locally before committing

## Support & Documentation

- [Playwright Documentation](https://playwright.dev)
- [Cucumber Documentation](https://cucumber.io)
- [Maven Documentation](https://maven.apache.org)
- [POM Pattern Guide](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

## License

This project is open source and available for educational and commercial use.

## Author

Automation Framework Created with Playwright, Cucumber, and Maven

---

**Last Updated:** May 31, 2026
