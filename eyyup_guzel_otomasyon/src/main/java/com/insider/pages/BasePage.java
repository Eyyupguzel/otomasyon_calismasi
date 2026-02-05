package com.insider.pages;

import com.insider.config.Constants;
import com.insider.utils.SeleniumHelper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BasePage class serves as the parent class for all page objects.
 * Uses Page Factory pattern for element initialization.
 */
public abstract class BasePage {

    protected WebDriver driver;
    protected SeleniumHelper seleniumHelper;
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.seleniumHelper = new SeleniumHelper(driver, Constants.DEFAULT_TIMEOUT);
        // Page Factory - tüm @FindBy annotasyonlarını initialize eder
        PageFactory.initElements(driver, this);
    }

    /**
     * Check if element is displayed (safe null check)
     * @param element WebElement to check
     * @return true if element is displayed, false otherwise
     */
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element != null && element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get current page URL
     */
    public String getCurrentUrl() {
        return seleniumHelper.getCurrentUrl();
    }

    /**
     * Get current page title
     */
    public String getPageTitle() {
        return seleniumHelper.getPageTitle();
    }

    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        seleniumHelper.waitForPageLoad();
    }

    /**
     * Wait for page to load with custom timeout
     */
    public void waitForPageLoad(int timeoutSeconds) {
        seleniumHelper.waitForPageLoad(timeoutSeconds);
    }

    /**
     * Scroll to top of the page
     */
    public void scrollToTop() {
        seleniumHelper.scrollToTop();
    }

    /**
     * Scroll to bottom of the page
     */
    public void scrollToBottom() {
        seleniumHelper.scrollToBottom();
    }

    /**
     * Navigate to specific URL
     */
    public void navigateTo(String url) {
        seleniumHelper.navigateTo(url);
    }

    /**
     * Refresh the page
     */
    public void refreshPage() {
        seleniumHelper.refreshPage();
    }

    /**
     * Accept cookies if cookie banner is present
     * Override this method in child classes if needed
     */
    public void acceptCookies() {
        // Default implementation - override in specific pages if needed
    }
}
