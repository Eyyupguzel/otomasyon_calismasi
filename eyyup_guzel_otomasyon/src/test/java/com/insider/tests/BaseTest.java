package com.insider.tests;

import com.insider.utils.DriverManager;
import com.insider.utils.ScreenshotHelper;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * BaseTest class serves as the parent class for all test classes.
 * Handles WebDriver initialization, cleanup, and screenshot capture on failure.
 */
public class BaseTest {

    protected WebDriver driver;
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    /**
     * Setup method - runs before each test method
     * Initializes WebDriver based on browser parameter
     */
    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {
        logger.info("========================================");
        logger.info("Setting up test with browser: {}", browser);
        logger.info("========================================");
        
        // Check if browser is passed as system property (from Maven command line)
        String systemBrowser = System.getProperty("browser");
        if (systemBrowser != null && !systemBrowser.isEmpty()) {
            browser = systemBrowser;
        }
        
        driver = DriverManager.initializeDriver(browser);
    }

    /**
     * Teardown method - runs after each test method
     * Takes screenshot on failure and quits the driver
     */
    @AfterMethod
    public void tearDown(ITestResult result) {
        // Take screenshot if test failed
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("========================================");
            logger.error("TEST FAILED: {}", result.getName());
            logger.info("Taking screenshot...");
            logger.error("========================================");
            
            if (driver != null) {
                String screenshotPath = ScreenshotHelper.takeScreenshot(
                        driver,
                        result.getTestClass().getName(),
                        result.getName()
                );
                logger.info("Screenshot saved at: {}", screenshotPath);
            }
        }

        // Quit driver
        if (driver != null) {
            logger.debug("Closing browser...");
            DriverManager.quitDriver();
        }
    }

    /**
     * Suite setup - runs once before all tests
     */
    @BeforeSuite
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("Starting Test Suite: Insider Test Automation");
        logger.info("========================================");
    }

    /**
     * Suite teardown - runs once after all tests
     */
    @AfterSuite
    public void afterSuite() {
        logger.info("========================================");
        logger.info("Test Suite Completed");
        logger.info("========================================");
    }
}
