package com.automation.pages;

import com.automation.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends BasePage {

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement fnField = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("first-name"))
        );
        fnField.clear();
        fnField.sendKeys(firstName);

        WebElement lnField = driver.findElement(By.id("last-name"));
        lnField.clear();
        lnField.sendKeys(lastName);

        WebElement pcField = driver.findElement(By.id("postal-code"));
        pcField.clear();
        pcField.sendKeys(postalCode);

        logger.info("Filled: '" + firstName + "' '" + lastName + "' '" + postalCode + "'");
    }

    public void clickContinue() {
        logger.info("Clicking Continue via JS.");
        WebElement btn = driver.findElement(By.id("continue"));
        jsClick(btn);
        WaitUtil.waitForSeconds(1);
    }

    public void clickFinish() {
    logger.info("Clicking Finish via JS.");
    WaitUtil.waitForSeconds(3);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    WebElement btn = wait.until(
        ExpectedConditions.presenceOfElementLocated(By.id("finish"))
    );
    jsClick(btn);
    WaitUtil.waitForSeconds(2);
}

    public boolean isOrderConfirmed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement header = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".complete-header"))
            );
            String text = header.getText();
            logger.info("Confirmation text: " + text);
            return text.toLowerCase().contains("thank you");
        } catch (Exception e) {
            logger.error("Confirmation not found: " + e.getMessage());
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("[data-test='error']")
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        try {
            return driver.findElement(By.cssSelector("[data-test='error']")).getText();
        } catch (Exception e) {
            return "";
        }
    }
}