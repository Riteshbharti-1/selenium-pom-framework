package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * CheckoutPage - Page Object for Checkout Step One (customer info) and Step Two (summary).
 * URL: https://www.saucedemo.com/checkout-step-one.html
 */
public class CheckoutPage extends BasePage {

    // ===================== Web Elements (Page Factory) =====================

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(css = ".complete-header")
    private WebElement orderConfirmationHeader;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = ".summary_total_label")
    private WebElement totalAmount;

    // ===================== Page Actions =====================

    public void enterFirstName(String firstName) {
        logger.info("Entering first name: " + firstName);
        type(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        logger.info("Entering last name: " + lastName);
        type(lastNameField, lastName);
    }

    public void enterPostalCode(String postalCode) {
        logger.info("Entering postal code: " + postalCode);
        type(postalCodeField, postalCode);
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public CheckoutPage clickContinue() {
        logger.info("Clicking Continue button.");
        click(continueButton);
        return this;
    }

    public CheckoutPage clickFinish() {
        logger.info("Clicking Finish button.");
        click(finishButton);
        return this;
    }

    public boolean isOrderConfirmed() {
        return isDisplayed(orderConfirmationHeader);
    }

    public String getOrderConfirmationText() {
        return getText(orderConfirmationHeader);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorText() {
        return getText(errorMessage);
    }

    public String getTotalAmount() {
        return getText(totalAmount);
    }
}
