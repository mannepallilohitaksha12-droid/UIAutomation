# Advanced Testing Guide - Data-Driven, Negative, E2E, and Integration Tests

## Quick Reference

### Test Runners Available:
```bash
mvn clean test -Dtest=TestRunner              # All tests
mvn clean test -Dtest=DataDrivenTestRunner    # Data-driven tests only
mvn clean test -Dtest=NegativeTestRunner      # Negative tests only
mvn clean test -Dtest=E2ETestRunner           # End-to-end tests only
mvn clean test -Dtest=IntegrationTestRunner   # Integration tests only
mvn clean test -Dtest=LoginTestRunner         # Login tests only
mvn clean test -Dtest=ShoppingTestRunner      # Shopping tests only
```

## Test Suite Details

### 1. Data-Driven Tests (12+ Scenarios)
**Location:** `src/test/resources/features/datadriven/user-validation.feature`

Tests multiple data inputs with scenario outlines:
- ✅ Login with 3 different valid users
- ✅ Checkout with 3 different customer profiles
- ✅ Product price validation for all 6 products
- ✅ Cart total calculations with different product combinations

**Run Command:**
```bash
mvn clean test -Dtest=DataDrivenTestRunner
```

**Report Location:**
```
target/cucumber-reports/data-driven-report.html
```

---

### 2. Negative Tests (10+ Scenarios)
**Location:** `src/test/resources/features/negative/negative-tests.feature`

Security and error handling validation:
- ✅ Invalid credentials (6 scenarios)
- ✅ SQL Injection attempts (4 payloads)
- ✅ XSS attacks (4 payloads)
- ✅ Invalid checkout data (5 scenarios)
- ✅ Unauthorized access attempts (2 scenarios)
- ✅ Session timeout handling
- ✅ Boundary value testing

**Run Command:**
```bash
mvn clean test -Dtest=NegativeTestRunner
```

**Report Location:**
```
target/cucumber-reports/negative-tests-report.html
```

---

### 3. End-to-End Tests (7+ Scenarios)
**Location:** `src/test/resources/features/e2e/e2e-tests.feature`

Complete user workflows from login to purchase:
- ✅ Single product purchase flow
- ✅ Multiple products purchase flow
- ✅ Add/remove/re-add product flow
- ✅ Product sorting and filtering
- ✅ Continue shopping workflow
- ✅ Full customer journey with browsing
- ✅ Order confirmation validation

**Run Command:**
```bash
mvn clean test -Dtest=E2ETestRunner
```

**Report Location:**
```
target/cucumber-reports/e2e-tests-report.html
```

---

### 4. Integration Tests (10+ Scenarios)
**Location:** `src/test/resources/features/integration/integration-tests.feature`

Component interaction and data flow validation:
- ✅ Login → Cart → Checkout integration
- ✅ Authentication and authorization flow
- ✅ Inventory and cart synchronization
- ✅ Product data consistency across pages
- ✅ Multiple user session isolation
- ✅ Data persistence across navigation
- ✅ Error handling and recovery
- ✅ Cart item persistence
- ✅ Product availability checks
- ✅ Form validation integration

**Run Command:**
```bash
mvn clean test -Dtest=IntegrationTestRunner
```

**Report Location:**
```
target/cucumber-reports/integration-tests-report.html
```

---

## Test Data Used

### Test Users:
```
✓ Valid Users:
  - standard_user / secret_sauce (Full features)
  - problem_user / secret_sauce (Visual glitches)
  - performance_glitch_user / secret_sauce (Slow loading)

✗ Invalid Users:
  - locked_out_user / secret_sauce (Locked account)
  - Non-existent users
  - Various SQL injection attempts
  - Various XSS payloads
```

### Test Products:
```
All 6 products with prices and validations:
- Sauce Labs Backpack ($29.99)
- Sauce Labs Bike Light ($9.99)
- Sauce Labs Bolt T-Shirt ($15.99)
- Sauce Labs Fleece Jacket ($49.99)
- Sauce Labs Onesie ($7.99)
- Test.allTheThings() T-Shirt (Red) ($15.99)
```

### Test Checkout Data:
```
✓ Valid Data:
  - John Doe, 12345
  - Jane Smith, 54321
  - Robert Johnson, 00000
  - José García (special chars)
  - Boundary values

✗ Invalid Data:
  - Missing first name
  - Missing last name
  - Missing postal code
  - All fields empty
  - 255+ character names
  - SQL injection attempts
  - XSS payloads
```

---

## Running Combined Test Suites

### Run All New Tests (Excluding originals):
```bash
mvn clean test \
  -Dtest=DataDrivenTestRunner,NegativeTestRunner,E2ETestRunner,IntegrationTestRunner
```

### Run All Tests (Including original login/shopping):
```bash
mvn clean test
```

### Run Specific Test Type with Details:
```bash
# Data-Driven with verbose output
mvn clean test -Dtest=DataDrivenTestRunner -e -X

# Negative with detailed reporting
mvn clean test -Dtest=NegativeTestRunner

# E2E tests with extended timeout
mvn clean test -Dtest=E2ETestRunner -DargLine="-Dbrowser.timeout=60000"
```

