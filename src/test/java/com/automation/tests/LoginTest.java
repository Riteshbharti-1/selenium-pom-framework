package com.automation.tests;

import com.automation.pages.ProductsPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest - TestNG tests for Login functionality.
 * Covers: Valid login, invalid login, empty fields, logout.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials", priority = 1)
    public void testValidLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Valid Login");

        ProductsPage productsPage = loginPage.login(
            config.getValidUsername(),
            config.getValidPassword()
        );

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "After Login"
        );

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
            "Products page should be displayed after successful login.");

        ExtentReportManager.getTest().log(Status.PASS, "Valid login successful. Products page loaded.");
    }

    @Test(description = "Verify login fails with invalid credentials", priority = 2)
    public void testInvalidLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Invalid Login");

        loginPage.loginWithInvalidCredentials(
            config.getInvalidUsername(),
            config.getInvalidPassword()
        );

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Invalid Login Error"
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed for invalid credentials.");

        String errorText = loginPage.getErrorMessageText();
        Assert.assertTrue(errorText.contains("Username and password do not match"),
            "Error message text should indicate invalid credentials.");

        ExtentReportManager.getTest().log(Status.PASS, "Error message displayed correctly: " + errorText);
    }

    @Test(description = "Verify login fails when username is empty", priority = 3)
    public void testEmptyUsername() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty Username");

        loginPage.loginWithInvalidCredentials("", config.getValidPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should appear when username is empty.");

        Assert.assertTrue(loginPage.getErrorMessageText().contains("Username is required"),
            "Error should say 'Username is required'.");

        ExtentReportManager.getTest().log(Status.PASS, "Empty username validation passed.");
    }

    @Test(description = "Verify login fails when password is empty", priority = 4)
    public void testEmptyPassword() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty Password");

        loginPage.loginWithInvalidCredentials(config.getValidUsername(), "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should appear when password is empty.");

        Assert.assertTrue(loginPage.getErrorMessageText().contains("Password is required"),
            "Error should say 'Password is required'.");

        ExtentReportManager.getTest().log(Status.PASS, "Empty password validation passed.");
    }

    @Test(description = "Verify user can logout successfully", priority = 5)
    public void testLogout() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Logout");

        ProductsPage productsPage = loginPage.login(
            config.getValidUsername(),
            config.getValidPassword()
        );

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
            "Should be on Products page before logout.");

        LoginPage loginPageAfterLogout = productsPage.logout();

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "After Logout"
        );

        Assert.assertTrue(loginPageAfterLogout.isLoginPageDisplayed(),
            "Login page should be displayed after logout.");

        ExtentReportManager.getTest().log(Status.PASS, "Logout successful. Redirected to login page.");
    }
}
