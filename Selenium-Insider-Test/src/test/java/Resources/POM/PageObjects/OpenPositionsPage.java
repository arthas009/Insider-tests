package Resources.POM.PageObjects;

import Resources.POM.Common.CommonMethods;
import Resources.POM.Interfaces.IOpenPositionsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * OpenPositionsPage
 * This class represents the Open Positions page with job listings
 * Contains locators and methods for filtering and interacting with job listings
 */
public class OpenPositionsPage implements IOpenPositionsPage {
    private final WebDriver driver;
    private final CommonMethods commonMethods;

    // Locators for filter elements
    private final By locationFilterDropdown = By.id("select2-filter-by-location-container");
    private final By departmentFilterDropdown = By.id("select2-filter-by-department-container");

    // Locators for job list elements
    private final By jobsList = By.xpath("//div[contains(@class,'position-location text-large')]");

    // Locators relative to each job item (used with WebElement.findElement)
    private final By jobPosition = By.xpath("//p[@class='position-title font-weight-bold']");
    private final By jobDepartment = By.xpath("//span[@class='position-department text-large font-weight-600 text-primary']");
    private final By jobLocation = By.xpath("//div[@class='position-location text-large']");
    private final By viewRoleButton = By.xpath("//a[text()='View Role']");

    /**
     * Constructor for OpenPositionsPage
     * @param driver WebDriver instance
     * @param commonMethods CommonMethods instance for reusable operations
     */
    public OpenPositionsPage(WebDriver driver, CommonMethods commonMethods) {
        this.driver = driver;
        this.commonMethods = commonMethods;
    }

    /**
     * filterByLocation
     * Filters job listings by the specified location
     * @param location Location name to filter by (e.g., "Istanbul, Turkey")
    @Override
     */
    public void filterByLocation(String location) {
        commonMethods.clickElement(locationFilterDropdown);
        commonMethods.clickElement(locationFilterDropdown);
        commonMethods.clickElement(locationFilterDropdown);

        By locationOption = By.xpath("//option[text()='" + location + "']");
        commonMethods.clickElement(locationOption);
    }

    /**
     * filterByDepartment
     * Filters job listings by the specified department
     * @param department Department name to filter by (e.g., "Quality Assurance")
    @Override
     */
    public void filterByDepartment(String department) {
        commonMethods.clickElement(departmentFilterDropdown);
        By departmentOption = By.xpath("//li[text()='" + department + "']");
        commonMethods.clickElement(departmentOption);
    }

    /**
     * waitForJobsToLoad
     * Waits for the jobs list to be visible and loaded
    @Override
     */
    public void waitForJobsToLoad() {
        try {
            Thread.sleep(2000); // Wait for AJAX filtering to complete
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * areJobsPresent
     * Checks if any jobs are displayed in the list
     * @return true if jobs are present, false otherwise
    @Override
     */
    public boolean areJobsPresent() {
        return commonMethods.waitUntilElementIsVisible(jobsList);
    }

    /**
     * getAllJobs
     * Gets all job listing elements from the page
     * @return List of WebElement representing job listings
    @Override
     */
    public List<WebElement> getAllJobs() {
        commonMethods.waitUntilElementIsVisible(jobsList);
        return driver.findElements(jobsList);
    }

    @Override
    /**
     * getJobPosition
     * Extracts the position title from a job element
     * @param job WebElement representing a job listing
     * @return Position title as String
     */
    public String getJobPosition(WebElement job) {
        return job.findElement(jobPosition).getText();
    }

    @Override
    /**
     * getJobDepartment
     * Extracts the department from a job element
     * @param job WebElement representing a job listing
     * @return Department name as String
     */
    public String getJobDepartment(WebElement job) {
        return job.findElement(jobDepartment).getText();
    }

    @Override
    /**
     * getJobLocation
     * Extracts the location from a job element
     * @param job WebElement representing a job listing
     * @return Location as String
     */
    public String getJobLocation(WebElement job) {
        return job.findElement(jobLocation).getText();
    }

    @Override
    /**
     * clickViewRole
     * Clicks the "View Role" button for a specific job
     * Opens the job application in a new tab
     * @param job WebElement representing a job listing
     */
    public void clickViewRole(WebElement job) {
        WebElement button = job.findElement(viewRoleButton);
        commonMethods.clickElement(button);
    }

    /**
     * switchToNewTab
     * Switches to the newly opened tab (Lever application page)
     */
    public void switchToNewTab() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            driver.switchTo().window(tabs.get(1));
        }
    }

    /**
     * isLeverPageOpened
     * Checks if the current page is the Lever application form page
     * @return true if URL contains "lever.co", false otherwise
     */
    public boolean isLeverPageOpened() {
        switchToNewTab();
        try {
            Thread.sleep(2000); // Wait for page to load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return commonMethods.verifyCurrentURLContains("lever.co");
    }

    /**
     * generateXPath
     * Helper method to generate XPath for an element
     * @param element WebElement to generate XPath for
     * @return XPath as String
     */
    private String generateXPath(WebElement element) {
        return (String) ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
            "function getPathTo(element) {" +
            "  if (element.id !== '')" +
            "    return 'id(\"' + element.id + '\")';" +
            "  if (element === document.body)" +
            "    return element.tagName;" +
            "  var ix = 0;" +
            "  var siblings = element.parentNode.childNodes;" +
            "  for (var i = 0; i < siblings.length; i++) {" +
            "    var sibling = siblings[i];" +
            "    if (sibling === element)" +
            "      return getPathTo(element.parentNode) + '/' + element.tagName + '[' + (ix + 1) + ']';" +
            "    if (sibling.nodeType === 1 && sibling.tagName === element.tagName)" +
            "      ix++;" +
            "  }" +
            "}" +
            "return getPathTo(arguments[0]);", element);
    }
}

