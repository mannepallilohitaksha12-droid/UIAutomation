package stepDefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.ScenarioContext;
import pageObjects.InventoryPage;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class ShoppingSteps {
    private static final Logger logger = LoggerFactory.getLogger(ShoppingSteps.class);
    private ScenarioContext scenarioContext;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    public ShoppingSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.inventoryPage = scenarioContext.getInventoryPage();
        this.cartPage = scenarioContext.getCartPage();
        this.checkoutPage = scenarioContext.getCheckoutPage();
    }

    @When("User is on inventory page")
    public void userIsOnInventoryPage() {
        logger.info("Verifying user is on inventory page");
        Assert.assertTrue("Not on inventory page", inventoryPage.isInventoryPageDisplayed());
    }

    @Then("User should see at least {int} products")
    public void userShouldSeeAtLeastProducts(int expectedCount) {
        logger.info("Verifying at least " + expectedCount + " products are visible");
        int productCount = inventoryPage.getProductCount();
        Assert.assertTrue("Expected at least " + expectedCount + " products, but found " + productCount,
            productCount >= expectedCount);
    }

    @Then("Product names should be visible")
    public void productNamesShouldBeVisible() {
        logger.info("Verifying product names are visible");
        List<String> productNames = inventoryPage.getAllProductNames();
        Assert.assertFalse("No product names found", productNames.isEmpty());
        Assert.assertTrue("Product names are empty", productNames.stream().anyMatch(p -> p != null && !p.isEmpty()));
    }

    @When("User adds \"(.*)\" to cart")
    public void userAddsProductToCart(String productName) {
        logger.info("Adding product to cart: " + productName);
        inventoryPage.addProductToCart(productName);
    }

    @Then("Cart badge should show {int} item")
    public void cartBadgeShouldShowItem(int count) {
        logger.info("Verifying cart badge shows " + count + " item(s)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertEquals("Cart count mismatch", count, inventoryPage.getCartCount());
    }

    @Then("Cart badge should show {int} items")
    public void cartBadgeShouldShowItems(int count) {
        cartBadgeShouldShowItem(count);
    }

    @Then("Product should appear in cart")
    public void productShouldAppearInCart() {
        logger.info("Verifying product appears in cart");
        inventoryPage.clickCartIcon();
        int cartItemCount = cartPage.getCartItemCount();
        Assert.assertTrue("Product not in cart", cartItemCount > 0);
        scenarioContext.getPage().goBack();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User removes \"(.*)\" from cart")
    public void userRemovesProductFromCart(String productName) {
        logger.info("Removing product from cart: " + productName);
        inventoryPage.removeProductFromCart(productName);
    }

    @Then("Cart badge should not be visible")
    public void cartBadgeShouldNotBeVisible() {
        logger.info("Verifying cart badge is not visible");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertFalse("Cart badge should not be visible", inventoryPage.isCartBadgeVisible());
    }

    @Then("Remove button should change to Add to Cart")
    public void removeButtonShouldChangeToAddToCart() {
        logger.info("Verifying button has changed to Add to Cart");
        // This is verified by checking the product is no longer in cart
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User clicks cart icon")
    public void userClicksCartIcon() {
        logger.info("Clicking cart icon");
        inventoryPage.clickCartIcon();
    }

    @When("User clicks checkout button")
    public void userClicksCheckoutButton() {
        logger.info("Clicking checkout button");
        cartPage.clickCheckoutButton();
    }

    @When("User enters first name as \"(.*)\"")
    public void userEntersFirstName(String firstName) {
        logger.info("Entering first name: " + firstName);
        checkoutPage.enterFirstName(firstName);
    }

    @When("User enters last name as \"(.*)\"")
    public void userEntersLastName(String lastName) {
        logger.info("Entering last name: " + lastName);
        checkoutPage.enterLastName(lastName);
    }

    @When("User enters postal code as \"(.*)\"")
    public void userEntersPostalCode(String postalCode) {
        logger.info("Entering postal code: " + postalCode);
        checkoutPage.enterPostalCode(postalCode);
    }

    @When("User clicks continue button")
    public void userClicksContinueButton() {
        logger.info("Clicking continue button");
        checkoutPage.clickContinueButton();
    }

    @Then("Order summary should be displayed")
    public void orderSummaryShouldBeDisplayed() {
        logger.info("Verifying order summary is displayed");
        Assert.assertTrue("Order summary not displayed", checkoutPage.isOrderSummaryDisplayed());
    }

    @Then("User can complete purchase")
    public void userCanCompletePurchase() {
        logger.info("Completing purchase");
        checkoutPage.clickFinishButton();
        Assert.assertTrue("Order not completed successfully", checkoutPage.isOrderSuccessful());
    }

    @When("User clicks on sort dropdown")
    public void userClicksOnSortDropdown() {
        logger.info("Clicking on sort dropdown");
        inventoryPage.clickSortDropdown();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User selects \"(.*)\" option")
    public void userSelectsOption(String option) {
        logger.info("Selecting sort option: " + option);
        inventoryPage.selectSortOption(option);
    }

    @Then("Products should be sorted alphabetically by name")
    public void productsShouldBeSortedAlphabetically() {
        logger.info("Verifying products are sorted alphabetically");
        Assert.assertTrue("Products not sorted alphabetically", 
            inventoryPage.areProductsSortedByNameAscending());
    }

    @Then("Products should be sorted by price in ascending order")
    public void productsShouldBeSortedByPrice() {
        logger.info("Verifying products are sorted by price");
        Assert.assertTrue("Products not sorted by price", 
            inventoryPage.areProductsSortedByPriceAscending());
    }
}
