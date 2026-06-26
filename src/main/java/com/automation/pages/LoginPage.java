package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage - Page Object for the SauceDemo Login page.
 * Uses @FindBy (Page Factory) to locate elements.
 * URL: https://www.saucedemo.com
 */
public class LoginPage extends BasePage {

    // ===================== Web Elements (Page Factory) =====================

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = ".login_logo")
    private WebElement loginLogo;

    // ===================== Page Actions =====================

    public void enterUsername(String username) {
        logger.info("Entering username: " + username);
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        logger.info("Entering password.");
        type(passwordField, password);
    }

    public ProductsPage clickLoginButton() {
        logger.info("Clicking Login button.");
        click(loginButton);
        return new ProductsPage();
    }

    /**
     * Full login action combining all steps.
     */
    public ProductsPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLoginButton();
    }

    public void loginWithInvalidCredentials(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        click(loginButton);
    }

    // ===================== Assertions / Validations =====================

    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginLogo);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        return getText(errorMessage);
    }
}
