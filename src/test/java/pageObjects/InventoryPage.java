package pageObjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import java.util.List;

public class InventoryPage extends BasePage {
    // Locators
    private static final String INVENTORY_CONTAINER = ".inventory_list";
    private static final String INVENTORY_ITEM = ".inventory_item";
    private static final String PRODUCT_NAME = ".inventory_item_name";
    private static final String PRODUCT_PRICE = ".inventory_item_price";
    private static final String ADD_TO_CART_BUTTON = "button[data-test*='add-to-cart']";
    private static final String REMOVE_BUTTON = "button[data-test*='remove']";
    private static final String CART_ICON = ".shopping_cart_link";
    private static final String CART_BADGE = ".shopping_cart_badge";
    private static final String SORT_DROPDOWN = ".product_sort_container";
    private static final String SORT_OPTIONS = "select[data-test='product_sort_container'] option";

    public InventoryPage(Page page) {
        super(page);
    }

    /**
     * Check if inventory page is displayed
     */
    public boolean isInventoryPageDisplayed() {
        return isVisible(INVENTORY_CONTAINER);
    }

    /**
     * Get count of products on page
     */
    public int getProductCount() {
        return getElementCount(INVENTORY_ITEM);
    }

    /**
     * Get all product names
     */
    public List<String> getAllProductNames() {
        Locator productNames = page.locator(PRODUCT_NAME);
        List<String> names = new java.util.ArrayList<>();
        for (int i = 0; i < productNames.count(); i++) {
            names.add(productNames.nth(i).textContent());
        }
        return names;
    }

    /**
     * Add product to cart by name
     */
    public void addProductToCart(String productName) {
        // Find the product item containing the name
        Locator items = page.locator(INVENTORY_ITEM);
        for (int i = 0; i < items.count(); i++) {
            Locator item = items.nth(i);
            String name = item.locator(PRODUCT_NAME).textContent();
            if (name != null && name.contains(productName)) {
                item.locator(ADD_TO_CART_BUTTON).click();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Remove product from cart by name
     */
    public void removeProductFromCart(String productName) {
        Locator items = page.locator(INVENTORY_ITEM);
        for (int i = 0; i < items.count(); i++) {
            Locator item = items.nth(i);
            String name = item.locator(PRODUCT_NAME).textContent();
            if (name != null && name.contains(productName)) {
                item.locator(REMOVE_BUTTON).click();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }
        throw new RuntimeException("Product not found: " + productName);
    }

    /**
     * Check if product is in cart (button shows Remove)
     */
    public boolean isProductInCart(String productName) {
        Locator items = page.locator(INVENTORY_ITEM);
        for (int i = 0; i < items.count(); i++) {
            Locator item = items.nth(i);
            String name = item.locator(PRODUCT_NAME).textContent();
            if (name != null && name.contains(productName)) {
                try {
                    return item.locator("button[data-test*='remove']").isVisible();
                } catch (Exception e) {
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Get cart count
     */
    public int getCartCount() {
        try {
            if (isVisible(CART_BADGE)) {
                String count = getText(CART_BADGE);
                return Integer.parseInt(count);
            }
        } catch (Exception e) {
            return 0;
        }
        return 0;
    }

    /**
     * Check if cart badge is visible
     */
    public boolean isCartBadgeVisible() {
        return isVisible(CART_BADGE);
    }

    /**
     * Click on cart icon
     */
    public void clickCartIcon() {
        click(CART_ICON);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Click on sort dropdown
     */
    public void clickSortDropdown() {
        click(SORT_DROPDOWN);
    }

    /**
     * Select sort option
     */
    public void selectSortOption(String option) {
        page.selectOption(SORT_DROPDOWN, option);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Verify if products are sorted by name (A to Z)
     */
    public boolean areProductsSortedByNameAscending() {
        List<String> names = getAllProductNames();
        List<String> sortedNames = new java.util.ArrayList<>(names);
        sortedNames.sort(String::compareTo);
        return names.equals(sortedNames);
    }

    /**
     * Get all product prices
     */
    public List<Double> getAllProductPrices() {
        Locator prices = page.locator(PRODUCT_PRICE);
        List<Double> priceList = new java.util.ArrayList<>();
        for (int i = 0; i < prices.count(); i++) {
            String priceText = prices.nth(i).textContent();
            if (priceText != null) {
                String cleanPrice = priceText.replace("$", "");
                priceList.add(Double.parseDouble(cleanPrice));
            }
        }
        return priceList;
    }

    /**
     * Verify if products are sorted by price (low to high)
     */
    public boolean areProductsSortedByPriceAscending() {
        List<Double> prices = getAllProductPrices();
        List<Double> sortedPrices = new java.util.ArrayList<>(prices);
        sortedPrices.sort(Double::compareTo);
        return prices.equals(sortedPrices);
    }
}
