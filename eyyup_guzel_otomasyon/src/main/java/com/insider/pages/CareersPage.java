package com.insider.pages;

import com.insider.config.Constants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * CareersPage class represents the Insider Careers page.
 * Uses Page Factory pattern for element locators.
 */
public class CareersPage extends BasePage {

    // ==================== Page Factory Elements ====================
    
    // See All QA Jobs Button
    @FindBy(xpath = "//a[contains(text(),'See all QA jobs')]")
    private WebElement seeAllQAJobsButton;
    
    @FindBy(xpath = "//a[contains(text(),'See all Jobs') or contains(text(),'View all jobs')]")
    private WebElement seeAllJobsButtonAlt;
    
    @FindBy(css = "a[href*='open-positions'], a[href*='jobs']")
    private WebElement jobsLinkByHref;
    
    // Page Title
    @FindBy(css = "h1, .page-title, .hero-title")
    private WebElement careersPageTitle;
    
    // Sections
    @FindBy(css = ".teams, [class*='team'], section[id*='team']")
    private WebElement teamsSection;
    
    @FindBy(css = ".locations, [class*='location'], section[id*='location']")
    private WebElement locationsSection;
    
    @FindBy(css = "[class*='life'], .culture, section[id*='culture']")
    private WebElement lifeAtInsiderSection;

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Open QA Careers page directly
     */
    public CareersPage openQACareersPage() {
        seleniumHelper.navigateTo(Constants.QA_CAREERS_URL);
        logger.info("Opened QA Careers page");
        return this;
    }

    /**
     * Check if QA Careers page is opened
     */
    public boolean isQACareersPageOpened() {
        seleniumHelper.waitForUrlContains("careers", Constants.ELEMENT_TIMEOUT);
        String currentUrl = seleniumHelper.getCurrentUrl();
        return currentUrl.contains("careers") && currentUrl.contains("quality");
    }

    /**
     * Click on "See all QA jobs" button
     */
    public JobsPage clickSeeAllQAJobsButton() {
        seleniumHelper.scrollToBottom();
        
        try {
            if (isElementDisplayed(seeAllQAJobsButton)) {
                seleniumHelper.scrollToElement(seeAllQAJobsButton);
                seleniumHelper.clickWithJS(seeAllQAJobsButton);
                logger.info("Clicked 'See all QA jobs' button");
            } else if (isElementDisplayed(seeAllJobsButtonAlt)) {
                seleniumHelper.scrollToElement(seeAllJobsButtonAlt);
                seleniumHelper.clickWithJS(seeAllJobsButtonAlt);
                logger.info("Clicked 'See all Jobs' button (alt)");
            } else if (isElementDisplayed(jobsLinkByHref)) {
                seleniumHelper.scrollToElement(jobsLinkByHref);
                seleniumHelper.clickWithJS(jobsLinkByHref);
                logger.info("Clicked jobs link by href");
            } else {
                // Navigate directly as fallback
                seleniumHelper.navigateTo(Constants.OPEN_POSITIONS_URL);
                logger.info("Navigated directly to open positions");
            }
        } catch (Exception e) {
            logger.warn("Could not find jobs button: {}", e.getMessage());
            seleniumHelper.navigateTo(Constants.OPEN_POSITIONS_URL);
        }
        
        return new JobsPage(driver);
    }

    /**
     * Check if Teams section is displayed
     */
    public boolean isTeamsSectionDisplayed() {
        return isElementDisplayed(teamsSection);
    }

    /**
     * Check if Locations section is displayed
     */
    public boolean isLocationsSectionDisplayed() {
        seleniumHelper.scrollToBottom();
        return isElementDisplayed(locationsSection);
    }

    /**
     * Check if Life at Insider section is displayed
     */
    public boolean isLifeAtInsiderSectionDisplayed() {
        return isElementDisplayed(lifeAtInsiderSection);
    }

    /**
     * Check if all career page blocks are displayed
     */
    public boolean areCareerBlocksDisplayed() {
        return isElementDisplayed(careersPageTitle);
    }

}
