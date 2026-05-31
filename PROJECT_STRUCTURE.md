# Project Structure & Architecture

## Complete Directory Layout

```
PlaywrightDemo/
│
├── pom.xml                          # Maven configuration with all dependencies
├── config.properties                # Environment configuration
├── .gitignore                       # Git ignore rules
├── README.md                        # Main documentation
├── QUICKSTART.md                    # Quick start guide
├── PROJECT_STRUCTURE.md             # This file
│
└── src/
    ├── main/
    │   └── resources/
    │       └── simplelogger.properties  # Logging configuration
    │
    └── test/
        ├── java/
        │   ├── pageObjects/
        │   │   ├── BasePage.java          # Base class for all page objects
        │   │   ├── LoginPage.java         # Login page operations
        │   │   ├── InventoryPage.java     # Product inventory page
        │   │   ├── CartPage.java          # Shopping cart page
        │   │   └── CheckoutPage.java      # Checkout/payment page
        │   │
        │   ├── stepDefinitions/
        │   │   ├── Hooks.java             # Before/After hooks for scenarios
        │   │   ├── LoginSteps.java        # Login scenario step definitions
        │   │   └── ShoppingSteps.java     # Shopping scenario step definitions
        │   │
        │   ├── runners/
        │   │   ├── TestRunner.java        # Main test runner (runs all tests)
        │   │   ├── LoginTestRunner.java   # Login tests only
        │   │   └── ShoppingTestRunner.java # Shopping tests only
        │   │
        │   └── utils/
        │       ├── BrowserFactory.java    # Browser initialization & management
        │       └── ScenarioContext.java   # Data sharing between steps
        │
        └── resources/
            └── features/
                ├── login.feature          # Login scenarios in Gherkin
                └── shopping.feature       # Shopping scenarios in Gherkin

└── target/                          # Build output (auto-generated)
    ├── cucumber-reports/            # HTML test reports
    └── cucumber-json/               # JSON/XML reports for CI/CD
```

## Component Details

### 1. Page Objects (pageObjects package)

#### BasePage.java
- **Purpose:** Base class containing common methods for all pages
- **Key Methods:**
  - `navigateTo()` - Navigate to URL
  - `click()` - Click elements
  - `fill()` - Fill text in fields
  - `getText()` - Get text from elements
  - `isVisible()` - Check element visibility
  - `waitForElement()` - Wait for element to appear
  - `takeScreenshot()` - Capture screenshots

#### LoginPage.java
- **Purpose:** Handles login page interactions
- **Key Elements:**
  - Username field (data-test='username')
  - Password field (data-test='password')
  - Login button (data-test='login-button')
  - Error message display
- **Key Methods:**
  - `enterUsername()` - Enter username
  - `enterPassword()` - Enter password
  - `clickLoginButton()` - Click login
  - `login()` - Complete login flow
  - `getErrorMessage()` - Get error text
  - `isErrorMessageDisplayed()` - Check error visibility

#### InventoryPage.java
- **Purpose:** Handles product listing and shopping interactions
- **Key Elements:**
  - Product list container
  - Individual product items
  - Add to cart buttons
  - Remove buttons
  - Sort dropdown
  - Cart badge
  - Cart icon
- **Key Methods:**
  - `getProductCount()` - Count products
  - `getAllProductNames()` - Get all product names
  - `addProductToCart()` - Add product by name
  - `removeProductFromCart()` - Remove product
  - `getCartCount()` - Get items in cart
  - `selectSortOption()` - Sort products
  - `areProductsSortedByNameAscending()` - Verify sort order
  - `getAllProductPrices()` - Get all prices

#### CartPage.java
- **Purpose:** Handles shopping cart operations
- **Key Elements:**
  - Cart items list
  - Item names, prices, quantities
  - Remove buttons
  - Checkout button
  - Continue shopping button
- **Key Methods:**
  - `getCartItemCount()` - Count cart items
  - `getCartItemNames()` - Get item names
  - `isProductInCart()` - Check if product exists
  - `removeItemFromCart()` - Remove item
  - `clickCheckoutButton()` - Proceed to checkout
  - `getTotalPrice()` - Calculate total

