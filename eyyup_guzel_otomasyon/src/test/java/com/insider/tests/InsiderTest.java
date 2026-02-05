package com.insider.tests;

import com.insider.pages.CareersPage;
import com.insider.pages.HomePage;
import com.insider.pages.JobsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * InsiderTest class contains all test cases for Insider website.
 * Tests are organized to run sequentially and cover the following scenarios:
 * 1. Verify home page is opened and all main blocks are loaded
 * 2. Navigate to QA careers, filter jobs, and verify job listings
 * 3. Verify job details contain correct Position, Department, and Location
 * 4. Click View Role and verify redirect to Lever application page
 */
public class InsiderTest extends BaseTest {

    private HomePage homePage;
    private CareersPage careersPage;
    private JobsPage jobsPage;

    /**
     * Test Case 1: Verify Insider Home Page
     * - Visit https://insiderone.com/
     * - Check that home page is opened
     * - Verify all main blocks are loaded (navigation, hero, footer)
     */
    @Test(priority = 1, description = "Verify Insider home page is opened and all main blocks are loaded")
    public void testInsiderHomePageIsOpenedAndLoaded() {
        System.out.println("========================================");
        System.out.println("TEST 1: Verify Insider Home Page");
        System.out.println("========================================");

        // Initialize HomePage and navigate
        homePage = new HomePage(driver);
        homePage.openHomePage();
        
        // Accept cookies if present
        homePage.acceptCookies();

        // Verify home page is opened
        Assert.assertTrue(homePage.isHomePageOpened(), 
                "Home page should be opened - URL should contain 'insiderone.com'");
        System.out.println("✓ Home page URL verified");

        // Verify navigation menu is displayed
        Assert.assertTrue(homePage.isNavigationMenuDisplayed(), 
                "Navigation menu should be displayed");
        System.out.println("✓ Navigation menu is displayed");

        // Verify hero section is displayed
        Assert.assertTrue(homePage.isHeroSectionDisplayed(), 
                "Hero section should be displayed");
        System.out.println("✓ Hero section is displayed");

        // Verify footer is displayed
        Assert.assertTrue(homePage.isFooterDisplayed(), 
                "Footer should be displayed");
        System.out.println("✓ Footer is displayed");

        // Verify all main blocks are loaded
        Assert.assertTrue(homePage.areMainBlocksLoaded(), 
                "All main blocks should be loaded on the home page");
        System.out.println("✓ All main blocks are loaded");

        System.out.println("TEST 1 PASSED: Home page verification successful");
    }

    /**
     * Test Case 2: Navigate to Careers Page and Filter Jobs
     * - Go to https://insiderone.com/careers/quality-assurance/
     * - Click "See all QA jobs"
     * - Filter jobs by Location: Istanbul, Turkey
     * - Filter jobs by Department: Quality Assurance
     * - Check presence of jobs list
     */
    @Test(priority = 2, description = "Navigate to QA Careers, filter jobs and verify jobs list presence")
    public void testCareersPageAndJobsFilter() {
        System.out.println("========================================");
        System.out.println("TEST 2: Careers Page and Jobs Filter");
        System.out.println("========================================");

        // Initialize pages
        homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.acceptCookies();

        // Navigate to QA Careers page directly
        careersPage = new CareersPage(driver);
        careersPage.openQACareersPage();

        // Verify QA Careers page is opened
        Assert.assertTrue(careersPage.isQACareersPageOpened(), 
                "QA Careers page should be opened");
        System.out.println("✓ QA Careers page is opened");

        // Click "See all QA jobs" button
        jobsPage = careersPage.clickSeeAllQAJobsButton();
        System.out.println("✓ Clicked on 'See all QA jobs' button");

        // Filter by Location: Istanbul, Turkey
        jobsPage.filterByLocation("Istanbul, Turkey");
        System.out.println("✓ Filtered by Location: Istanbul, Turkey");

        // Filter by Department: Quality Assurance
        jobsPage.filterByDepartment("Quality Assurance");
        System.out.println("✓ Filtered by Department: Quality Assurance");

        // Verify jobs list is displayed
        Assert.assertTrue(jobsPage.isJobsListDisplayed(), 
                "Jobs list should be displayed after filtering");
        System.out.println("✓ Jobs list is displayed");

        // Log the number of jobs found
        int jobsCount = jobsPage.getJobsCount();
        System.out.println("Number of jobs found: " + jobsCount);

        System.out.println("TEST 2 PASSED: Careers page and job filter verification successful");
    }

