package com.mered.selenium;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver; 
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class SelIntroduction  {
    public static void main(String[] args) {
        System.out.println("Welcome to Selenium Introduction!");
        String baseUrl = ConfigReader.getProperty("locatorsUrl");

        // Set options for Edge and Firefox
        System.setProperty(EdgeDriverService.EDGE_DRIVER_EXE_PROPERTY, "C:\\Users\\mered\\Documents\\edgedriver_win32\\msedgedriver.exe");
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\mered\\Documents\\geckodriver-v0.36.0-win64\\geckodriver.exe");
        
        // Create driver instances
        // WebDriver edgeDriver = new EdgeDriver();
        // WebDriver firefoxDriver = new FirefoxDriver();
        WebDriver chromeDriver = new ChromeDriver();

        // driver.get(baseUrl);
        chromeDriver.get(baseUrl);
        // firefoxDriver.get(baseUrl);
        
        System.out.println("Page Title: " + chromeDriver.getTitle());
        System.out.println("Current URL: " + chromeDriver.getCurrentUrl());
        chromeDriver.quit(); // Difference between .quit() and .close()  - driver.close() will only close the tab (the current window) that was originally open
        // firefoxDriver.quit();
        // edgeDriver.quit();   // .quit() will close all associated windows that were opened by Selenium automation.  Good to use when your script opens multiple windows or tabs.
    }
}
