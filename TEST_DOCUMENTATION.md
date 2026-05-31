# Data-Driven, Negative, E2E, and Integration Tests Documentation

## Overview

This document describes the comprehensive test suite including data-driven tests, negative tests, end-to-end tests, and integration tests for the SauceDemo automation framework.

## Test Categories

### 1. Data-Driven Tests

Data-driven tests use multiple sets of input data to validate the same test scenario with different values.

**Location:** `src/test/resources/features/datadriven/`
**Feature File:** `user-validation.feature`

#### Test Scenarios:

1. **Login with Multiple Credentials (Scenario Outline)**
   - Tests login with 3 different valid users
   - Uses examples: standard_user, problem_user, performance_glitch_user
   - Validates successful login for each user

2. **Checkout with Various Data (Scenario Outline)**
   - Tests checkout form with different user information
   - Validates form submission with multiple datasets
   - Examples: John Doe, Jane Smith, Robert Johnson

3. **Product Price Validation (Scenario Outline)**
   - Validates all product prices on inventory page
   - Uses scenario outline with all 6 products
   - Ensures price accuracy across products

4. **Cart Total Calculation (Scenario Outline)**
   - Tests cart total calculation with multiple product combinations
   - Validates math accuracy: $55.97, $33.97, $87.97
   - Ensures taxes or fees are correct

#### Running Data-Driven Tests:
```bash
# Run all data-driven tests
mvn clean test -Dtest=DataDrivenTestRunner

# Run specific scenario
mvn test -Dtest=DataDrivenTestRunner -Dcucumber.options="--tags @datadriven"
```

#### Key Features:
- Scenario Outlines for parameterized testing
- Multiple examples in one scenario
- Reusable step definitions
- Test data organized in tables

---

### 2. Negative Tests

Negative tests validate error handling and behavior with invalid inputs.

**Location:** `src/test/resources/features/negative/`
**Feature File:** `negative-tests.feature`

#### Test Scenarios:

1. **Invalid Login Credentials**
   - Invalid username
   - Invalid password
   - Wrong combinations
   - Empty fields
   - Validates error messages

