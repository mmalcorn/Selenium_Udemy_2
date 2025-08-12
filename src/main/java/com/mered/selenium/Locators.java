package com.mered.selenium;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class Locators {
        // Sign-in page
        public static final String USERNAME_XPATH = "//input[@id='inputUsername']"; // Xpath
        public static final String PASSWORD_CSS = "input[type*='pass']"; // CSS
        public static final String SIGNIN_ERR_CSS = "p.error"; // CSS
        public static final String SUBMIT_BTN_XPATH = "//button[@type='submit']";  // Xpath
        public static final String LOGIN_BTN_CSS = ".submit.signInBtn"; // CSS
        public static final String FORGOT_PW_TEXT = "Forgot your password?";
        public static final String OVERLAY_CSS = "overlay-panel";
        // Forgot password page
        public static final String NAME_XPATH = "//input[@placeholder='Name']"; // Xpath
        public static final String EMAIL_XPATH = "//input[@placeholder='Email']"; // Xpath  // "input[placeholder='Email']";
        public static final String GET_FIELD_BY_IDX_XPATH = "//input[@type='text'][2]";
        public static final String PHONE_XPATH = "//form/input[3]"; // "//input[@placeholder='Phone Number']";
        public static final String RESET_PWD_XPATH = "//button[@class='reset-pwd-btn']"; // XPath
        public static final String LOGIN_BCK_XPATH = "//button[@class='go-to-login-btn']"; // XPath
        public static final String CHECKBOX_XPATH = "//input[@name='chkboxOne']";
        public static final String RESET_MSG_CSS = "form p"; // CSS
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        // Navigation
        String url = ConfigReader.getProperty("locatorsUrl");
        driver.get(url);
        WebElement submitBtnElement = null;
  
        try {
            // Sign-in page elements
            WebElement username = driver.findElement(By.xpath(USERNAME_XPATH));
            scrollAndWaitClickable(driver, username).sendKeys(ConfigReader.getProperty("defaultUsername"));
            WebElement passwordField = driver.findElement(By.cssSelector(PASSWORD_CSS));
            scrollAndWaitClickable(driver, passwordField).sendKeys(ConfigReader.getProperty("defaultPassword"));
            try {
                submitBtnElement = driver.findElement(By.xpath(SUBMIT_BTN_XPATH));
                scrollAndWaitClickable(driver, submitBtnElement).click();
                System.out.println("Submit button clicked.");
            } catch (NoSuchElementException e) {
                System.out.println("Submit button not found or not clickable.");
            }
            try {
                WebElement errorElement = driver.findElement(By.cssSelector(SIGNIN_ERR_CSS));
                String errorMsg = errorElement.getText();
                System.out.println("Sign-in error message: " + errorMsg);
            } catch (NoSuchElementException e) {
                System.out.println("No sign-in error message found.");
            }
            // Forgot password link
            waitInvisibility(driver, By.className(OVERLAY_CSS));
            try {
                WebElement resetPasswordLink = driver.findElement(By.linkText(FORGOT_PW_TEXT));
                scrollAndWaitClickable(driver, resetPasswordLink).click();
                System.out.println("Forgot password link clicked");
            } catch (NoSuchElementException e) {
                System.out.println("Forgot password link not found.");
            }
            // Forgot password page elements
            WebElement nameField = driver.findElement(By.xpath(USERNAME_XPATH));
            WebElement emailField = driver.findElement(By.xpath(EMAIL_XPATH));
            WebElement phoneField = driver.findElement(By.xpath(PHONE_XPATH));
            WebElement resetPwdBtn = driver.findElement(By.xpath(RESET_PWD_XPATH));
            WebElement loginBckBtn = driver.findElement(By.xpath(LOGIN_BCK_XPATH));

            scrollAndWaitClickable(driver, nameField).sendKeys(ConfigReader.getProperty("defaultName"));
            scrollAndWaitClickable(driver, emailField).sendKeys(ConfigReader.getProperty("defaultEmail"));
            scrollAndWaitClickable(driver, phoneField).sendKeys(ConfigReader.getProperty("defaultPhone"));
            scrollAndWaitClickable(driver, resetPwdBtn).click();

            String resetMsg = driver.findElement(By.cssSelector(RESET_MSG_CSS)).getText();
            String tempPass = extractTextBetweenSingleQuotes(resetMsg);
            System.out.println("Temporary password: " + tempPass);

            // Go back to the login screen and login with temporary password
            scrollAndWaitClickable(driver, loginBckBtn).click(); 
            scrollAndWaitClickable(driver, username).sendKeys(ConfigReader.getProperty("defaultUsername"));
            passwordField.sendKeys(tempPass);

            waitInvisibility(driver, By.className(OVERLAY_CSS));
            scrollAndWaitClickable(driver, driver.findElement(By.xpath(CHECKBOX_XPATH))).click();

            WebElement loginBtnElement = driver.findElement(By.cssSelector(LOGIN_BTN_CSS));
            scrollAndWaitClickable(driver, loginBtnElement);
            loginBtnElement.click();
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
    // TODO -> Move these functions into a utility class for re-use across modules.
    public static WebElement scrollAndWaitClickable(WebDriver driver, WebElement element) {
        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        // Wait for clickable and return
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
   }
   public static Boolean waitInvisibility(WebDriver driver, By locator) {
        // Create WebDriverWait instance
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator)); 
   }
    public static String extractTextBetweenSingleQuotes(String input) {
        if (input == null) return null;
        Pattern pattern = Pattern.compile("'(.*?)'");
        Matcher matcher = pattern.matcher(input);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}