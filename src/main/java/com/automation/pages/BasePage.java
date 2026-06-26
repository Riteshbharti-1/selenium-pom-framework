package com.automation.pages;

import com.automation.utils.DriverManager;
import com.automation.utils.WaitUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/**
 * BasePage - Parent class for all Page Object classes.
 * Initializes PageFactory and provides reusable action methods.
 */
public class BasePage {

    protected WebDriver driver;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    public BasePage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        WaitUtil.waitForElementClickable(element);
        logger.info("Clicking on element: " + element);
        element.click();
    }

    protected void type(WebElement element, String text) {
        WaitUtil.waitForElementVisible(element);
        logger.info("Typing '" + text + "' into element.");
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        WaitUtil.waitForElementVisible(element);
        return element.getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
