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

public class E2ETestSteps {
    private static final Logger logger = LoggerFactory.getLogger(E2ETestSteps.class);
    private ScenarioContext scenarioContext;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    public E2ETestSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.inventoryPage = scenarioContext.getInventoryPage();
        this.cartPage = scenarioContext.getCartPage();
        this.checkoutPage = scenarioContext.getCheckoutPage();
    }

    @Then("Order confirmation should be displayed")
    public void orderConfirmationShouldBeDisplayed() {
        logger.info("Verifying order confirmation is displayed");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue("Order confirmation page should be displayed",
            scenarioContext.getPage().url().contains("checkout-complete"));
    }

    @Then("Success message should contain \"(.*)\"")
    public void successMessageShouldContain(String expectedText) {
        logger.info("Verifying success message contains: " + expectedText);
        String pageContent = scenarioContext.getPage().textContent();
        Assert.assertTrue("Success message should contain: " + expectedText,
            pageContent.toLowerCase().contains(expectedText.toLowerCase()));
    }

    @Then("Order should be successful")
    public void orderShouldBeSuccessful() {
        logger.info("Verifying order was successful");
        Assert.assertTrue("Order completion page should be displayed",
            scenarioContext.getPage().url().contains("checkout-complete"));
        Assert.assertTrue("Success message should be visible",
            checkoutPage.isOrderSuccessful());
    }

    @Then("Cart item count should be {int}")
    public void cartItemCountShouldBe(int expectedCount) {
        logger.info("Verifying cart item count: " + expectedCount);
        int actualCount = cartPage.getCartItemCount();
        Assert.assertEquals("Cart item count mismatch", expectedCount, actualCount);
    }

    @When("User clicks continue shopping button")
    public void userClicksContinueShoppingButton() {
        logger.info("Clicking continue shopping button");
        cartPage.clickContinueShoppingButton();
    }

    @When("User adds first visible product to cart")
    public void userAddsFirstVisibleProductToCart() {
        logger.info("Adding first visible product to cart");
        // Get the first product name and add it
        int productCount = inventoryPage.getProductCount();
        Assert.assertTrue("At least one product should be visible", productCount > 0);
        
        java.util.List<String> productNames = inventoryPage.getAllProductNames();
        if (productNames.size() > 0 && productNames.get(0) != null) {
            inventoryPage.addProductToCart(productNames.get(0));
        }
    }

    @When("User adds third visible product to cart")
    public void userAddsThirdVisibleProductToCart() {
        logger.info("Adding third visible product to cart");
        java.util.List<String> productNames = inventoryPage.getAllProductNames();
        Assert.assertTrue("At least 3 products should be visible", productNames.size() >= 3);
        
        if (productNames.get(2) != null) {
            inventoryPage.addProductToCart(productNames.get(2));
        }
    }

    @When("User goes back to cart")
    public void userGoesBackToCart() {
        logger.info("Going back to cart");
        scenarioContext.getPage().goBack();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User returns to checkout")
    public void userReturnsToCheckout() {
        logger.info("Returning to checkout");
        scenarioContext.getPage().navigate("https://www.saucedemo.com/checkout-step-one.html");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("Cart total should be visible")
    public void cartTotalShouldBeVisible() {
        logger.info("Verifying cart total is visible");
        String pageContent = scenarioContext.getPage().textContent();
        Assert.assertTrue("Total price should be visible on cart",
            pageContent.contains("Total:") || pageContent.toLowerCase().contains("total"));
    }

    @Then("Products should be sorted by price in descending order")
    public void productsShouldBeSortedByPriceDescending() {
        logger.info("Verifying products are sorted by price descending");
        java.util.List<Double> prices = inventoryPage.getAllProductPrices();
        java.util.List<Double> sortedPrices = new java.util.ArrayList<>(prices);
        sortedPrices.sort((a, b) -> b.compareTo(a));
        Assert.assertEquals("Products should be sorted by price descending", prices, sortedPrices);
    }
}