#### CheckoutPage.java
- **Purpose:** Handles checkout and payment information
- **Key Elements:**
  - First name field
  - Last name field
  - Postal code field
  - Continue button
  - Finish button
  - Order summary
  - Success message
- **Key Methods:**
  - `enterFirstName()` - Enter first name
  - `enterLastName()` - Enter last name
  - `enterPostalCode()` - Enter postal code
  - `clickContinueButton()` - Continue to review
  - `clickFinishButton()` - Complete order
  - `isOrderSummaryDisplayed()` - Verify summary
  - `isOrderSuccessful()` - Verify success

### 2. Step Definitions (stepDefinitions package)

#### Hooks.java
- **Purpose:** Setup and teardown for each test scenario
- **Methods:**
  - `@Before setUp()` - Initialize browser before each scenario
  - `@After tearDown()` - Close browser after each scenario
- **Responsibilities:**
  - Browser initialization
  - Page object initialization
  - Logging start/end of tests
  - Resource cleanup

#### LoginSteps.java
- **Purpose:** Implement login feature steps
- **Step Methods:** (matches steps in login.feature)
  - Navigate to website
  - Enter username
  - Enter password
  - Click login button
  - Verify successful login
  - Verify inventory page display
  - Verify error messages

#### ShoppingSteps.java
- **Purpose:** Implement shopping feature steps
- **Step Methods:** (matches steps in shopping.feature)
  - View products
  - Add to cart
  - Remove from cart
  - View cart
  - Proceed to checkout
  - Enter checkout information
  - Verify order completion
  - Sort and filter products

### 3. Test Runners (runners package)

#### TestRunner.java
- **Purpose:** Main test runner executing all features
- **Configuration:**
  - Features: `src/test/resources/features`
  - Plugins: HTML, JSON, Junit reports
  - Monochrome output: true
  - All step definitions included

#### LoginTestRunner.java
- **Purpose:** Execute only login feature tests
- **Configuration:**
  - Features: `src/test/resources/features/login.feature`
  - Same plugins and settings

#### ShoppingTestRunner.java
- **Purpose:** Execute only shopping feature tests
- **Configuration:**
  - Features: `src/test/resources/features/shopping.feature`
  - Same plugins and settings

### 4. Utilities (utils package)

#### BrowserFactory.java
- **Purpose:** Centralized browser instance management
- **Key Methods:**
  - `initializeBrowser()` - Create browser instance
  - `getBrowser()` - Get browser
  - `getBrowserContext()` - Get context
  - `getPage()` - Get page instance
  - `closeBrowser()` - Clean up resources
- **Configuration:**
  - Browser: Chromium
  - Headless: false (headed mode)
  - Viewport: 1280x720
  - Single instance pattern

#### ScenarioContext.java
- **Purpose:** Share data between step definitions
- **Key Methods:**
  - `initialize()` - Initialize page objects
  - Getters for all page objects
- **Benefit:** Allows steps to interact with the same page instance

### 5. Feature Files (resources/features)

#### login.feature
- **Scenarios:**
  1. Successful login with valid credentials
  2. Login with invalid username
  3. Login with invalid password
  4. Login with locked out user
- **Format:** Gherkin (Human-readable BDD format)

#### shopping.feature
- **Scenarios:**
  1. View products on inventory page
  2. Add single product to cart
  3. Add multiple products to cart
  4. Remove product from cart
  5. Complete purchase with checkout
  6. Sort products by name
  7. Filter products by price
- **Format:** Gherkin with Background setup

### 6. Configuration Files

#### pom.xml
- **Purpose:** Maven project configuration
- **Contains:**
  - Project metadata
  - Maven plugins
  - Test dependencies
  - Build configuration
  - Report plugins

#### config.properties
- **Purpose:** Environment-specific settings
- **Contains:**
  - Application URL
  - Browser settings
  - Test data
  - Report paths
  - Log levels

#### simplelogger.properties
- **Purpose:** SLF4J logging configuration
- **Contains:**
  - Log levels
  - Date/time format
  - Log message formatting

## Data Flow & Architecture