    /**
     * Test Case 3: Verify Job Details
     * - Check that all jobs' Position contains "Quality Assurance"
     * - Check that all jobs' Department contains "Quality Assurance"
     * - Check that all jobs' Location contains "Istanbul, Turkey"
     */
    @Test(priority = 3, description = "Verify all jobs contain correct Position, Department, and Location")
    public void testJobDetailsVerification() {
        System.out.println("========================================");
        System.out.println("TEST 3: Verify Job Details");
        System.out.println("========================================");

        // Setup - Navigate to jobs page with filters
        homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.acceptCookies();

        careersPage = new CareersPage(driver);
        careersPage.openQACareersPage();

        jobsPage = careersPage.clickSeeAllQAJobsButton();
        jobsPage.filterJobsForQAIstanbul();

        // Verify jobs list is present
        Assert.assertTrue(jobsPage.isJobsListDisplayed(), 
                "Jobs list should be displayed");

        // Verify all jobs contain "Quality Assurance" in Position
        Assert.assertTrue(jobsPage.doAllJobsContainQAInPosition(), 
                "All jobs' Position should contain 'Quality Assurance'");
        System.out.println("✓ All jobs contain 'Quality Assurance' in Position");

        // Verify all jobs contain "Quality Assurance" in Department
        Assert.assertTrue(jobsPage.doAllJobsContainQAInDepartment(), 
                "All jobs' Department should contain 'Quality Assurance'");
        System.out.println("✓ All jobs contain 'Quality Assurance' in Department");

        // Verify all jobs contain "Istanbul, Turkey" in Location
        Assert.assertTrue(jobsPage.doAllJobsContainIstanbulInLocation(), 
                "All jobs' Location should contain 'Istanbul, Turkey'");
        System.out.println("✓ All jobs contain 'Istanbul, Turkey' in Location");

        System.out.println("TEST 3 PASSED: All job details verification successful");
    }

    /**
     * Test Case 4: Click View Role and Verify Lever Redirect
     * - Click "View Role" button
     * - Check that this action redirects to Lever Application form page
     */
    @Test(priority = 4, description = "Click View Role button and verify redirect to Lever application page")
    public void testViewRoleRedirectsToLever() {
        System.out.println("========================================");
        System.out.println("TEST 4: View Role and Lever Redirect");
        System.out.println("========================================");

        // Setup - Navigate to jobs page with filters
        homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.acceptCookies();

        careersPage = new CareersPage(driver);
        careersPage.openQACareersPage();

        jobsPage = careersPage.clickSeeAllQAJobsButton();
        jobsPage.filterJobsForQAIstanbul();

        // Verify jobs are present
        Assert.assertTrue(jobsPage.isJobsListDisplayed(), 
                "Jobs list should be displayed");
        System.out.println("✓ Jobs list is displayed");

        // Click View Role button
        jobsPage.clickViewRoleButton();
        System.out.println("✓ Clicked on 'View Role' button");

        // Verify redirect to Lever application page
        Assert.assertTrue(jobsPage.isLeverApplicationPage(), 
                "Should be redirected to Lever Application form page");
        System.out.println("✓ Redirected to Lever application page");

        // Print current URL for verification
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        System.out.println("TEST 4 PASSED: View Role and Lever redirect verification successful");
    }

    /**
     * Complete End-to-End Test
     * Runs all test scenarios in sequence
     */
    @Test(priority = 5, description = "Complete E2E test covering all scenarios")
    public void testCompleteE2EFlow() {
        System.out.println("========================================");
        System.out.println("E2E TEST: Complete Flow");
        System.out.println("========================================");

        // Step 1: Open Home Page and verify
        System.out.println("\n--- Step 1: Home Page Verification ---");
        homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.acceptCookies();

        Assert.assertTrue(homePage.isHomePageOpened(), "Home page should be opened");
        Assert.assertTrue(homePage.areMainBlocksLoaded(), "All main blocks should be loaded");
        System.out.println("✓ Step 1 Completed: Home page verified");

        // Step 2: Navigate to QA Careers and filter jobs
        System.out.println("\n--- Step 2: Navigate to QA Careers and Filter Jobs ---");
        careersPage = new CareersPage(driver);
        careersPage.openQACareersPage();
        
        Assert.assertTrue(careersPage.isQACareersPageOpened(), "QA Careers page should be opened");

        jobsPage = careersPage.clickSeeAllQAJobsButton();
        jobsPage.filterByLocation("Istanbul, Turkiye");
        jobsPage.filterByDepartment("Quality Assurance");

        Assert.assertTrue(jobsPage.isJobsListDisplayed(), "Jobs list should be displayed");
        System.out.println("✓ Step 2 Completed: Jobs filtered and displayed");

        // Step 3: Verify job details
        System.out.println("\n--- Step 3: Verify Job Details ---");
        Assert.assertTrue(jobsPage.verifyAllJobDetails(), "All job details should be correct");
        System.out.println("✓ Step 3 Completed: All job details verified");

        // Step 4: Click View Role and verify Lever redirect
        System.out.println("\n--- Step 4: View Role and Lever Redirect ---");
        Assert.assertTrue(jobsPage.clickViewRoleAndVerifyLeverRedirect(), 
                "Should redirect to Lever application page");
        System.out.println("✓ Step 4 Completed: Lever redirect verified");

        System.out.println("\n========================================");
        System.out.println("E2E TEST PASSED: All scenarios verified successfully");
        System.out.println("========================================");
    }
}
