package com.mered.selenium;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "config.properties";
    static {
        loadProperties();
    }
    
    private static void loadProperties() {
        properties = new Properties();
        try {
            // Load from classpath (src/main/resources)
            InputStream inputStream = ConfigReader.class.getClassLoader()
                    .getResourceAsStream(CONFIG_FILE_PATH);
            
            if (inputStream != null) {
                properties.load(inputStream);
            } else {
                throw new RuntimeException("Config file not found: " + CONFIG_FILE_PATH);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + CONFIG_FILE_PATH, e);
        }
    }
    
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    public static String getBaseUrl() {
        System.out.println("Base URL: " + getProperty("base.url"));
        return getProperty("base.url");
    }
    
    public static String getLoginUrl() {
        return getProperty("login.url");
    }
    
    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }
    
    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless", "false"));
    }
    
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }
}