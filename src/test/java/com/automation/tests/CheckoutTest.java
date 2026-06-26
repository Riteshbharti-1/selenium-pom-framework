package com.automation.tests;

import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.ProductsPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CheckoutTest - End-to-End TestNG tests for Checkout flow.
 * Covers: Complete checkout, missing fields validation.
 */
public class CheckoutTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true)
    public void loginAndAddProduct() {
        productsPage = loginPage.login(
            config.getValidUsername(),
            config.getValidPassword()
        );
        productsPage.addFirstProductToCart();
    }

    @Test(description = "Verify successful end-to-end checkout flow", priority = 1)
    public void testSuccessfulCheckout() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: End-to-End Checkout");

        // Step 1: Go to cart
        CartPage cartPage = productsPage.goToCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be visible.");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        ExtentReportManager.getTest().log(Status.INFO, "Cart verified with 1 item.");

        // Step 2: Proceed to checkout info
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillCheckoutInformation("Rahul", "Sharma", "440001");
        checkoutPage.clickContinue();

        ExtentReportManager.getTest().log(Status.INFO, "Checkout info filled and continued.");
        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Checkout Summary"
        );

        // Step 3: Finish order
        checkoutPage.clickFinish();

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Order Confirmation"
        );

        // Step 4: Verify confirmation
        Assert.assertTrue(checkoutPage.isOrderConfirmed(),
            "Order confirmation message should be displayed.");
        Assert.assertTrue(checkoutPage.getOrderConfirmationText().contains("Thank you"),
            "Confirmation text should contain 'Thank you'.");

        ExtentReportManager.getTest().log(Status.PASS, "End-to-End Checkout completed successfully.");
    }

    @Test(description = "Verify checkout fails when first name is empty", priority = 2)
    public void testCheckoutWithEmptyFirstName() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Checkout - Empty First Name");

        CartPage cartPage = productsPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        checkoutPage.fillCheckoutInformation("", "Sharma", "440001");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error message should be shown when first name is empty.");
        Assert.assertTrue(checkoutPage.getErrorText().contains("First Name is required"),
            "Error should say 'First Name is required'.");

        ExtentReportManager.getTest().log(Status.PASS, "Validation passed for empty first name.");
    }

    @Test(description = "Verify checkout fails when postal code is empty", priority = 3)
    public void testCheckoutWithEmptyPostalCode() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Checkout - Empty Postal Code");

        CartPage cartPage = productsPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        checkoutPage.fillCheckoutInformation("Rahul", "Sharma", "");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error message should be shown when postal code is empty.");

        ExtentReportManager.getTest().log(Status.PASS, "Validation passed for empty postal code.");
    }

    @Test(description = "Verify item can be removed from cart before checkout", priority = 4)
    public void testRemoveItemFromCart() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Remove Item from Cart");

        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        cartPage.removeItemFromCart(0);

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
            "Cart should be empty after removing the item.");

        ExtentReportManager.getTest().log(Status.PASS, "Item removed from cart successfully.");
    }
}
