package com.automation.tests;

import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.WaitUtil;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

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

        ExtentReportManager.getTest().log(Status.PASS, "Valid login successful.");
    }

    @Test(description = "Verify login fails with invalid credentials", priority = 2)
    public void testInvalidLogin() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Invalid Login");

        loginPage.loginWithInvalidCredentials(
            config.getInvalidUsername(),
            config.getInvalidPassword()
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should be displayed for invalid credentials.");

        String errorText = loginPage.getErrorMessageText();
        Assert.assertTrue(errorText.contains("do not match"),
            "Error message should indicate invalid credentials.");

        ExtentReportManager.getTest().log(Status.PASS, "Error displayed: " + errorText);
    }

    @Test(description = "Verify login fails when username is empty", priority = 3)
    public void testEmptyUsername() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty Username");

        loginPage.loginWithInvalidCredentials("", config.getValidPassword());

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should appear when username is empty.");

        String errorText = loginPage.getErrorMessageText();
        Assert.assertTrue(errorText.contains("Username is required") || errorText.contains("required"),
            "Error should mention username required. Actual: " + errorText);

        ExtentReportManager.getTest().log(Status.PASS, "Empty username validation passed.");
    }

    @Test(description = "Verify login fails when password is empty", priority = 4)
    public void testEmptyPassword() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty Password");

        loginPage.loginWithInvalidCredentials(config.getValidUsername(), "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message should appear when password is empty.");

        String errorText = loginPage.getErrorMessageText();
        Assert.assertTrue(errorText.contains("Password is required") || errorText.contains("required"),
            "Error should mention password required. Actual: " + errorText);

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

        productsPage.logout();
        WaitUtil.waitForSeconds(2);

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "After Logout"
        );

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saucedemo.com"),
            "Should be redirected to login page after logout.");

        ExtentReportManager.getTest().log(Status.PASS, "Logout successful. URL: " + currentUrl);
    }
}