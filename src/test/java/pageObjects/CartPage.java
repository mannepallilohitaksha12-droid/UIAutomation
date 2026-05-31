package pageObjects;

import com.microsoft.playwright.Page;

public class CartPage extends BasePage {
    // Locators
    private static final String CART_ITEM = ".cart_item";
    private static final String CART_ITEM_NAME = ".inventory_item_name";
    private static final String CART_ITEM_PRICE = ".inventory_item_price";
    private static final String REMOVE_BUTTON = "button[data-test*='remove']";
    private static final String CHECKOUT_BUTTON = "button[data-test='checkout']";
    private static final String CONTINUE_SHOPPING_BUTTON = "button[data-test='continue-shopping']";
    private static final String CART_QUANTITY = ".cart_quantity";

    public CartPage(Page page) {
        super(page);
    }

    /**
     * Get count of items in cart
     */
    public int getCartItemCount() {
        return getElementCount(CART_ITEM);
    }

    /**
     * Get cart item names
     */
    public java.util.List<String> getCartItemNames() {
        java.util.List<String> names = new java.util.ArrayList<>();
        for (int i = 0; i < getElementCount(CART_ITEM); i++) {
            names.add(page.locator(CART_ITEM).nth(i).locator(CART_ITEM_NAME).textContent());
        }
        return names;
    }

    /**
     * Check if product is in cart
     */
    public boolean isProductInCart(String productName) {
        for (int i = 0; i < getElementCount(CART_ITEM); i++) {
            String name = page.locator(CART_ITEM).nth(i).locator(CART_ITEM_NAME).textContent();
            if (name != null && name.contains(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Remove item from cart
     */
    public void removeItemFromCart(String productName) {
        for (int i = 0; i < getElementCount(CART_ITEM); i++) {
            String name = page.locator(CART_ITEM).nth(i).locator(CART_ITEM_NAME).textContent();
            if (name != null && name.contains(productName)) {
                page.locator(CART_ITEM).nth(i).locator(REMOVE_BUTTON).click();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }
    }

    /**
     * Click checkout button
     */
    public void clickCheckoutButton() {
        click(CHECKOUT_BUTTON);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Click continue shopping button
     */
    public void clickContinueShoppingButton() {
        click(CONTINUE_SHOPPING_BUTTON);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get total price of items in cart
     */
    public double getTotalPrice() {
        double total = 0;
        for (int i = 0; i < getElementCount(CART_ITEM); i++) {
            String priceText = page.locator(CART_ITEM).nth(i).locator(CART_ITEM_PRICE).textContent();
            if (priceText != null) {
                String cleanPrice = priceText.replace("$", "");
                total += Double.parseDouble(cleanPrice);
            }
        }
        return total;
    }
}
