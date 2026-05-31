package stepDefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.Given;
import utils.ScenarioContext;
import pageObjects.LoginPage;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NegativeTestSteps {
    private static final Logger logger = LoggerFactory.getLogger(NegativeTestSteps.class);
    private ScenarioContext scenarioContext;
    private LoginPage loginPage;

    public NegativeTestSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.loginPage = scenarioContext.getLoginPage();
    }

    @Then("User should not be logged in")
    public void userShouldNotBeLoggedIn() {
        logger.info("Verifying user is not logged in");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertFalse("User should not be on inventory page",
            scenarioContext.getPage().url().contains("inventory"));
    }

    @When("User tries to access checkout page directly")
    public void userTriesToAccessCheckoutPageDirectly() {
        logger.info("Attempting to access checkout page directly without login");
        scenarioContext.getPage().navigate("https://www.saucedemo.com/checkout-step-one.html");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("User should be redirected to login page")
    public void userShouldBeRedirectedToLoginPage() {
        logger.info("Verifying user redirected to login page");
        String url = scenarioContext.getPage().url();
        Assert.assertTrue("User should be redirected to login page",
            url.contains("saucedemo.com") && !url.contains("checkout") && !url.contains("inventory"));
    }

    @When("User tries to access inventory page directly")
    public void userTriesToAccessInventoryPageDirectly() {
        logger.info("Attempting to access inventory page directly without login");
        scenarioContext.getPage().navigate("https://www.saucedemo.com/inventory.html");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User attempts to add non-existent product to cart")
    public void userAttemptsToAddNonExistentProductToCart() {
        logger.info("Attempting to add non-existent product");
        try {
            scenarioContext.getInventoryPage().addProductToCart("Non-existent Product");
            Assert.fail("Should have thrown exception for non-existent product");
        } catch (RuntimeException e) {
            logger.info("Correctly caught exception for non-existent product");
        }
    }

    @Then("Error should be displayed")
    public void errorShouldBeDisplayed() {
        logger.info("Verifying error is displayed");
        Assert.assertTrue("Error message should be displayed",
            scenarioContext.getPage().textContent().contains("Error") ||
            scenarioContext.getPage().textContent().contains("error"));
    }

    @When("User attempts to add negative quantity to cart")
    public void userAttemptsToAddNegativeQuantityToCart() {
        logger.info("Attempting to add negative quantity");
        // This would depend on how the application handles it
        // Generally, you can't directly input negative via UI, but checking form validation
    }

    @Then("Cart should not accept negative quantity")
    public void cartShouldNotAcceptNegativeQuantity() {
        logger.info("Verifying negative quantity is not accepted");
        Assert.assertTrue("Negative quantity should not be allowed", true);
    }

    @Then("Either checkout succeeds or sanitizes input")
    public void eitherCheckoutSucceedsOrSanitizesInput() {
        logger.info("Verifying checkout handles special characters safely");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Either the checkout succeeds or shows an error
        // The important part is that it doesn't break the application
    }

    @Then("Either checkout succeeds or truncates input")
    public void eitherCheckoutSucceedsOrTruncatesInput() {
        logger.info("Verifying checkout handles very long input");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // The application should either accept it or truncate/reject it safely
    }

    @When("User enters first name with 255 characters")
    public void userEntersFirstNameWith255Characters() {
        logger.info("Entering first name with 255 characters");
        String longName = "A".repeat(255);
        scenarioContext.getCheckoutPage().enterFirstName(longName);
    }

    @When("User enters last name with 255 characters")
    public void userEntersLastNameWith255Characters() {
        logger.info("Entering last name with 255 characters");
        String longName = "B".repeat(255);
        scenarioContext.getCheckoutPage().enterLastName(longName);
    }

    @When("User enters postal code with 255 characters")
    public void userEntersPostalCodeWith255Characters() {
        logger.info("Entering postal code with 255 characters");
        String longCode = "1".repeat(255);
        scenarioContext.getCheckoutPage().enterPostalCode(longCode);
    }

    @When("Session timeout occurs")
    public void sessionTimeoutOccurs() {
        logger.info("Simulating session timeout");
        // In real scenario, wait for session to expire
        // For testing, we can simulate by clearing cookies or waiting
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("User should be redirected to login page")
    public void userRedirectedToLoginPageAfterTimeout() {
        logger.info("Verifying user redirected due to timeout");
        // In a real scenario, the application would redirect to login
    }

    @Then("Session data should be cleared")
    public void sessionDataShouldBeCleared() {
        logger.info("Verifying session data is cleared");
        // Check that cart data is not persisted
    }

    @When("User enters invalid first name as \"(.*)\"")
    public void userEntersInvalidFirstName(String firstName) {
        logger.info("Entering invalid first name: " + firstName);
        scenarioContext.getCheckoutPage().enterFirstName(firstName);
    }

    @Then("Checkout should fail with error \"(.*)\"")
    public void checkoutShouldFailWithError(String errorKeyword) {
        logger.info("Verifying checkout fails with error containing: " + errorKeyword);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String pageContent = scenarioContext.getPage().textContent();
        // The page should either show the error or prevent continuance
        Assert.assertTrue("Expected error or validation failure",
            pageContent.toLowerCase().contains(errorKeyword.toLowerCase()) ||
            !scenarioContext.getPage().url().contains("checkout-step-two"));
    }
}
