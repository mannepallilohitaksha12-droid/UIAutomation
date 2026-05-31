# Test Execution Quick Reference

## All Test Runners

```bash
# Everything
mvn clean test

# Individual Runners
mvn clean test -Dtest=TestRunner              # All original tests
mvn clean test -Dtest=LoginTestRunner         # Login tests only
mvn clean test -Dtest=ShoppingTestRunner      # Shopping tests only
mvn clean test -Dtest=DataDrivenTestRunner    # Data-driven scenarios
mvn clean test -Dtest=NegativeTestRunner      # Negative/error tests
mvn clean test -Dtest=E2ETestRunner           # End-to-end workflows
mvn clean test -Dtest=IntegrationTestRunner   # Component integration

# Combinations
mvn clean test -Dtest=DataDrivenTestRunner,NegativeTestRunner
mvn clean test -Dtest=E2ETestRunner,IntegrationTestRunner
mvn clean test -Dtest=LoginTestRunner,ShoppingTestRunner
```

## Test Types Overview

### ✅ Basic Functionality Tests
- **File:** `src/test/resources/features/login.feature`
- **File:** `src/test/resources/features/shopping.feature`
- **Runner:** LoginTestRunner, ShoppingTestRunner
- **Count:** 8 scenarios
- **Focus:** Happy path testing

### 📊 Data-Driven Tests
- **File:** `src/test/resources/features/datadriven/user-validation.feature`
- **Runner:** DataDrivenTestRunner
- **Count:** 12+ scenarios (with multiple examples each)
- **Focus:** Multiple data inputs, Scenario Outlines
- **Test Data:** UserTestData, ProductTestData classes
- **Examples:** 3 users, 3 checkouts, 6 products, 3 cart combinations

### ❌ Negative Tests
- **File:** `src/test/resources/features/negative/negative-tests.feature`
- **Runner:** NegativeTestRunner
- **Count:** 10+ scenarios
- **Focus:** Error handling, Security, Validation
- **Security:** SQL Injection, XSS, Unauthorized access
- **Edge Cases:** Empty fields, Long inputs, Invalid data

### 🎯 End-to-End Tests
- **File:** `src/test/resources/features/e2e/e2e-tests.feature`
- **Runner:** E2ETestRunner
- **Count:** 7+ scenarios
- **Focus:** Complete user workflows
- **Workflows:** Login → Purchase, Sorting, Filtering, Navigation

### 🔗 Integration Tests
- **File:** `src/test/resources/features/integration/integration-tests.feature`
- **Runner:** IntegrationTestRunner
- **Count:** 10+ scenarios
- **Focus:** Component interaction, Data flow, Session management
- **Validates:** Auth → Inventory → Cart → Checkout

## Step Definitions

### Login Steps (LoginSteps.java)
```java
Given "User navigates to SauceDemo website"
When "User enters username as \"username\""
When "User enters password as \"password\""
When "User clicks login button"
Then "User should be logged in successfully"
Then "Inventory page should be displayed"
Then "Error message should be displayed"
Then "Error message should contain \"text\""
```

### Shopping Steps (ShoppingSteps.java)
```java
Then "User should see at least N products"
When "User adds \"product\" to cart"
When "User removes \"product\" from cart"
When "User clicks cart icon"
When "User clicks checkout button"
Then "Cart badge should show N item(s)"
When "User clicks on sort dropdown"
When "User selects \"option\" option"
Then "Products should be sorted alphabetically"
Then "Products should be sorted by price"
```

### Data-Driven Steps (DataDrivenSteps.java)
```java
Then "Login result should be \"SUCCESS|ERROR\""
Given "User is logged in with username \"X\" and password \"Y\""
Then "Checkout result should be \"SUCCESS|ERROR\""
Then "Product \"name\" should have price \"$X.XX\""
Then "Cart total should be approximately \"$X.XX\""
```

### Negative Steps (NegativeTestSteps.java)
```java
Then "User should not be logged in"
When "User tries to access checkout page directly"
When "User attempts to add non-existent product to cart"
Then "Cart should not accept negative quantity"
When "User enters first name with 255 characters"
Then "Error should be displayed"
```

