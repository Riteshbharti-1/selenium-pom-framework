package com.automation.tests;

import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.ProductsPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.automation.utils.WaitUtil;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    private void doLoginAndAddProduct() {
        // Login
        ProductsPage productsPage = loginPage.login(
            config.getValidUsername(),
            config.getValidPassword()
        );

        // Wait for products page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector("button[id^='add-to-cart']")
        ));

        // Click Add to Cart
        WebElement addBtn = driver.findElement(By.cssSelector("button[id^='add-to-cart']"));
        addBtn.click();

        // Wait for cart badge to appear (confirms product was added)
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".shopping_cart_badge")
        ));

        logger.info("Product added. Badge: " +
            driver.findElement(By.cssSelector(".shopping_cart_badge")).getText());

        // Go directly to cart page URL
        driver.get("https://www.saucedemo.com/cart.html");

        // Wait for cart item to appear
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.cssSelector(".cart_item")
        ));
    }

    @Test(description = "Verify successful end-to-end checkout", priority = 1)
    public void testSuccessfulCheckout() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: End-to-End Checkout");

        doLoginAndAddProduct();

        CartPage cartPage = new CartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        WaitUtil.waitForSeconds(1);

        checkoutPage.fillCheckoutInformation("Rahul", "Sharma", "440001");
        checkoutPage.clickContinue();
        WaitUtil.waitForSeconds(1);

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Checkout Summary"
        );

        checkoutPage.clickFinish();
        WaitUtil.waitForSeconds(2);

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Order Confirmation"
        );

        Assert.assertTrue(checkoutPage.isOrderConfirmed(),
            "Order confirmation should be displayed.");

        ExtentReportManager.getTest().log(Status.PASS, "Checkout completed successfully.");
    }

    @Test(description = "Verify checkout fails when first name is empty", priority = 2)
    public void testCheckoutWithEmptyFirstName() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty First Name");

        doLoginAndAddProduct();

        CartPage cartPage = new CartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        WaitUtil.waitForSeconds(1);

        checkoutPage.fillCheckoutInformation("", "Sharma", "440001");
        checkoutPage.clickContinue();
        WaitUtil.waitForSeconds(1);

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error should appear when first name is empty.");

        ExtentReportManager.getTest().log(Status.PASS,
            "Validation passed: " + checkoutPage.getErrorText());
    }

    @Test(description = "Verify checkout fails when postal code is empty", priority = 3)
    public void testCheckoutWithEmptyPostalCode() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Empty Postal Code");

        doLoginAndAddProduct();

        CartPage cartPage = new CartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        WaitUtil.waitForSeconds(1);

        checkoutPage.fillCheckoutInformation("Rahul", "Sharma", "");
        checkoutPage.clickContinue();
        WaitUtil.waitForSeconds(1);

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
            "Error should appear when postal code is empty.");

        ExtentReportManager.getTest().log(Status.PASS, "Validation passed.");
    }

    @Test(description = "Verify item can be removed from cart", priority = 4)
    public void testRemoveItemFromCart() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Remove Item from Cart");

        doLoginAndAddProduct();

        CartPage cartPage = new CartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item.");

        cartPage.removeItemFromCart(0);
        WaitUtil.waitForSeconds(1);

        Assert.assertEquals(cartPage.getCartItemCount(), 0,
            "Cart should be empty after removing.");

        ExtentReportManager.getTest().log(Status.PASS, "Item removed successfully.");
    }
}