package pageObjects;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {
    // Locators
    private static final String FIRST_NAME_FIELD = "input[data-test='firstName']";
    private static final String LAST_NAME_FIELD = "input[data-test='lastName']";
    private static final String POSTAL_CODE_FIELD = "input[data-test='postalCode']";
    private static final String CONTINUE_BUTTON = "input[data-test='continue']";
    private static final String FINISH_BUTTON = "button[data-test='finish']";
    private static final String CANCEL_BUTTON = "button[data-test='cancel']";
    private static final String ORDER_SUMMARY = ".summary_info";
    private static final String SUCCESS_MESSAGE = ".complete-header";

    public CheckoutPage(Page page) {
        super(page);
    }

    /**
     * Enter first name
     */
    public void enterFirstName(String firstName) {
        fill(FIRST_NAME_FIELD, firstName);
    }

    /**
     * Enter last name
     */
    public void enterLastName(String lastName) {
        fill(LAST_NAME_FIELD, lastName);
    }

    /**
     * Enter postal code
     */
    public void enterPostalCode(String postalCode) {
        fill(POSTAL_CODE_FIELD, postalCode);
    }

    /**
     * Click continue button
     */
    public void clickContinueButton() {
        click(CONTINUE_BUTTON);
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Click finish button to complete order
     */
    public void clickFinishButton() {
        click(FINISH_BUTTON);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Click cancel button
     */
    public void clickCancelButton() {
        click(CANCEL_BUTTON);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Enter checkout information
     */
    public void enterCheckoutInfo(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    /**
     * Check if order summary is displayed
     */
    public boolean isOrderSummaryDisplayed() {
        return isVisible(ORDER_SUMMARY);
    }

    /**
     * Check if order is successful
     */
    public boolean isOrderSuccessful() {
        try {
            waitForElement(SUCCESS_MESSAGE);
            return isVisible(SUCCESS_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get success message
     */
    public String getSuccessMessage() {
        return getText(SUCCESS_MESSAGE);
    }
}
