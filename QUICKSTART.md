# Quick Start Guide

## 1. Initial Setup (One-time)

```bash
# Navigate to project directory
cd PlaywrightDemo

# Install dependencies and Playwright browsers
mvn clean install
```

## 2. Run Tests

### Option A: Run All Tests
```bash
mvn clean test
```

### Option B: Run Specific Test Suite
```bash
# Run only login tests
mvn clean test -Dtest=LoginTestRunner

# Run only shopping tests
mvn clean test -Dtest=ShoppingTestRunner
```

## 3. View Reports

After tests complete, open the HTML report:
```
Windows: target\cucumber-reports\index.html
Linux/Mac: target/cucumber-reports/index.html
```

## Common Commands

| Command | Description |
|---------|-------------|
| `mvn clean test` | Run all tests |
| `mvn clean test -Dtest=LoginTestRunner` | Run login tests only |
| `mvn clean test -Dtest=ShoppingTestRunner` | Run shopping tests only |
| `mvn clean install -DskipTests` | Install without running tests |
| `mvn clean package` | Create deployable package |

## Test Credentials

**Standard User (All Features)**
- Username: `standard_user`
- Password: `secret_sauce`

**Problem Users:**
- `locked_out_user` - Account is locked
- `problem_user` - Visual issues
- `performance_glitch_user` - Slow loading

## File Structure Reference

```
src/
├── test/
│   ├── java/
│   │   ├── pageObjects/     → Page Object Model classes
│   │   ├── stepDefinitions/ → Cucumber step implementations
│   │   ├── runners/         → Test runner classes
│   │   └── utils/           → Utilities & Hooks
│   └── resources/
│       └── features/        → .feature files (BDD scenarios)
└── main/
    └── resources/           → Configuration files
```

## Troubleshooting

**Tests not running:**
```bash
mvn clean install -U
mvn clean test
```

**Port issues:**
- Check if port 3000 is available or modify configuration

**Slow tests:**
- Increase timeout in browser setup
- Check internet connection
- Verify website is accessible

## Next Steps

1. Read [README.md](README.md) for detailed documentation
2. Explore feature files in `src/test/resources/features/`
3. Review page objects in `src/test/java/pageObjects/`
4. Check step definitions in `src/test/java/stepDefinitions/`

## Additional Resources

- [Playwright Docs](https://playwright.dev)
- [Cucumber Docs](https://cucumber.io)
- [Maven Docs](https://maven.apache.org)
- [SauceDemo Website](https://www.saucedemo.com)
