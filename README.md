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

**Run only Login Tests:**
```bash
mvn clean test -Dtest=LoginTestRunner
```

**Run only Shopping Tests:**
```bash
mvn clean test -Dtest=ShoppingTestRunner
```

**Run All Tests from TestRunner:**
```bash
mvn clean test -Dtest=TestRunner
```

### Run Specific Feature File
```bash
mvn clean test -Dtest=TestRunner -Dcucumber.options="src/test/resources/features/login.feature"
```

### Run Tests with Tags
```bash
mvn clean test -Dtest=TestRunner -Dcucumber.options="--tags @login"
```

## Available Test Scenarios

### Login Tests (`login.feature`)
1. ✅ Successful login with valid credentials
2. ✅ Login with invalid username
3. ✅ Login with invalid password
4. ✅ Login with locked out user

### Shopping Tests (`shopping.feature`)
1. ✅ View products on inventory page
2. ✅ Add single product to cart
3. ✅ Add multiple products to cart
4. ✅ Remove product from cart
5. ✅ Complete purchase with checkout
6. ✅ Sort products by name
7. ✅ Filter products by price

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
├── cucumber-reports/     # HTML reports
│   ├── index.html
│   ├── login-report.html
│   └── shopping-report.html
└── cucumber-json/        # JSON reports for CI/CD
    ├── cucumber.json
    ├── login.json
    ├── shopping.json
    └── cucumber.xml
```

### View HTML Report
After running tests, open the HTML report:
```
target/cucumber-reports/index.html
```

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

```bash
# Clean and build
mvn clean install

# Run all tests
mvn clean test

# Skip tests during build
mvn clean install -DskipTests

# View dependencies
mvn dependency:tree

# Update dependencies
mvn versions:display-dependency-updates

# Package the project
mvn clean package

# Deploy to repository
mvn clean deploy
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
