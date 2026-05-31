package utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserFactory {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    /**
     * Initialize browser
     */
    public static Page initializeBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new Browser.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        page.setViewportSize(1280, 720);
        return page;
    }

    /**
     * Get browser instance
     */
    public static Browser getBrowser() {
        return browser;
    }

    /**
     * Get browser context
     */
    public static BrowserContext getBrowserContext() {
        return context;
    }

    /**
     * Get page instance
     */
    public static Page getPage() {
        return page;
    }

    /**
     * Close browser
     */
    public static void closeBrowser() {
        if (page != null) {
            page.close();
        }
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
