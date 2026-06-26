package com.automation.tests;

import com.automation.config.ConfigReader;
import com.automation.pages.LoginPage;
import com.automation.utils.DriverManager;
import com.automation.utils.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

/**
 * BaseTest - Parent class for all Test classes.
 * Handles: Browser launch, navigation, ExtentReports setup, and teardown.
 */
public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();
    protected LoginPage loginPage;

    @BeforeSuite(alwaysRun = true)
    public void setupSuite() {
        logger.info("========== Test Suite Started ==========");
        ExtentReportManager.getExtentReports(); // Initialize report
    }

    @BeforeMethod(alwaysRun = true)
    public void setup(Method method) {
        logger.info("---------- Starting Test: " + method.getName() + " ----------");

        // Create ExtentTest for this test method
        ExtentReportManager.setTest(
            ExtentReportManager.getExtentReports().createTest(method.getName())
        );

        // Launch browser and navigate
        DriverManager.initDriver();
        DriverManager.getDriver().get(config.getBaseUrl());
        logger.info("Navigated to: " + config.getBaseUrl());

        loginPage = new LoginPage();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(Method method) {
        logger.info("---------- Ending Test: " + method.getName() + " ----------");
        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void teardownSuite() {
        ExtentReportManager.flush();
        logger.info("========== Test Suite Completed. Report generated. ==========");
    }
}
