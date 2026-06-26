package com.automation.listeners;

import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestListener - Implements ITestListener to hook into TestNG lifecycle.
 * Automatically logs pass/fail/skip to ExtentReports and captures screenshots on failure.
 */
public class TestListener implements ITestListener {

    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info(">>> Test Started: " + result.getName());
        ExtentReportManager.getTest().log(Status.INFO, "Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("<<< Test PASSED: " + result.getName());
        ExtentReportManager.getTest().log(Status.PASS, "Test PASSED: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("<<< Test FAILED: " + result.getName());
        logger.error("Failure reason: " + result.getThrowable().getMessage());

        // Capture screenshot on failure
        String base64Screenshot = ScreenshotUtil.captureScreenshotAsBase64();
        if (base64Screenshot != null && !base64Screenshot.isEmpty()) {
            ExtentReportManager.getTest()
                .addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
        }

        ExtentReportManager.getTest().log(Status.FAIL,
            "Test FAILED: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("<<< Test SKIPPED: " + result.getName());
        ExtentReportManager.getTest().log(Status.SKIP, "Test SKIPPED: " + result.getName());
    }
}
