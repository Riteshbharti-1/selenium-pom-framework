package com.automation.pages;

import com.automation.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage {

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("cart");
    }

    public int getCartItemCount() {
        WaitUtil.waitForSeconds(1);
        List<WebElement> items = driver.findElements(By.cssSelector(".cart_item"));
        logger.info("Cart items found: " + items.size());
        return items.size();
    }

    public void removeItemFromCart(int index) {
        logger.info("Removing item at index: " + index);
        WaitUtil.waitForSeconds(1);
        List<WebElement> removeButtons = driver.findElements(
            By.cssSelector("button[id^='remove']")
        );
        logger.info("Remove buttons found: " + removeButtons.size());
        jsClick(removeButtons.get(index));
        WaitUtil.waitForSeconds(2);
        logger.info("Cart items after remove: " +
            driver.findElements(By.cssSelector(".cart_item")).size());
    }

    public CheckoutPage proceedToCheckout() {
        logger.info("Clicking checkout via JS.");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement checkoutBtn = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("checkout"))
        );
        jsClick(checkoutBtn);
        WaitUtil.waitForSeconds(3);
        logger.info("URL after checkout click: " + driver.getCurrentUrl());
        return new CheckoutPage();
    }

    public ProductsPage continueShopping() {
        WebElement btn = driver.findElement(By.id("continue-shopping"));
        jsClick(btn);
        return new ProductsPage();
    }
}