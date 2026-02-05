package com.insider.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotHelper class handles screenshot capture functionality.
 * Used for capturing screenshots on test failures.
 */
public class ScreenshotHelper {

    private static final String SCREENSHOT_DIR = "screenshots";

    /**
     * Take screenshot and save with given name
     * @param driver WebDriver instance
     * @param screenshotName Name for the screenshot file
     * @return Path to the saved screenshot
     */
    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        // Create screenshots directory if it doesn't exist
        File screenshotDir = new File(SCREENSHOT_DIR);
        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }

        // Generate timestamp for unique filename
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = screenshotName + "_" + timestamp + ".png";
        String filePath = SCREENSHOT_DIR + File.separator + fileName;

        try {
            // Take screenshot
            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(filePath);
            FileUtils.copyFile(sourceFile, destinationFile);
            
            System.out.println("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            System.err.println("Failed to save screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Take screenshot with automatic naming based on test method
     * @param driver WebDriver instance
     * @param testClassName Test class name
     * @param testMethodName Test method name
     * @return Path to the saved screenshot
     */
    public static String takeScreenshot(WebDriver driver, String testClassName, String testMethodName) {
        String screenshotName = testClassName + "_" + testMethodName;
        return takeScreenshot(driver, screenshotName);
    }
}