### E2E Steps (E2ETestSteps.java)
```java
Then "Order confirmation should be displayed"
Then "Success message should contain \"text\""
Then "Order should be successful"
Then "Cart item count should be N"
When "User adds first visible product to cart"
Then "Products should be sorted by price in descending order"
```

### Integration Steps (IntegrationTestSteps.java)
```java
Then "Login should succeed"
Then "Session should be established"
Then "Cart count should be updated in UI"
Then "Product data in cart should match inventory data"
Then "System should handle error gracefully"
```

## Test Data Classes

### UserTestData.java
```java
UserTestData.getValidUsers()           // 3 valid users
UserTestData.getInvalidUsers()         // 6 invalid users
UserTestData.getValidCheckoutData()    // 5 valid checkouts
UserTestData.getInvalidCheckoutData()  // 5 invalid checkouts
UserTestData.getSqlInjectionTestData() // 3 SQL payloads
UserTestData.getXssTestData()          // 3 XSS payloads
UserTestData.getSpecialCharactersTestData()  // International chars
UserTestData.getBoundaryValueTestData()     // Edge cases
```

### ProductTestData.java
```java
ProductTestData.getAllProducts()       // 6 products with prices
ProductTestData.getSortOptions()       // All sort methods
ProductTestData.getProductsSortedByNameAsc()
ProductTestData.getProductsSortedByNameDesc()
ProductTestData.getProductsSortedByPriceLowToHigh()
ProductTestData.getProductsSortedByPriceHighToLow()
```

## Page Objects

```
BasePage (Abstract)
├── LoginPage
├── InventoryPage
├── CartPage
└── CheckoutPage
```

### BasePage Methods
```java
navigateTo(url)
click(selector)
fill(selector, text)
getText(selector)
isVisible(selector)
waitForElement(selector)
getElementCount(selector)
takeScreenshot(fileName)
```

### LoginPage Methods
```java
navigateToLoginPage()
enterUsername(username)
enterPassword(password)
clickLoginButton()
login(username, password)
getErrorMessage()
isErrorMessageDisplayed()
```

### InventoryPage Methods
```java
getProductCount()
getAllProductNames()
addProductToCart(productName)
removeProductFromCart(productName)
getCartCount()
selectSortOption(option)
areProductsSortedByNameAscending()
getAllProductPrices()
areProductsSortedByPriceAscending()
```

### CartPage Methods
```java
getCartItemCount()
getCartItemNames()
isProductInCart(productName)
removeItemFromCart(productName)
clickCheckoutButton()
getTotalPrice()
```

### CheckoutPage Methods
```java
enterFirstName(firstName)
enterLastName(lastName)
enterPostalCode(postalCode)
clickContinueButton()
clickFinishButton()
isOrderSummaryDisplayed()
isOrderSuccessful()
getSuccessMessage()
```

## Directory Structure

```
src/
├── main/resources/
│   └── simplelogger.properties
└── test/
    ├── java/
    │   ├── pageObjects/         # Page Object Model
    │   │   ├── BasePage.java
    │   │   ├── LoginPage.java
    │   │   ├── InventoryPage.java
    │   │   ├── CartPage.java
    │   │   └── CheckoutPage.java
    │   ├── stepDefinitions/     # Step Implementations
    │   │   ├── Hooks.java
    │   │   ├── LoginSteps.java
    │   │   ├── ShoppingSteps.java
    │   │   ├── DataDrivenSteps.java
    │   │   ├── NegativeTestSteps.java
    │   │   ├── E2ETestSteps.java
    │   │   └── IntegrationTestSteps.java
    │   ├── runners/             # Test Runners
    │   │   ├── TestRunner.java
    │   │   ├── LoginTestRunner.java
    │   │   ├── ShoppingTestRunner.java
    │   │   ├── DataDrivenTestRunner.java
    │   │   ├── NegativeTestRunner.java
    │   │   ├── E2ETestRunner.java
    │   │   └── IntegrationTestRunner.java
    ├── testData/               # Test Data Providers
    │   ├── UserTestData.java
    │   └── ProductTestData.java
    └── resources/features/
        ├── login.feature
        ├── shopping.feature
        ├── datadriven/
        │   └── user-validation.feature
        ├── negative/
        │   └── negative-tests.feature
        ├── e2e/
        │   └── e2e-tests.feature
        └── integration/
            └── integration-tests.feature
```