2. **Security Testing**
   - SQL Injection attempts (', --, UNION)
   - XSS attacks (<script>, onerror events)
   - Validates that injection attacks are blocked
   - Ensures proper input sanitization

3. **Unauthorized Access**
   - Attempting to access checkout without login
   - Attempting to access inventory without login
   - Tests redirect to login page

4. **Invalid Checkout Data**
   - Missing first name
   - Missing last name
   - Missing postal code
   - All fields empty
   - Fields with only spaces
   - Special characters in fields

5. **Boundary Conditions**
   - Very long inputs (255+ characters)
   - Negative quantities
   - Invalid product references
   - Session timeout handling

#### Running Negative Tests:
```bash
# Run all negative tests
mvn clean test -Dtest=NegativeTestRunner

# Run specific negative test
mvn test -Dtest=NegativeTestRunner -Dcucumber.options="negative-tests.feature"
```

#### Test Data Examples:

**Invalid Credentials:**
```
| invalid_user    | secret_sauce   | ERROR |
| standard_user   | wrong_password | ERROR |
| locked_out_user | secret_sauce   | ERROR |
```

**SQL Injection Payloads:**
```
| ' OR '1'='1        |
| admin'--           |
| 1' UNION SELECT *  |
```

**XSS Payloads:**
```
| <script>alert('XSS')</script>     |
| <img src=x onerror='alert(1)'>   |
| ';alert('XSS');//                |
```

---

### 3. End-to-End (E2E) Tests

E2E tests validate complete user workflows from start to finish.

**Location:** `src/test/resources/features/e2e/`
**Feature File:** `e2e-tests.feature`

#### Test Scenarios:

1. **Complete Purchase with Single Product**
   - Login → Add product → View cart → Checkout → Confirm
   - Validates full purchase flow
   - Checks success message

2. **Complete Purchase with Multiple Products**
   - Login → Add 3 products → Verify cart → Checkout → Confirm
   - Tests handling of multiple items
   - Validates cart calculations

3. **Add, Remove, and Re-add Products**
   - Tests product lifecycle in cart
   - Add → Remove → Re-add → Verify
   - Ensures cart state management works correctly

4. **Product Sorting and Filtering**
   - Sort by Name (A to Z)
   - Sort by Price (Low to High)
   - Sort by Price (High to Low)
   - Validates sorting algorithms

5. **Continue Shopping Workflow**
   - Add product → View cart → Continue shopping → Add more → Checkout
   - Tests navigation between cart and inventory

6. **Multi-step Full Journey**
   - Browse products with sorting
   - Add products based on price
   - Complete checkout
   - Verify order success

#### Running E2E Tests:
```bash
# Run all E2E tests
mvn clean test -Dtest=E2ETestRunner

# Run with tags
mvn test -Dtest=E2ETestRunner -Dcucumber.options="--tags @e2e"
```

#### Key Validations:
- Page navigation works correctly
- Data persists across pages
- User can complete full workflows
- Success/confirmation messages appear

---

### 4. Integration Tests

Integration tests validate component interactions and data flow between modules.

**Location:** `src/test/resources/features/integration/`
**Feature File:** `integration-tests.feature`

#### Test Scenarios:

1. **Login to Cart to Checkout Flow**
   - Tests authentication → inventory → cart → checkout
   - Validates session creation and persistence
   - Checks cart data in session

2. **Authentication and Authorization**
   - Session token creation
   - Access control validation
   - Permission checking

3. **Inventory and Cart Synchronization**
   - Add product updates both pages
   - Remove product updates both pages
   - Cart badge reflects inventory actions
   - State consistency validation

4. **Product Data Consistency**
   - Product names match across pages
   - Product prices consistent
   - Product descriptions align
   - No data duplication

5. **Multiple User Sessions**
   - Tests isolation between users
   - Session data separation
   - Concurrent user support
   - No data leakage between sessions

6. **Data Persistence Across Pages**
   - Checkout data persists when returning
   - Cart items available on revisit
   - User preferences maintained
   - Session timeout graceful handling

7. **Error Handling Integration**
   - System survives invalid input
   - Graceful error messages
   - No crashes or exceptions
   - User stays on proper page

8. **Full Customer Journey Integration**
   - Browsing → Selection → Purchase
   - All components work together
   - Data flows correctly
   - System remains stable

#### Running Integration Tests:
```bash
# Run all integration tests
mvn clean test -Dtest=IntegrationTestRunner

# Run specific integration scenario
mvn test -Dtest=IntegrationTestRunner -Dcucumber.options="integration-tests.feature"
```

#### Validations:
- Session management
- Data consistency
- Component communication
- State management
- Error recovery

---

## Test Data Management

### UserTestData.java

Contains all test data sets:

```java
// Valid Users
UserTestData.getValidUsers()
- standard_user
- problem_user
- performance_glitch_user

// Invalid Users
UserTestData.getInvalidUsers()
- Non-existent users
- Wrong passwords
- Locked accounts
- Empty credentials

// Valid Checkout Data
UserTestData.getValidCheckoutData()
- Different names and addresses
- Special characters
- Boundary values

// Invalid Checkout Data
UserTestData.getInvalidCheckoutData()
- Missing fields
- All fields empty
- Whitespace only

// Security Test Data
UserTestData.getSqlInjectionTestData()
UserTestData.getXssTestData()
```

### ProductTestData.java

Contains product information:

```java
// All Products
ProductTestData.getAllProducts()
- 6 products with prices and descriptions

// Sort Orders
ProductTestData.getProductsSortedByNameAsc()
ProductTestData.getProductsSortedByNameDesc()
ProductTestData.getProductsSortedByPriceLowToHigh()
ProductTestData.getProductsSortedByPriceHighToLow()
```

---

## Step Definitions

### DataDrivenSteps.java
- `Login result should be "SUCCESS|ERROR"`
- `User is logged in with username and password`
- `Checkout result should be "SUCCESS|ERROR"`
- `Product should have price "$X.XX"`
- `Cart total should be approximately "$X.XX"`

### NegativeTestSteps.java
- `User should not be logged in`
- `User tries to access checkout page directly`
- `User should be redirected to login page`
- `Error should be displayed`
- `Cart should not accept negative quantity`
- Session timeout handling

### E2ETestSteps.java
- `Order confirmation should be displayed`
- `Success message should contain "..."`
- `Order should be successful`
- `Cart item count should be N`
- Product and price sorting validations

### IntegrationTestSteps.java
- `Login should succeed`
- `Session should be established`
- `Cart count should be updated in UI`
- `Product data in cart should match inventory data`
- `System should handle error gracefully`

---

## Running Tests - Complete Guide

### Run All Tests:
```bash
mvn clean test
```

### Run Specific Test Suite:
```bash
# Data-Driven Tests
mvn clean test -Dtest=DataDrivenTestRunner

# Negative Tests
mvn clean test -Dtest=NegativeTestRunner

# End-to-End Tests
mvn clean test -Dtest=E2ETestRunner

# Integration Tests
mvn clean test -Dtest=IntegrationTestRunner

# Original Basic Tests
mvn clean test -Dtest=LoginTestRunner
mvn clean test -Dtest=ShoppingTestRunner
```

### Run Multiple Test Suites:
```bash
# Data-driven + Negative
mvn clean test -Dtest=DataDrivenTestRunner,NegativeTestRunner

# E2E + Integration
mvn clean test -Dtest=E2ETestRunner,IntegrationTestRunner
```

### Run with Specific Tags:
```bash
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @datadriven"
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @negative"
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @e2e"
mvn test -Dtest=TestRunner -Dcucumber.options="--tags @integration"
```

---

## Test Execution Matrix

| Test Type | Total Scenarios | Data Sets | Coverage |
|-----------|-----------------|-----------|----------|
| Data-Driven | 4 | 12+ | Login, Checkout, Prices, Cart Total |
| Negative | 10 | 20+ | Invalid inputs, Security, Unauthorized access |
| E2E | 7 | Multiple flows | Complete user journeys |
| Integration | 10 | Multiple components | System interactions |
| **TOTAL** | **31+** | **40+** | **Comprehensive** |

---

## Expected Test Results

### Successful Execution:
- ✅ All data-driven scenarios execute with multiple examples
- ✅ All negative tests properly reject invalid inputs
- ✅ All E2E workflows complete successfully
- ✅ All integration tests validate component interactions
- ✅ No regressions on original login/shopping tests

### Reports Generated:
- `target/cucumber-reports/data-driven-report.html`
- `target/cucumber-reports/negative-tests-report.html`
- `target/cucumber-reports/e2e-tests-report.html`
- `target/cucumber-reports/integration-tests-report.html`
- `target/cucumber-reports/index.html` (Master report)

---

## Best Practices for Data-Driven Testing

1. **Use Scenario Outlines** for parameterized tests
2. **Organize Test Data** in separate classes
3. **Keep Examples Clear** with descriptive names
4. **Test Edge Cases** (empty, null, boundary values)
5. **Validate Error Messages** in negative tests
6. **Document Test Data** purpose and expected results
7. **Maintain Data Sets** updated with product changes

---

## CI/CD Integration

### Jenkins Pipeline Example:
```groovy
stage('Run Tests') {
    steps {
        sh 'mvn clean test'
    }
}

stage('Data-Driven Tests') {
    steps {
        sh 'mvn test -Dtest=DataDrivenTestRunner'
    }
}

stage('Negative Tests') {
    steps {
        sh 'mvn test -Dtest=NegativeTestRunner'
    }
}

stage('E2E Tests') {
    steps {
        sh 'mvn test -Dtest=E2ETestRunner'
    }
}

stage('Integration Tests') {
    steps {
        sh 'mvn test -Dtest=IntegrationTestRunner'
    }
}
```

---

## Troubleshooting

### Data Not Appearing:
- Check scenario outline syntax
- Verify examples format
- Ensure data types match

### Tests Timing Out:
- Increase browser timeout
- Check website availability
- Verify network connectivity

### Integration Test Failures:
- Check session management
- Verify data persistence
- Validate component interactions

### Negative Tests Not Catching Errors:
- Verify error selectors
- Check error message text
- Ensure proper validations

---

## Maintenance and Updates

### Adding New Data Sets:
1. Add to UserTestData or ProductTestData
2. Update feature file examples
3. Add corresponding step definitions
4. Run regression tests

### Updating Test Data:
1. Keep test data synchronized with actual data
2. Update prices when products change
3. Add new products to test data
4. Remove deprecated scenarios

### Extending Test Coverage:
1. Add new scenario outlines
2. Include edge cases
3. Test new features
4. Update integration tests

---

**Last Updated:** May 31, 2026
**Framework Version:** 1.0.0
**Status:** Production Ready
