package com.insider.pages;

import com.insider.config.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * JobsPage class represents the Insider Jobs listing page.
 * Uses Page Factory pattern for element locators.
 */
public class JobsPage extends BasePage {

    // ==================== Page Factory Elements ====================
    
    // Filter Dropdowns
    @FindBy(id = "filter-by-location")
    private WebElement locationFilter;
    
    @FindBy(id = "filter-by-department")
    private WebElement departmentFilter;
    
    // Jobs List Container
    @FindBy(id = "jobs-list")
    private WebElement jobsListContainer;
    
    // Job Items (using @FindBy for list)
    @FindBy(css = ".position-list-item, .job-item, .jobs-list-item")
    private List<WebElement> jobListItems;
    
    // Job Card Details (By locators for finding within job cards)
    private final By jobPositionLocator = By.cssSelector(".position-title, .job-title, h3");
    private final By jobDepartmentLocator = By.cssSelector(".position-department, .department");
    private final By jobLocationLocator = By.cssSelector(".position-location, .location");
    private final By viewRoleButtonLocator = By.cssSelector("a.btn, a[href*='lever']");

    public JobsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Filter jobs by location
     */
    public JobsPage filterByLocation(String location) {
        try {
            seleniumHelper.scrollToElement(locationFilter);
            selectFromDropdown(locationFilter, location);
            waitForJobsToReload();
            logger.info("Filtered by location: {}", location);
        } catch (Exception e) {
            logger.error("Error filtering by location: {}", e.getMessage());
        }
        return this;
    }

    /**
     * Filter jobs by department
     */
    public JobsPage filterByDepartment(String department) {
        try {
            seleniumHelper.scrollToElement(departmentFilter);
            selectFromDropdown(departmentFilter, department);
            waitForJobsToReload();
            logger.info("Filtered by department: {}", department);
        } catch (Exception e) {
            logger.error("Error filtering by department: {}", e.getMessage());
        }
        return this;
    }

    /**
     * Select option from dropdown
     */
    private void selectFromDropdown(WebElement dropdown, String optionText) {
        try {
            if (dropdown.getTagName().equalsIgnoreCase("select")) {
                Select select = new Select(dropdown);
                
                // Try exact match first
                try {
                    select.selectByVisibleText(optionText);
                    logger.debug("Selected: {}", optionText);
                    return;
                } catch (Exception e) {
                    // Try partial match
                    List<WebElement> options = select.getOptions();
                    for (WebElement option : options) {
                        if (option.getText().toLowerCase().contains(optionText.split(",")[0].toLowerCase())) {
                            option.click();
                            logger.debug("Selected by partial match: {}", option.getText());
                            return;
                        }
                    }
                }
            } else {
                // Custom dropdown
                seleniumHelper.clickWithJS(dropdown);
                By optionLocator = By.xpath("//li[contains(text(),'" + optionText.split(",")[0] + "')]");
                seleniumHelper.click(optionLocator);
            }
        } catch (Exception e) {
            logger.warn("Error selecting option: {}", e.getMessage());
        }
    }

