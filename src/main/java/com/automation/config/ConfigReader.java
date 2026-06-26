package com.automation.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads configuration from config.properties file.
 * Singleton pattern ensures only one instance is created.
 */
public class ConfigReader {

    private static final Logger logger = LogManager.getLogger(ConfigReader.class);
    private static Properties properties;
    private static ConfigReader instance;

    private ConfigReader() {
        loadProperties();
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    private void loadProperties() {
        properties = new Properties();
        String configPath = "src/test/resources/config.properties";
        try (FileInputStream fis = new FileInputStream(configPath)) {
            properties.load(fis);
            logger.info("Configuration loaded from: " + configPath);
        } catch (IOException e) {
            logger.error("Failed to load config.properties: " + e.getMessage());
            throw new RuntimeException("config.properties not found at: " + configPath);
        }
    }

    public String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property '" + key + "' not found in config.properties");
        }
        return value;
    }

    public String getBrowser()         { return get("browser"); }
    public String getBaseUrl()         { return get("base.url"); }
    public int getImplicitWait()       { return Integer.parseInt(get("implicit.wait")); }
    public int getExplicitWait()       { return Integer.parseInt(get("explicit.wait")); }
    public int getPageLoadTimeout()    { return Integer.parseInt(get("page.load.timeout")); }
    public String getValidUsername()   { return get("valid.username"); }
    public String getValidPassword()   { return get("valid.password"); }
    public String getInvalidUsername() { return get("invalid.username"); }
    public String getInvalidPassword() { return get("invalid.password"); }
    public String getReportPath()      { return get("report.path"); }
    public String getScreenshotPath()  { return get("screenshot.path"); }
    public boolean isHeadless()        { return Boolean.parseBoolean(get("headless")); }
}
