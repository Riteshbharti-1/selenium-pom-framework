package com.automation.tests;

import com.automation.config.ConfigReader;
import com.automation.pages.LoginPage;
import com.automation.utils.DriverManager;
import com.automation.utils.ExtentReportManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();
    protected LoginPage loginPage;
    protected WebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void setupSuite() {
        logger.info("========== Test Suite Started ==========");
        ExtentReportManager.getExtentReports();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup(Method method) {
        logger.info("---------- Starting Test: " + method.getName() + " ----------");

        ExtentReportManager.setTest(
            ExtentReportManager.getExtentReports().createTest(method.getName())
        );

        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        driver.get(config.getBaseUrl());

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
        logger.info("========== Suite Completed ==========");
    }
}