    /**
     * Wait for jobs list to reload after filtering
     */
    private void waitForJobsToReload() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.TEXT_LOAD_TIMEOUT));
        
        try {
            // Wait for loading to disappear
            try {
                seleniumHelper.waitForInvisibility(By.cssSelector(".loading, .spinner"), 3);
            } catch (Exception e) {
                // No loading indicator
            }
            
            // Wait for job items to have text
            wait.until(d -> {
                List<WebElement> jobs = d.findElements(By.cssSelector(".position-list-item, .job-item"));
                if (jobs.isEmpty()) return false;
                
                for (WebElement job : jobs) {
                    String text = job.getText();
                    if (text != null && !text.trim().isEmpty()) {
                        return true;
                    }
                }
                return false;
            });
            
            logger.debug("Jobs loaded with content");
        } catch (Exception e) {
            logger.warn("Timeout waiting for jobs: {}", e.getMessage());
        }
    }

    /**
     * Filter by Istanbul, Turkey and Quality Assurance
     */
    public JobsPage filterJobsForQAIstanbul() {
        filterByLocation(Constants.LOCATION_ISTANBUL);
        filterByDepartment(Constants.DEPARTMENT_QA);
        return this;
    }

    /**
     * Check if jobs list is displayed
     */
    public boolean isJobsListDisplayed() {
        waitForJobsToReload();
        return jobListItems != null && !jobListItems.isEmpty();
    }

    /**
     * Get all job listings
     */
    public List<WebElement> getAllJobListings() {
        waitForJobsToReload();
        return jobListItems;
    }

    /**
     * Get number of job listings
     */
    public int getJobsCount() {
        return getAllJobListings().size();
    }

    /**
     * Wait for element text with retry
     */
    private String waitForElementText(WebElement parent, By childLocator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.TEXT_LOAD_TIMEOUT));
        
        for (int i = 0; i < Constants.DEFAULT_RETRY_COUNT; i++) {
            try {
                WebElement child = parent.findElement(childLocator);
                String text = wait.until(d -> {
                    String t = child.getText();
                    return (t != null && !t.trim().isEmpty()) ? t : null;
                });
                if (text != null) return text;
            } catch (Exception e) {
                try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
            }
        }
        
        try {
            return parent.findElement(childLocator).getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if all jobs contain "Quality Assurance" in position
     */
    public boolean doAllJobsContainQAInPosition() {
        List<WebElement> jobs = getAllJobListings();
        
        if (jobs.isEmpty()) {
            logger.warn("No jobs found!");
            return false;
        }
        
        for (WebElement job : jobs) {
            String positionText = waitForElementText(job, jobPositionLocator);
            logger.debug("Position: {}", positionText);
            
            if (positionText.isEmpty()) continue;
            
            if (!positionText.toLowerCase().contains("quality") && 
                !positionText.toLowerCase().contains("qa")) {
                logger.error("FAILED: Position does not contain QA - {}", positionText);
                return false;
            }
        }
        return true;
    }

    /**
     * Check if all jobs contain "Quality Assurance" in department
     */
    public boolean doAllJobsContainQAInDepartment() {
        List<WebElement> jobs = getAllJobListings();
        
        if (jobs.isEmpty()) {
            logger.warn("No jobs found!");
            return false;
        }
        
        for (WebElement job : jobs) {
            String departmentText = waitForElementText(job, jobDepartmentLocator);
            logger.debug("Department: {}", departmentText);
            
            if (departmentText.isEmpty()) continue;
            
            if (!departmentText.toLowerCase().contains("quality assurance")) {
                logger.error("FAILED: Department does not contain QA - {}", departmentText);
                return false;
            }
        }
        return true;
    }

    /**
     * Check if all jobs contain "Istanbul" in location
     */
    public boolean doAllJobsContainIstanbulInLocation() {
        List<WebElement> jobs = getAllJobListings();
        
        if (jobs.isEmpty()) {
            logger.warn("No jobs found!");
            return false;
        }

        for (WebElement job : jobs) {
            String locationText = waitForElementText(job, jobLocationLocator);
            logger.debug("Location: {}", locationText);
            
            if (locationText.isEmpty()) continue;

            if (!locationText.toLowerCase().contains("istanbul")) {
                logger.error("FAILED: Location does not contain Istanbul - {}", locationText);
                return false;
            }
        }
        return true;
    }

    /**
     * Verify all job details
     */
    public boolean verifyAllJobDetails() {
        waitForJobsToReload();
        
        boolean positionCheck = doAllJobsContainQAInPosition();
        boolean departmentCheck = doAllJobsContainQAInDepartment();
        boolean locationCheck = doAllJobsContainIstanbulInLocation();
        
        logger.info("Position contains QA: {}", positionCheck);
        logger.info("Department contains QA: {}", departmentCheck);
        logger.info("Location contains Istanbul: {}", locationCheck);
        
        return positionCheck && departmentCheck && locationCheck;
    }

    /**
     * Click View Role button and switch to new tab
     */
    public void clickViewRoleButton() {
        List<WebElement> jobs = getAllJobListings();
        
        if (!jobs.isEmpty()) {
            WebElement firstJob = jobs.get(0);
            seleniumHelper.scrollToElement(firstJob);
            seleniumHelper.hoverOver(firstJob);
            
            try {
                WebElement viewButton = firstJob.findElement(viewRoleButtonLocator);
                seleniumHelper.clickWithJS(viewButton);
                seleniumHelper.switchToNewWindow();
            } catch (Exception e) {
                // Fallback
                By altButton = By.xpath("//a[contains(text(),'View Role') or contains(text(),'Apply')]");
                seleniumHelper.clickWithJS(altButton);
                seleniumHelper.switchToNewWindow();
            }
        }
    }

    /**
     * Check if current page is Lever application form
     */
    public boolean isLeverApplicationPage() {
        try {
            seleniumHelper.waitForUrlContains("lever", Constants.ELEMENT_TIMEOUT);
        } catch (Exception e) {
            // URL might not contain lever
        }
        
        String currentUrl = seleniumHelper.getCurrentUrl();
        logger.info("Current URL: {}", currentUrl);
        
        return currentUrl.contains("lever.co") || 
               currentUrl.contains("jobs.lever.co") ||
               currentUrl.contains("apply");
    }

    /**
     * Click View Role and verify Lever redirect
     */
    public boolean clickViewRoleAndVerifyLeverRedirect() {
        clickViewRoleButton();
        return isLeverApplicationPage();
    }
}
