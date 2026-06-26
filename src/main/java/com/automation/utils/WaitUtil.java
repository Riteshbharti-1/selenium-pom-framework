package com.automation.utils;

import com.automation.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtil - Centralized explicit wait utility methods.
 */
public class WaitUtil {

    private static final Logger logger = LogManager.getLogger(WaitUtil.class);
    private static final int TIMEOUT = ConfigReader.getInstance().getExplicitWait();

    private WaitUtil() {}

    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(TIMEOUT));
    }

    public static WebElement waitForElementVisible(WebElement element) {
        logger.info("Waiting for element to be visible...");
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForElementClickable(WebElement element) {
        logger.info("Waiting for element to be clickable...");
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    public static boolean waitForElementInvisible(WebElement element) {
        logger.info("Waiting for element to be invisible...");
        return getWait().until(ExpectedConditions.invisibilityOf(element));
    }

    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Thread sleep interrupted.");
        }
    }
}