### Test Execution Flow

```
┌─────────────────────────────────────────────┐
│ Maven Command (mvn clean test)              │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Test Runner (TestRunner.java)               │
│ Finds and runs all feature files            │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Hooks.java @Before                          │
│ - Initializes Playwright                    │
│ - Creates Page instance                     │
│ - Initializes page objects                  │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Feature File (Gherkin)                      │
│ - Given: Setup conditions                   │
│ - When: User actions                        │
│ - Then: Verify results                      │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Step Definition Classes                     │
│ - LoginSteps.java                           │
│ - ShoppingSteps.java                        │
│ Maps Gherkin steps to Java code             │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Page Objects (POM)                          │
│ - LoginPage.java                            │
│ - InventoryPage.java                        │
│ - CartPage.java                             │
│ - CheckoutPage.java                         │
│ Encapsulates page interactions              │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Playwright API                              │
│ - Navigate to URLs                          │
│ - Find elements                             │
│ - Interact with elements                    │
│ - Verify results                            │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Browser (Chromium)                          │
│ - Executes actions on website               │
│ - Returns results                           │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Hooks.java @After                           │
│ - Closes page                               │
│ - Closes browser context                    │
│ - Stops browser                             │
│ - Closes Playwright                         │
└────────────────────┬────────────────────────┘
                     │
                     ▼
┌─────────────────────────────────────────────┐
│ Reports Generated                           │
│ - HTML: target/cucumber-reports/            │
│ - JSON: target/cucumber-json/               │
│ - XML: target/cucumber-json/                │
└─────────────────────────────────────────────┘
```

## Dependency Injection Flow

```
┌─────────────────────────────────────┐
│ Hooks.java                          │
│ Constructor receives ScenarioContext │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│ ScenarioContext                     │
│ - Page instance                     │
│ - LoginPage instance                │
│ - InventoryPage instance            │
│ - CartPage instance                 │
│ - CheckoutPage instance             │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│ LoginSteps.java                     │
│ Receives ScenarioContext in         │
│ constructor                         │
└────────────┬────────────────────────┘
             │
             ▼
┌─────────────────────────────────────┐
│ ShoppingSteps.java                  │
│ Receives ScenarioContext in         │
│ constructor                         │
└─────────────────────────────────────┘
```

## Design Patterns Used

### 1. Page Object Model (POM)
- Each page represented as a class
- Locators encapsulated in page classes
- Methods for page interactions
- Separation of test logic from page logic

### 2. Behavior Driven Development (BDD)
- Human-readable feature files
- Gherkin language
- Business-friendly test scenarios
- Clear Given-When-Then structure

### 3. Dependency Injection
- PicoContainer handles dependencies
- Constructor injection
- ScenarioContext for data sharing
- Loose coupling between components

### 4. Factory Pattern
- BrowserFactory for browser creation
- Single instance management
- Centralized configuration

### 5. Hook Pattern
- Before/After setup and teardown
- Resource management
- Consistent test environment

## Test Execution Examples

### Run all tests:
```bash
mvn clean test
```

### Run login tests only:
```bash
mvn clean test -Dtest=LoginTestRunner
```

### Run shopping tests only:
```bash
mvn clean test -Dtest=ShoppingTestRunner
```

### Run specific feature:
```bash
mvn test -Dcucumber.options="src/test/resources/features/login.feature"
```

## Key Features

1. **Cross-platform:** Works on Windows, Mac, Linux
2. **No flakiness:** Explicit waits eliminate timing issues
3. **Maintainable:** POM pattern centralizes selectors
4. **BDD-friendly:** Feature files are human-readable
5. **CI/CD ready:** JSON/XML reports for integration
6. **Scalable:** Easy to add new pages and scenarios
7. **Reusable:** Step definitions can be shared
8. **Well-documented:** Clear code and documentation

## Extension Points

To add new features:

1. **New page:** Create `NewPage.java` extending `BasePage`
2. **New steps:** Create `NewSteps.java` implementing Gherkin steps
3. **New scenarios:** Add to existing `.feature` files
4. **New data:** Update `config.properties`

All components follow the same patterns for consistency.
