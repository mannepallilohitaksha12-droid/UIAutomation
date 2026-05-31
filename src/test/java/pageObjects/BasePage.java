package pageObjects;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    /**
     * Navigate to a specific URL
     */
    public void navigateTo(String url) {
        page.navigate(url);
    }

    /**
     * Get the current page title
     */
    public String getPageTitle() {
        return page.title();
    }

    /**
     * Fill text in an element
     */
    public void fill(String selector, String text) {
        page.fill(selector, text);
    }

    /**
     * Click an element
     */
    public void click(String selector) {
        page.click(selector);
    }

    /**
     * Get text from an element
     */
    public String getText(String selector) {
        return page.textContent(selector);
    }

    /**
     * Check if element is visible
     */
    public boolean isVisible(String selector) {
        try {
            return page.locator(selector).isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for element to be visible
     */
    public void waitForElement(String selector) {
        page.waitForSelector(selector);
    }

    /**
     * Get count of elements matching selector
     */
    public int getElementCount(String selector) {
        return page.locator(selector).count();
    }

    /**
     * Wait for page to load
     */
    public void waitForPageLoad() {
        page.waitForLoadState();
    }

    /**
     * Get Locator for an element
     */
    public Locator getLocator(String selector) {
        return page.locator(selector);
    }

    /**
     * Take screenshot
     */
    public void takeScreenshot(String fileName) {
        page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/" + fileName + ".png")));
    }
}
