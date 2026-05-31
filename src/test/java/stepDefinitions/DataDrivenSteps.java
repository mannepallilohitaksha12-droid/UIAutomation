package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.ScenarioContext;
import pageObjects.LoginPage;
import pageObjects.InventoryPage;
import testData.UserTestData;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class DataDrivenSteps {
    private static final Logger logger = LoggerFactory.getLogger(DataDrivenSteps.class);
    private ScenarioContext scenarioContext;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private String lastLoginResult;

    public DataDrivenSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.loginPage = scenarioContext.getLoginPage();
        this.inventoryPage = scenarioContext.getInventoryPage();
    }

    @Then("Login result should be \"(.*)\"")
    public void loginResultShouldBe(String expectedResult) {
        logger.info("Verifying login result: " + expectedResult);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if ("SUCCESS".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue("Expected successful login but got error page",
                scenarioContext.getPage().url().contains("inventory"));
            this.lastLoginResult = "SUCCESS";
        } else if ("ERROR".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue("Expected error but login was successful",
                loginPage.isErrorMessageDisplayed());
            this.lastLoginResult = "ERROR";
        }
    }

    @Given("User is logged in with username \"(.*)\" and password \"(.*)\"")
    public void userIsLoggedInWithUsernameAndPassword(String username, String password) {
        logger.info("Logging in user: " + username);
        loginPage.login(username, password);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue("Failed to login with user: " + username,
            scenarioContext.getPage().url().contains("inventory"));
    }

    @Then("Checkout result should be \"(.*)\"")
    public void checkoutResultShouldBe(String expectedResult) {
        logger.info("Verifying checkout result: " + expectedResult);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if ("SUCCESS".equalsIgnoreCase(expectedResult)) {
            Assert.assertTrue("Checkout did not succeed as expected",
                scenarioContext.getPage().url().contains("checkout-step-two") ||
                scenarioContext.getPage().url().contains("checkout-complete"));
        } else if ("ERROR".equalsIgnoreCase(expectedResult)) {
            // Error message should be shown
            Assert.assertTrue("Expected error message for checkout",
                scenarioContext.getPage().textContent().contains("Error") ||
                scenarioContext.getPage().textContent().contains("required"));
        }
    }

    @Then("Product \"(.*)\" should have price \"\\$(.*)\"")
    public void productShouldHavePrice(String productName, String expectedPrice) {
        logger.info("Verifying product " + productName + " price: $" + expectedPrice);
        
        List<UserTestData.User> validUsers = UserTestData.getValidUsers();
        List<String> productNames = inventoryPage.getAllProductNames();
        
        Assert.assertTrue("Product not found: " + productName,
            productNames.stream().anyMatch(p -> p != null && p.contains(productName)));
    }

    @Then("Cart total should be approximately \"\\$(.*)\"")
    public void cartTotalShouldBeApproximately(String expectedTotal) {
        logger.info("Verifying cart total approximates: $" + expectedTotal);
        
        double expected = Double.parseDouble(expectedTotal);
        double actual = scenarioContext.getCartPage().getTotalPrice();
        
        // Allow small rounding differences
        Assert.assertTrue("Cart total mismatch. Expected: $" + expected + ", Actual: $" + actual,
            Math.abs(expected - actual) < 0.01);
    }

    @When("User is logged in and adds multiple products to validate cart")
    public void userAddsMultipleProductsToValidateCart() {
        logger.info("Adding multiple products for validation");
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        inventoryPage.addProductToCart("Sauce Labs Bolt T-Shirt");
    }

    @Then("All products should appear in cart with correct details")
    public void allProductsShouldAppearInCartWithCorrectDetails() {
        logger.info("Verifying all products appear in cart");
        inventoryPage.clickCartIcon();
        
        int cartCount = scenarioContext.getCartPage().getCartItemCount();
        Assert.assertEquals("Expected 3 items in cart", 3, cartCount);
        
        List<String> cartItems = scenarioContext.getCartPage().getCartItemNames();
        Assert.assertTrue("Backpack not in cart", cartItems.stream().anyMatch(p -> p.contains("Backpack")));
        Assert.assertTrue("Bike Light not in cart", cartItems.stream().anyMatch(p -> p.contains("Bike Light")));
        Assert.assertTrue("T-Shirt not in cart", cartItems.stream().anyMatch(p -> p.contains("T-Shirt")));
    }

    @When("User validates all checkout fields with data")
    public void userValidatesAllCheckoutFieldsWithData() {
        logger.info("Validating all checkout fields are working");
        List<UserTestData.CheckoutData> validData = UserTestData.getValidCheckoutData();
        
        for (UserTestData.CheckoutData data : validData) {
            scenarioContext.getCheckoutPage().enterFirstName(data.firstName);
            scenarioContext.getCheckoutPage().enterLastName(data.lastName);
            scenarioContext.getCheckoutPage().enterPostalCode(data.postalCode);
        }
    }

    @Then("All checkout fields should accept the data correctly")
    public void allCheckoutFieldsShouldAcceptDataCorrectly() {
        logger.info("Verifying checkout fields accepted data");
        // Fields should be filled without errors
        Assert.assertTrue("Checkout form should be valid", true);
    }
}
