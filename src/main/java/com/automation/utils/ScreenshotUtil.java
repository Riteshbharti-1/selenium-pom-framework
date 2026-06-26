package com.automation.utils;

import com.automation.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtil - Captures screenshots and saves them with a timestamped name.
 */
public class ScreenshotUtil {

    private static final Logger logger = LogManager.getLogger(ScreenshotUtil.class);
    private static final ConfigReader config = ConfigReader.getInstance();

    private ScreenshotUtil() {}

    /**
     * Captures a screenshot and saves it to the configured path.
     * @param screenshotName - Logical name for the screenshot (e.g., test method name)
     * @return Absolute path of the saved screenshot, or null if capture fails
     */
    public static String captureScreenshot(String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            byte[] screenshotBytes = ts.getScreenshotAs(OutputType.BYTES);

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = screenshotName + "_" + timestamp + ".png";

            String screenshotDir = config.getScreenshotPath();
            Path dirPath = Paths.get(screenshotDir);
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }

            Path screenshotPath = dirPath.resolve(fileName);
            Files.write(screenshotPath, screenshotBytes);

            logger.info("Screenshot saved: " + screenshotPath.toAbsolutePath());
            return screenshotPath.toAbsolutePath().toString();

        } catch (IOException e) {
            logger.error("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Returns screenshot as Base64 string (useful for embedding in Extent Reports).
     */
    public static String captureScreenshotAsBase64() {
        try {
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            return ts.getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Failed to capture Base64 screenshot: " + e.getMessage());
            return "";
        }
    }
}
