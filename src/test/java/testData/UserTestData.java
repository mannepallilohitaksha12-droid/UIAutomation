package testData;

import java.util.ArrayList;
import java.util.List;

public class UserTestData {
    
    /**
     * User data for data-driven tests
     */
    public static class User {
        public String username;
        public String password;
        public String firstName;
        public String lastName;
        public String postalCode;
        public String expectedResult;
        public String description;
        
        public User(String username, String password, String firstName, String lastName, 
                   String postalCode, String expectedResult, String description) {
            this.username = username;
            this.password = password;
            this.firstName = firstName;
            this.lastName = lastName;
            this.postalCode = postalCode;
            this.expectedResult = expectedResult;
            this.description = description;
        }
    }

    /**
     * Valid users for positive testing
     */
    public static List<User> getValidUsers() {
        List<User> validUsers = new ArrayList<>();
        
        validUsers.add(new User(
            "standard_user",
            "secret_sauce",
            "John",
            "Doe",
            "12345",
            "SUCCESS",
            "Standard user with valid credentials"
        ));
        
        validUsers.add(new User(
            "problem_user",
            "secret_sauce",
            "Jane",
            "Smith",
            "54321",
            "SUCCESS",
            "Problem user (visual glitches)"
        ));
        
        validUsers.add(new User(
            "performance_glitch_user",
            "secret_sauce",
            "Bob",
            "Johnson",
            "99999",
            "SUCCESS",
            "Performance glitch user (slow loading)"
        ));
        
        return validUsers;
    }

    /**
     * Invalid users for negative testing
     */
    public static List<User> getInvalidUsers() {
        List<User> invalidUsers = new ArrayList<>();
        
        invalidUsers.add(new User(
            "invalid_user",
            "secret_sauce",
            null,
            null,
            null,
            "ERROR",
            "Non-existent user"
        ));
        
        invalidUsers.add(new User(
            "standard_user",
            "wrong_password",
            null,
            null,
            null,
            "ERROR",
            "Valid username with wrong password"
        ));
        
        invalidUsers.add(new User(
            "locked_out_user",
            "secret_sauce",
            null,
            null,
            null,
            "ERROR",
            "Locked out user account"
        ));
        
        invalidUsers.add(new User(
            "",
            "",
            null,
            null,
            null,
            "ERROR",
            "Empty username and password"
        ));
        
        invalidUsers.add(new User(
            "standard_user",
            "",
            null,
            null,
            null,
            "ERROR",
            "Valid username with empty password"
        ));
        
        invalidUsers.add(new User(
            "",
            "secret_sauce",
            null,
            null,
            null,
            "ERROR",
            "Empty username with valid password"
        ));
        
        return invalidUsers;
    }

    /**
     * Checkout data for validation
     */
    public static class CheckoutData {
        public String firstName;
        public String lastName;
        public String postalCode;
        public String expectedResult;
        public String description;
        
