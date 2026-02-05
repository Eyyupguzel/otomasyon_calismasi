package com.insider.pages;

import com.insider.config.Constants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * HomePage class represents the Insider home page.
 * Uses Page Factory pattern for element locators.
 */
public class HomePage extends BasePage {

    // ==================== Page Factory Elements ====================
    
    // Cookie Accept Button - multiple locators using @FindBy
    @FindBy(id = "wt-cli-accept-all-btn")
    private WebElement cookieAcceptButton;
    
    @FindBy(css = ".wt-cli-accept-btn, [id*='accept'], button[class*='accept']")
    private WebElement cookieAcceptButtonAlt;
    
    // Navigation Elements
    @FindBy(css = "nav, .navbar, header nav")
    private WebElement navigationMenu;
    
    @FindBy(css = "a.navbar-brand img, header img[alt*='Insider'], .logo img")
    private WebElement navbarLogo;
    
    // Hero Section
    @FindBy(css = ".hero, .hero-section, [class*='hero'], section:first-of-type")
    private WebElement heroSection;
    
    // Footer
    @FindBy(css = "footer, .footer")
    private WebElement footerSection;
    
    // Company Menu
    @FindBy(xpath = "//a[contains(text(),'Company') or contains(@href,'company')]")
    private WebElement companyMenu;
    
    // Careers Link
    @FindBy(xpath = "//a[contains(text(),'Careers') or contains(@href,'careers')]")
    private WebElement careersLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Open the Insider home page
     */
    public HomePage openHomePage() {
        seleniumHelper.navigateTo(Constants.INSIDER_HOME_URL);
        logger.info("Opened Insider home page");
        return this;
    }

    /**
     * Accept cookies if the banner is displayed
     */
    @Override
    public void acceptCookies() {
        try {
            if (isElementDisplayed(cookieAcceptButton)) {
                seleniumHelper.clickWithJS(cookieAcceptButton);
                logger.info("Cookies accepted");
            } else if (isElementDisplayed(cookieAcceptButtonAlt)) {
                seleniumHelper.clickWithJS(cookieAcceptButtonAlt);
                logger.info("Cookies accepted (alt)");
            }
        } catch (Exception e) {
            logger.debug("Cookie banner not found or already accepted");
        }
    }

    /**
     * Check if home page is opened (URL verification)
     */
    public boolean isHomePageOpened() {
        seleniumHelper.waitForUrlContains("insider", Constants.ELEMENT_TIMEOUT);
        String currentUrl = seleniumHelper.getCurrentUrl();
        return currentUrl.contains("insiderone.com") || currentUrl.contains("insider");
    }

    /**
     * Check if navigation menu is displayed
     */
    public boolean isNavigationMenuDisplayed() {
        return isElementDisplayed(navigationMenu);
    }

    /**
     * Check if logo is displayed
     */
    public boolean isLogoDisplayed() {
        return isElementDisplayed(navbarLogo);
    }

    /**
     * Check if hero section is displayed
     */
    public boolean isHeroSectionDisplayed() {
        return isElementDisplayed(heroSection);
    }

    /**
     * Check if footer section is displayed
     */
    public boolean isFooterDisplayed() {
        seleniumHelper.scrollToBottom();
        return isElementDisplayed(footerSection);
    }

    /**
     * Check if all main blocks are loaded
     */
    public boolean areMainBlocksLoaded() {
        boolean navigationLoaded = isNavigationMenuDisplayed();
        boolean heroLoaded = isHeroSectionDisplayed();
        boolean footerLoaded = isFooterDisplayed();
        
        logger.info("Navigation Menu Loaded: {}", navigationLoaded);
        logger.info("Hero Section Loaded: {}", heroLoaded);
        logger.info("Footer Section Loaded: {}", footerLoaded);
        
        return navigationLoaded && heroLoaded && footerLoaded;
    }

    /**
     * Hover over Company menu item
     */
    public HomePage hoverOverCompanyMenu() {
        seleniumHelper.hoverOver(companyMenu);
        return this;
    }

    /**
     * Click on Careers link from the dropdown menu
     */
    public CareersPage clickCareersLink() {
        seleniumHelper.click(careersLink);
        return new CareersPage(driver);
    }

    /**
     * Navigate to Careers page via Company menu
     */
    public CareersPage goToCareersPage() {
        hoverOverCompanyMenu();
        return clickCareersLink();
    }

}
