package utils;

import com.microsoft.playwright.Page;
import pageObjects.LoginPage;
import pageObjects.InventoryPage;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;

public class ScenarioContext {
    private Page page;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    /**
     * Initialize page objects
     */
    public void initialize(Page page) {
        this.page = page;
        this.loginPage = new LoginPage(page);
        this.inventoryPage = new InventoryPage(page);
        this.cartPage = new CartPage(page);
        this.checkoutPage = new CheckoutPage(page);
    }

    // Getters
    public Page getPage() {
        return page;
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public InventoryPage getInventoryPage() {
        return inventoryPage;
    }

    public CartPage getCartPage() {
        return cartPage;
    }

    public CheckoutPage getCheckoutPage() {
        return checkoutPage;
    }
}