        public CheckoutData(String firstName, String lastName, String postalCode, 
                          String expectedResult, String description) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.postalCode = postalCode;
            this.expectedResult = expectedResult;
            this.description = description;
        }
    }

    /**
     * Valid checkout data
     */
    public static List<CheckoutData> getValidCheckoutData() {
        List<CheckoutData> validCheckouts = new ArrayList<>();
        
        validCheckouts.add(new CheckoutData(
            "John",
            "Doe",
            "12345",
            "SUCCESS",
            "Complete valid checkout"
        ));
        
        validCheckouts.add(new CheckoutData(
            "Jane",
            "Smith",
            "54321",
            "SUCCESS",
            "Valid checkout with different data"
        ));
        
        validCheckouts.add(new CheckoutData(
            "Robert",
            "Johnson",
            "00000",
            "SUCCESS",
            "Valid checkout with zip 00000"
        ));
        
        validCheckouts.add(new CheckoutData(
            "A",
            "B",
            "1",
            "SUCCESS",
            "Minimal but valid data"
        ));
        
        validCheckouts.add(new CheckoutData(
            "Juan",
            "García",
            "28001",
            "SUCCESS",
            "Special characters in name"
        ));
        
        return validCheckouts;
    }

    /**
     * Invalid checkout data
     */
    public static List<CheckoutData> getInvalidCheckoutData() {
        List<CheckoutData> invalidCheckouts = new ArrayList<>();
        
        invalidCheckouts.add(new CheckoutData(
            "",
            "Doe",
            "12345",
            "ERROR",
            "Missing first name"
        ));
        
        invalidCheckouts.add(new CheckoutData(
            "John",
            "",
            "12345",
            "ERROR",
            "Missing last name"
        ));
        
        invalidCheckouts.add(new CheckoutData(
            "John",
            "Doe",
            "",
            "ERROR",
            "Missing postal code"
        ));
        
        invalidCheckouts.add(new CheckoutData(
            "",
            "",
            "",
            "ERROR",
            "All fields empty"
        ));
        
        invalidCheckouts.add(new CheckoutData(
            "   ",
            "   ",
            "   ",
            "ERROR",
            "All fields with spaces only"
        ));
        
        return invalidCheckouts;
    }

    /**
     * Test data for product price validation
     */
    public static class ProductPrice {
        public String productName;
        public double price;
        public String currency;
        
        public ProductPrice(String productName, double price, String currency) {
            this.productName = productName;
            this.price = price;
            this.currency = currency;
        }
    }

    /**
     * Expected product prices
     */
    public static List<ProductPrice> getExpectedProductPrices() {
        List<ProductPrice> prices = new ArrayList<>();
        
        prices.add(new ProductPrice("Sauce Labs Backpack", 29.99, "$"));
        prices.add(new ProductPrice("Sauce Labs Bike Light", 9.99, "$"));
        prices.add(new ProductPrice("Sauce Labs Bolt T-Shirt", 15.99, "$"));
        prices.add(new ProductPrice("Sauce Labs Fleece Jacket", 49.99, "$"));
        prices.add(new ProductPrice("Sauce Labs Onesie", 7.99, "$"));
        prices.add(new ProductPrice("Test.allTheThings() T-Shirt (Red)", 15.99, "$"));
        
        return prices;
    }

    /**
     * SQL Injection test data
     */
    public static List<User> getSqlInjectionTestData() {
        List<User> sqlTests = new ArrayList<>();
        
        sqlTests.add(new User(
            "' OR '1'='1",
            "password",
            null,
            null,
            null,
            "ERROR",
            "SQL Injection - OR statement"
        ));
        
        sqlTests.add(new User(
            "admin'--",
            "anything",
            null,
            null,
            null,
            "ERROR",
            "SQL Injection - Comment bypass"
        ));
        
        sqlTests.add(new User(
            "1' UNION SELECT * --",
            "password",
            null,
            null,
            null,
            "ERROR",
            "SQL Injection - UNION SELECT"
        ));
        
        return sqlTests;
    }

    /**
     * XSS test data
     */
    public static List<User> getXssTestData() {
        List<User> xssTests = new ArrayList<>();
        
        xssTests.add(new User(
            "<script>alert('XSS')</script>",
            "password",
            null,
            null,
            null,
            "ERROR",
            "XSS - Script tag injection"
        ));
        
        xssTests.add(new User(
            "standard_user",
            "<img src=x onerror='alert(1)'>",
            null,
            null,
            null,
            "ERROR",
            "XSS - Image onerror attribute"
        ));
        
        xssTests.add(new User(
            "';alert('XSS');//",
            "password",
            null,
            null,
            null,
            "ERROR",
            "XSS - JavaScript injection"
        ));
        
        return xssTests;
    }

    /**
     * Special characters test data
     */
    public static List<CheckoutData> getSpecialCharactersTestData() {
        List<CheckoutData> specialCharTests = new ArrayList<>();
        
        specialCharTests.add(new CheckoutData(
            "José",
            "García",
            "12345",
            "SUCCESS",
            "Accented characters"
        ));
        
        specialCharTests.add(new CheckoutData(
            "Jean-Pierre",
            "O'Brien",
            "75001",
            "SUCCESS",
            "Hyphen and apostrophe"
        ));
        
        specialCharTests.add(new CheckoutData(
            "李明",
            "王",
            "100000",
            "SUCCESS",
            "Chinese characters"
        ));
        
        return specialCharTests;
    }

    /**
     * Boundary value test data
     */
    public static List<CheckoutData> getBoundaryValueTestData() {
        List<CheckoutData> boundaryTests = new ArrayList<>();
        
        boundaryTests.add(new CheckoutData(
            "A",
            "B",
            "0",
            "SUCCESS",
            "Minimum length - 1 character"
        ));
        
        boundaryTests.add(new CheckoutData(
            "AAAAAAAAAA",
            "BBBBBBBBBB",
            "999999999",
            "SUCCESS",
            "Extended length - 10 characters"
        ));
        
        boundaryTests.add(new CheckoutData(
            "Name" + "X".repeat(100),
            "Surname",
            "12345",
            "SUCCESS",
            "Very long name - 100+ characters"
        ));
        
        return boundaryTests;
    }
}
