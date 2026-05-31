package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.ScenarioContext;
import pageObjects.LoginPage;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginSteps {
    private static final Logger logger = LoggerFactory.getLogger(LoginSteps.class);
    private ScenarioContext scenarioContext;
    private LoginPage loginPage;

    public LoginSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.loginPage = scenarioContext.getLoginPage();
    }

    @Given("User navigates to SauceDemo website")
    public void userNavigatesToSaucedemoWebsite() {
        logger.info("Navigating to SauceDemo website");
        loginPage.navigateToLoginPage();
        Assert.assertTrue("Failed to navigate to SauceDemo", loginPage.isOnLoginPage());
    }

    @When("User enters username as \"(.*)\"")
    public void userEntersUsername(String username) {
        logger.info("Entering username: " + username);
        loginPage.enterUsername(username);
    }

    @When("User enters password as \"(.*)\"")
    public void userEntersPassword(String password) {
        logger.info("Entering password");
        loginPage.enterPassword(password);
    }

    @When("User clicks login button")
    public void userClicksLoginButton() {
        logger.info("Clicking login button");
        loginPage.clickLoginButton();
    }

    @Then("User should be logged in successfully")
    public void userShouldBeLoggedInSuccessfully() {
        logger.info("Verifying user is logged in");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Check if we're on inventory page
        Assert.assertTrue("User not logged in - not on inventory page", 
            scenarioContext.getPage().url().contains("inventory"));
    }

    @Then("Inventory page should be displayed")
    public void inventoryPageShouldBeDisplayed() {
        logger.info("Verifying inventory page is displayed");
        Assert.assertTrue("Inventory page not displayed", 
            scenarioContext.getInventoryPage().isInventoryPageDisplayed());
    }

    @Then("Error message should be displayed")
    public void errorMessageShouldBeDisplayed() {
        logger.info("Verifying error message is displayed");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue("Error message not displayed", 
            loginPage.isErrorMessageDisplayed());
    }

    @Then("Error message should contain \"(.*)\"")
    public void errorMessageShouldContain(String expectedText) {
        logger.info("Verifying error message contains: " + expectedText);
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertNotNull("Error message is null", errorMsg);
        Assert.assertTrue("Error message does not contain expected text", 
            errorMsg.toLowerCase().contains(expectedText.toLowerCase()));
    }
}
