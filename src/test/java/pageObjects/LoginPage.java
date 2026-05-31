package pageObjects;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {
    // Locators
    private static final String USERNAME_FIELD = "input[data-test='username']";
    private static final String PASSWORD_FIELD = "input[data-test='password']";
    private static final String LOGIN_BUTTON = "input[data-test='login-button']";
    private static final String ERROR_MESSAGE = "h3[data-test='error']";

    public LoginPage(Page page) {
        super(page);
    }

    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        navigateTo("https://www.saucedemo.com/");
        waitForPageLoad();
    }

    /**
     * Enter username
     */
    public void enterUsername(String username) {
        fill(USERNAME_FIELD, username);
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        fill(PASSWORD_FIELD, password);
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        click(LOGIN_BUTTON);
    }

    /**
     * Login with credentials
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        try {
            Thread.sleep(2000); // Wait for navigation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get error message
     */
    public String getErrorMessage() {
        waitForElement(ERROR_MESSAGE);
        return getText(ERROR_MESSAGE);
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isVisible(ERROR_MESSAGE);
    }

    /**
     * Check if we're on login page
     */
    public boolean isOnLoginPage() {
        return page.url().contains("saucedemo.com");
    }
}
