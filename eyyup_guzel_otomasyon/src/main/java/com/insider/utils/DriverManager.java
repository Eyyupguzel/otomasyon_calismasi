package com.insider.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * DriverManager class handles WebDriver initialization and configuration.
 * Supports Chrome and Firefox browsers with parametric browser selection.
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final int PAGE_LOAD_TIMEOUT = 30;

    /**
     * Initialize WebDriver based on browser parameter
     * @param browserName - "chrome" or "firefox"
     * @return WebDriver instance
     */
    public static WebDriver initializeDriver(String browserName) {
        WebDriver driver;

        if (browserName == null || browserName.isEmpty()) {
            browserName = "chrome"; // Default browser
        }

        switch (browserName.toLowerCase()) {
            case "firefox":
                driver = initializeFirefox();
                break;
            case "chrome":
            default:
                driver = initializeChrome();
                break;
        }

        configureDriver(driver);
        driverThreadLocal.set(driver);
        return driver;
    }

    /**
     * Initialize Chrome browser
     */
    private static WebDriver initializeChrome() {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        options.addArguments("--remote-allow-origins=*");
        // Uncomment for headless mode
        // options.addArguments("--headless");
        
        return new ChromeDriver(options);
    }

    /**
     * Initialize Firefox browser
     */
    private static WebDriver initializeFirefox() {
        WebDriverManager.firefoxdriver().setup();
        
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--start-maximized");
        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("dom.push.enabled", false);
        // Uncomment for headless mode
        // options.addArguments("--headless");
        
        return new FirefoxDriver(options);
    }

    /**
     * Configure driver with timeouts
     * Note: Implicit wait removed - using only explicit waits for better control
     */
    private static void configureDriver(WebDriver driver) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }

    /**
     * Get current WebDriver instance
     */
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    /**
     * Quit WebDriver and remove from ThreadLocal
     */
    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
