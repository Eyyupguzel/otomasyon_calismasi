package com.insider.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

/**
 * SeleniumHelper class contains all reusable Selenium WebDriver methods.
 * This class provides a clean abstraction layer for Selenium operations.
 */
public class SeleniumHelper {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;
    private static final int DEFAULT_TIMEOUT = 15;

    public SeleniumHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        this.actions = new Actions(driver);
    }

    public SeleniumHelper(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        this.actions = new Actions(driver);
    }

    // ==================== Navigation Methods ====================

    /**
     * Navigate to specified URL
     */
    public void navigateTo(String url) {
        driver.get(url);
        waitForPageLoad();
    }

    /**
     * Refresh the current page
     */
    public void refreshPage() {
        driver.navigate().refresh();
        waitForPageLoad();
    }

    /**
     * Navigate back in browser history
     */
    public void navigateBack() {
        driver.navigate().back();
        waitForPageLoad();
    }

    /**
     * Navigate forward in browser history
     */
    public void navigateForward() {
        driver.navigate().forward();
        waitForPageLoad();
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    // ==================== Wait Methods ====================

    /**
     * Wait for element to be visible
     */
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be visible with custom timeout
     */
    public WebElement waitForVisibility(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be clickable
     */
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be clickable with custom timeout
     */
    public WebElement waitForClickable(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be present in DOM
     */
    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait for element to be present with custom timeout
     */
    public WebElement waitForPresence(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait for all elements to be visible
     */
    public List<WebElement> waitForAllElementsVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Wait for all elements to be visible with custom timeout
     */
    public List<WebElement> waitForAllElementsVisible(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Wait for URL to contain specific text
     */
    public boolean waitForUrlContains(String urlPart) {
        return wait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Wait for URL to contain specific text with custom timeout
     */
    public boolean waitForUrlContains(String urlPart, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    /**
     * Wait for page to load with custom timeout
     */
    public void waitForPageLoad(int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        customWait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    /**
     * Wait for element to disappear
     */
    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to disappear with custom timeout
     */
    public boolean waitForInvisibility(By locator, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for text to be present in element
     */
    public boolean waitForTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /**
     * Wait for number of windows/tabs
     */
    public boolean waitForNumberOfWindows(int numberOfWindows) {
        return wait.until(ExpectedConditions.numberOfWindowsToBe(numberOfWindows));
    }

    // ==================== Click Methods ====================

    /**
     * Click on element (waits for clickable)
     */
    public void click(By locator) {
        waitForClickable(locator).click();
    }

    /**
     * Click on WebElement
     */
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    /**
     * Click using JavaScript
     */
    public void clickWithJS(By locator) {
        WebElement element = waitForPresence(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Click using JavaScript on WebElement
     */
    public void clickWithJS(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Double click on element
     */
    public void doubleClick(By locator) {
        WebElement element = waitForClickable(locator);
        actions.doubleClick(element).perform();
    }

    /**
     * Right click on element
     */
    public void rightClick(By locator) {
        WebElement element = waitForClickable(locator);
        actions.contextClick(element).perform();
    }

    // ==================== Input Methods ====================

    /**
     * Send keys to element
     */
    public void sendKeys(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Send keys to WebElement
     */
    public void sendKeys(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Clear and type text
     */
    public void clearAndType(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Press Enter key
     */
    public void pressEnter(By locator) {
        waitForVisibility(locator).sendKeys(Keys.ENTER);
    }

    /**
     * Press Tab key
     */
    public void pressTab(By locator) {
        waitForVisibility(locator).sendKeys(Keys.TAB);
    }

    // ==================== Dropdown Methods ====================

    /**
     * Select dropdown by visible text
     */
    public void selectByVisibleText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    /**
     * Select dropdown by value
     */
    public void selectByValue(By locator, String value) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    /**
     * Select dropdown by index
     */
    public void selectByIndex(By locator, int index) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    /**
     * Select option containing text from dropdown
     */
    public void selectOptionContainingText(By locator, String partialText) {
        WebElement element = waitForVisibility(locator);
        Select select = new Select(element);
        List<WebElement> options = select.getOptions();
        
        for (WebElement option : options) {
            if (option.getText().toLowerCase().contains(partialText.toLowerCase())) {
                option.click();
                return;
            }
        }
        throw new NoSuchElementException("No option containing text: " + partialText);
    }

    // ==================== Get Methods ====================

    /**
     * Get text from element
     */
    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    /**
     * Get text from WebElement
     */
    public String getText(WebElement element) {
        return element.getText();
    }

    /**
     * Get attribute value from element
     */
    public String getAttribute(By locator, String attribute) {
        return waitForPresence(locator).getAttribute(attribute);
    }

    /**
     * Get attribute value from WebElement
     */
    public String getAttribute(WebElement element, String attribute) {
        return element.getAttribute(attribute);
    }

    /**
     * Get all elements matching locator
     */
    public List<WebElement> getElements(By locator) {
        waitForPresence(locator);
        return driver.findElements(locator);
    }

    /**
     * Get all elements matching locator with custom timeout
     */
    public List<WebElement> getElements(By locator, int timeoutInSeconds) {
        waitForPresence(locator, timeoutInSeconds);
        return driver.findElements(locator);
    }

    /**
     * Get element
     */
    public WebElement getElement(By locator) {
        return waitForPresence(locator);
    }

    // ==================== Verification Methods ====================

    /**
     * Check if element is displayed
     */
    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator, 5).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Check if element is displayed with custom timeout
     */
    public boolean isDisplayed(By locator, int timeoutInSeconds) {
        try {
            return waitForVisibility(locator, timeoutInSeconds).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Check if element is displayed without waiting
     */
    public boolean isDisplayedNoWait(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Check if element is enabled
     */
    public boolean isEnabled(By locator) {
        return waitForPresence(locator).isEnabled();
    }

    /**
     * Check if element is selected
     */
    public boolean isSelected(By locator) {
        return waitForPresence(locator).isSelected();
    }

    /**
     * Check if element exists in DOM
     */
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // ==================== Scroll Methods ====================

    /**
     * Scroll to element
     */
    public void scrollToElement(By locator) {
        WebElement element = waitForPresence(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    /**
     * Scroll to WebElement
     */
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    /**
     * Scroll to top of page
     */
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    /**
     * Scroll to bottom of page
     */
    public void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    /**
     * Scroll by pixels
     */
    public void scrollByPixels(int x, int y) {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ");");
    }

    // ==================== Hover Methods ====================

    /**
     * Hover over element
     */
    public void hoverOver(By locator) {
        WebElement element = waitForVisibility(locator);
        actions.moveToElement(element).perform();
    }

    /**
     * Hover over WebElement
     */
    public void hoverOver(WebElement element) {
        actions.moveToElement(element).perform();
    }

    // ==================== Frame Methods ====================

    /**
     * Switch to frame by locator
     */
    public void switchToFrame(By locator) {
        WebElement frame = waitForPresence(locator);
        driver.switchTo().frame(frame);
    }

    /**
     * Switch to frame by index
     */
    public void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    /**
     * Switch to frame by name or id
     */
    public void switchToFrame(String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    /**
     * Switch to default content
     */
    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // ==================== Window/Tab Methods ====================

    /**
     * Get main window handle
     */
    public String getMainWindowHandle() {
        return driver.getWindowHandle();
    }

    /**
     * Get all window handles
     */
    public Set<String> getAllWindowHandles() {
        return driver.getWindowHandles();
    }

    /**
     * Switch to window by handle
     */
    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    /**
     * Switch to new window/tab (waits for new window to appear)
     */
    public void switchToNewWindow() {
        String mainWindow = driver.getWindowHandle();
        waitForNumberOfWindows(2);
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                waitForPageLoad();
                break;
            }
        }
    }

    /**
     * Close current window and switch to main
     */
    public void closeCurrentWindowAndSwitchToMain(String mainWindowHandle) {
        driver.close();
        driver.switchTo().window(mainWindowHandle);
    }

    // ==================== Alert Methods ====================

    /**
     * Accept alert
     */
    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    /**
     * Dismiss alert
     */
    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
    }

    /**
     * Get alert text
     */
    public String getAlertText() {
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }

    /**
     * Send text to alert
     */
    public void sendTextToAlert(String text) {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().sendKeys(text);
    }

    // ==================== JavaScript Methods ====================

    /**
     * Execute JavaScript
     */
    public Object executeJS(String script) {
        return ((JavascriptExecutor) driver).executeScript(script);
    }

    /**
     * Execute JavaScript with arguments
     */
    public Object executeJS(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }

    /**
     * Highlight element (for debugging)
     */
    public void highlightElement(By locator) {
        WebElement element = waitForPresence(locator);
        String originalStyle = element.getAttribute("style");
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", element);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].setAttribute('style', '" + originalStyle + "');", element);
    }
}
