package Tests;

import Resources.POM.PageObjects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.util.List;

/**
 * InsiderCareersTest
 * Test class for Insider careers page automation
 * Tests the complete flow from home page to job application
 * Supports parameterized browser testing (Chrome and Firefox)
 * Extends BaseClass to leverage common test infrastructure
 */
public class InsiderCareersTest extends BaseClass {

    /**
     * Constructor with browser parameter from suite XML
     * @param browser Browser type from TestNG suite parameter
     */
    @Parameters({"browser"})
    public InsiderCareersTest(@Optional String browser) {
        super(browser);
    }

    /**
     * testInsiderCareersFullFlow
     * Main test method that executes all test steps for Insider careers
     *
     * Test Steps:
     * 1. Visit home page and verify it's opened
     * 2. Navigate to Careers page and verify sections (Locations, Teams, Life at Insider)
     * 3. Go to QA jobs page and filter by location and department
     * 4. Verify all jobs meet the filter criteria
     * 5. Click View Role and verify redirect to Lever application page
     */
    @Test
    public void testInsiderCareersFullFlow() {
        try {
            // Step 1: Verify home page is opened
            Reporter.log("Step 1: Verifying Insider home page is opened", true);
            homePage.acceptCookie();
            Assert.assertTrue(homePage.isHomePageOpened(),
                "Home page is not opened - logo is not visible");
            Reporter.log("Home page verified successfully", true);

            // Step 2: Navigate to Careers page and verify blocks
            Reporter.log("Step 2: Navigating to Careers page", true);
            homePage.hoverCompanyMenu();
            homePage.clickCareersLink();

            Reporter.log("Verifying Careers page sections", true);
            Assert.assertTrue(careersPage.isLocationsBlockDisplayed(),
                "Locations block is not displayed on Careers page");
            Reporter.log("Locations block verified", true);

            Assert.assertTrue(careersPage.isTeamsBlockDisplayed(),
                "Teams block is not displayed on Careers page");
            Reporter.log("Teams block verified", true);

            Assert.assertTrue(careersPage.isLifeAtInsiderBlockDisplayed(),
                "Life at Insider block is not displayed on Careers page");
            Reporter.log("Life at Insider block verified", true);

            // Step 3: Navigate to QA jobs and apply filters
            Reporter.log("Step 3: Navigating to Quality Assurance page", true);
            careersPage.navigateToQAPage();

            Reporter.log("Clicking 'See all QA jobs'", true);
            qualityAssurancePage.clickSeeAllQAJobs();
            Thread.sleep(3000); // Wait for jobs page to load

            Reporter.log("Applying filters: Location=Istanbul, Turkey; Department=Quality Assurance", true);
            openPositionsPage.filterByLocation("Istanbul, Turkiye");
            openPositionsPage.waitForJobsToLoad();

            openPositionsPage.filterByDepartment("Quality Assurance");
            openPositionsPage.waitForJobsToLoad();

            // Verify jobs are present
            Assert.assertTrue(openPositionsPage.areJobsPresent(),
                "No jobs found after applying filters");
            Reporter.log("Jobs found after filtering", true);

            // Step 4: Verify all jobs meet the criteria
            Reporter.log("Step 4: Verifying all jobs meet filter criteria", true);
            List<WebElement> jobs = openPositionsPage.getAllJobs();
            Assert.assertFalse(jobs.isEmpty(), "Job list is empty");
            Reporter.log("Total jobs found: " + jobs.size(), true);

            int jobCounter = 1;
            for (WebElement job : jobs) {
                String position = openPositionsPage.getJobPosition(job);
                String department = openPositionsPage.getJobDepartment(job);
                String location = openPositionsPage.getJobLocation(job);

                Reporter.log("Job " + jobCounter + ": Position=" + position +
                    ", Department=" + department + ", Location=" + location, true);

                Assert.assertTrue(position.contains("Quality Assurance"),
                    "Position does not contain 'Quality Assurance': " + position);

                Assert.assertTrue(department.contains("Quality Assurance"),
                    "Department does not contain 'Quality Assurance': " + department);

                Assert.assertTrue(location.contains("Istanbul, Turkiye"),
                    "Location does not contain 'Istanbul, Turkiye': " + location);

                jobCounter++;
            }
            Reporter.log("All jobs verified successfully", true);

            // Step 5: Click View Role and verify Lever page
            Reporter.log("Step 5: Clicking 'View Role' for first job", true);
            WebElement firstJob = jobs.get(0);
            commonMethods.hoverElement(firstJob);

            commonMethods.bringElementIntoView(firstJob);
            openPositionsPage.clickViewRole(firstJob);

            Assert.assertTrue(openPositionsPage.isLeverPageOpened(),
                "Lever application page is not opened - URL does not contain 'lever.co'");
            Reporter.log("Successfully redirected to Lever application page", true);
            Reporter.log("Current URL: " + driver.getCurrentUrl(), true);

            Reporter.log("Test completed successfully!", true);

        } catch (InterruptedException e) {
            e.printStackTrace();
            Assert.fail("Test interrupted: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    /**
     * testInsiderHomePageOnly
     * Simple test to verify home page opens correctly
     * Can be used for quick smoke testing
     */
    @Test
    public void testInsiderHomePageOnly() {
        Reporter.log("Testing home page accessibility", true);
        homePage.acceptCookie();
        Assert.assertTrue(homePage.isHomePageOpened(),
            "Home page is not opened");
        Reporter.log("Home page test passed", true);
    }


    /**
     * teardownTest
     * Cleans up after each test method
     * Takes screenshot on failure and closes browser
     * @param result Test result to check for failures
     */
    @AfterMethod
    public void teardownTest(ITestResult result) {
        // Take screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            screenshotHandler.screenshotError(driver);
            Reporter.log("Test failed - screenshot captured", true);
        }

        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }

}