---

## Understanding Test Results

### Success Indicators:
```
✅ All scenarios PASSED
✅ All example sets executed
✅ No errors in console
✅ HTML reports generated
✅ JSON reports available for CI/CD
```

### Failure Investigation:
```
❌ If data-driven tests fail:
   - Check test data format in feature file
   - Verify example data matches test expectations
   - Review step definitions for parameter handling

❌ If negative tests fail:
   - Confirm error messages match site
   - Check security configurations
   - Verify input validation is working

❌ If E2E tests fail:
   - Check page navigation flow
   - Verify UI elements exist
   - Test network connectivity
   - Check browser session management

❌ If integration tests fail:
   - Verify session management
   - Check data persistence
   - Validate component interactions
   - Check for race conditions
```

---

## Report Analysis

### Main Report (index.html):
Opens to overview of all test suites with:
- Total scenarios run
- Pass/fail statistics
- Execution time
- Feature coverage

### Individual Reports:
Each test type has dedicated HTML report:
- Detailed step-by-step execution
- Screenshot placeholders
- Error messages
- Duration per step

### JSON Reports:
For CI/CD integration:
```
target/cucumber-json/
├── cucumber.json (all tests)
├── data-driven.json
├── negative-tests.json
├── e2e-tests.json
├── integration-tests.json
└── cucumber.xml (JUnit format)
```

---

## Integration with CI/CD

### Jenkins Example:
```groovy
pipeline {
    agent any
    
    stages {
        stage('Setup') {
            steps {
                sh 'mvn clean install'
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
        
        stage('Publish Reports') {
            steps {
                publishHTML(target: [
                    reportDir: 'target/cucumber-reports',
                    reportFiles: 'index.html',
                    reportName: 'Cucumber Report'
                ])
            }
        }
    }
}
```

### GitHub Actions Example:
```yaml
name: Automation Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
      - uses: actions/checkout@v2
      
      - name: Setup Java
        uses: actions/setup-java@v2
        with:
          java-version: '11'
      
      - name: Install Dependencies
        run: mvn clean install
      
      - name: Run Data-Driven Tests
        run: mvn test -Dtest=DataDrivenTestRunner
      
      - name: Run Negative Tests
        run: mvn test -Dtest=NegativeTestRunner
      
      - name: Run E2E Tests
        run: mvn test -Dtest=E2ETestRunner
      
      - name: Run Integration Tests
        run: mvn test -Dtest=IntegrationTestRunner
      
      - name: Upload Reports
        if: always()
        uses: actions/upload-artifact@v2
        with:
          name: test-reports
          path: target/cucumber-reports/
```

---

## Test Execution Timeline

| Test Type | Scenarios | Avg Duration | Notes |
|-----------|-----------|--------------|-------|
| Data-Driven | 12+ | 2-3 min | Multiple examples |
| Negative | 10+ | 1-2 min | Fast validation |
| E2E | 7+ | 3-4 min | Full workflows |
| Integration | 10+ | 2-3 min | Component tests |
| **Total** | **39+** | **10-15 min** | **Full suite** |

---

## Troubleshooting Guide

### Issue: "No tests were executed"
**Solution:**
```bash
mvn clean compile
mvn test -Dtest=DataDrivenTestRunner
```

### Issue: "Browser timeout during tests"
**Solution:** Update timeout in BrowserFactory.java:
```java
page.waitForLoadState(new Page.WaitForLoadStateOptions().setTimeout(60000));
```

### Issue: "Test data not found"
**Solution:** Verify test data classes exist:
```bash
ls -la src/test/java/testData/
```

### Issue: "Reports not generated"
**Solution:** Ensure report directory exists:
```bash
mkdir -p target/cucumber-reports
mkdir -p target/cucumber-json
```

### Issue: "Security tests failing"
**Solution:** Website may have changed payload handling. Update:
- NegativeTestSteps.java
- negative-tests.feature with new payloads

---

## Next Steps

1. **Run Data-Driven Tests First**
   ```bash
   mvn clean test -Dtest=DataDrivenTestRunner
   ```

2. **Review Negative Tests Results**
   ```bash
   mvn clean test -Dtest=NegativeTestRunner
   ```

3. **Validate E2E Workflows**
   ```bash
   mvn clean test -Dtest=E2ETestRunner
   ```

4. **Check Integration Points**
   ```bash
   mvn clean test -Dtest=IntegrationTestRunner
   ```

5. **Generate Final Report**
   ```bash
   mvn clean test
   ```

6. **Analyze Reports**
   - Open `target/cucumber-reports/index.html` in browser
   - Review execution summary
   - Check for any failures

---

## Support & Documentation

- [Cucumber BDD Docs](https://cucumber.io/docs/cucumber/)
- [Playwright Java Guide](https://playwright.dev/java/)
- [TestData Documentation](TEST_DOCUMENTATION.md)
- [Main Project README](README.md)
- [Quick Start Guide](QUICKSTART.md)

---

**Last Updated:** May 31, 2026
**Framework Version:** 2.0 (Enhanced with Data-Driven Tests)
**Test Coverage:** 40+ scenarios with multiple data sets