## Feature Files Summary

| Feature File | Scenarios | Type | Purpose |
|--------------|-----------|------|---------|
| login.feature | 4 | Basic | Login validation |
| shopping.feature | 7 | Basic | Shopping operations |
| user-validation.feature | 4 | Data-Driven | Multiple data sets |
| negative-tests.feature | 10 | Negative | Error handling |
| e2e-tests.feature | 7 | E2E | Full workflows |
| integration-tests.feature | 10 | Integration | Component interaction |

## Report Locations

```
target/
├── cucumber-reports/
│   ├── index.html                          # Main report
│   ├── login-report.html
│   ├── shopping-report.html
│   ├── data-driven-report.html
│   ├── negative-tests-report.html
│   ├── e2e-tests-report.html
│   └── integration-tests-report.html
├── cucumber-json/
│   ├── cucumber.json                       # Main JSON
│   ├── login.json
│   ├── shopping.json
│   ├── data-driven.json
│   ├── negative-tests.json
│   ├── e2e-tests.json
│   ├── integration-tests.json
│   └── cucumber.xml                        # JUnit format
```

## Common Commands

```bash
# Build without tests
mvn clean install -DskipTests

# Run tests in headed mode (see browser)
mvn clean test

# Run tests in headless mode
# Modify BrowserFactory.java setHeadless(true)

# Run specific feature
mvn test -Dtest=TestRunner -Dcucumber.options="feature-name.feature"

# Run with specific tag
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @tag-name"

# Run dry run (check syntax)
mvn test -Dtest=TestRunner -Dcucumber.options="--dry-run"

# Generate only report
mvn verify

# Skip ITs (Integration Tests)
mvn clean package -DskipITs

# View test output
mvn test -e -X

# Clean before running
mvn clean test
```

## Test Data Examples

### Valid Users
```
Username: standard_user        Password: secret_sauce ✓
Username: problem_user         Password: secret_sauce ✓
Username: performance_glitch_user Password: secret_sauce ✓
```

### Invalid Users
```
Username: invalid_user         Password: secret_sauce ✗
Username: locked_out_user      Password: secret_sauce ✗ (locked)
Username: standard_user        Password: wrong_password ✗
```

### Products (with prices)
```
Sauce Labs Backpack            = $29.99
Sauce Labs Bike Light          = $9.99
Sauce Labs Bolt T-Shirt        = $15.99
Sauce Labs Fleece Jacket       = $49.99
Sauce Labs Onesie              = $7.99
Test.allTheThings() T-Shirt    = $15.99
```

### Checkout Data
```
First Name: John      Last Name: Doe      Postal: 12345 ✓
First Name: <empty>   Last Name: Doe      Postal: 12345 ✗
First Name: <script>  Last Name: Doe      Postal: 12345 ✗
```

## Execution Time Estimates

| Test Suite | Count | Duration | Notes |
|-----------|-------|----------|-------|
| Login | 4 | 30 sec | Quick validation |
| Shopping | 7 | 1 min | Basic workflows |
| Data-Driven | 12+ | 2-3 min | Multiple examples |
| Negative | 10+ | 1-2 min | Fast checks |
| E2E | 7+ | 3-4 min | Complete flows |
| Integration | 10+ | 2-3 min | Component tests |
| **ALL** | **50+** | **12-15 min** | **Full suite** |

## Useful Links

- Documentation: [TEST_DOCUMENTATION.md](TEST_DOCUMENTATION.md)
- Advanced Guide: [ADVANCED_TESTING.md](ADVANCED_TESTING.md)
- Main README: [README.md](README.md)
- Quick Start: [QUICKSTART.md](QUICKSTART.md)
- Project Structure: [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)

---

**Last Updated:** May 31, 2026
