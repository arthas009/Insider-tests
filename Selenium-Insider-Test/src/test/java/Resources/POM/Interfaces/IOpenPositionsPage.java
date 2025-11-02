package Resources.POM.Interfaces;

import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * IOpenPositionsPage
 * Interface defining the contract for OpenPositionsPage operations
 */
public interface IOpenPositionsPage {

    /**
     * filterByLocation
     * Filters job listings by the specified location
     * @param location Location name to filter by (e.g., "Istanbul, Turkey")
     */
    void filterByLocation(String location);

    /**
     * filterByDepartment
     * Filters job listings by the specified department
     * @param department Department name to filter by (e.g., "Quality Assurance")
     */
    void filterByDepartment(String department);

    /**
     * waitForJobsToLoad
     * Waits for the jobs list to be visible and loaded
     */
    void waitForJobsToLoad();

    /**
     * areJobsPresent
     * Checks if any jobs are displayed in the list
     * @return true if jobs are present, false otherwise
     */
    boolean areJobsPresent();

    /**
     * getAllJobs
     * Gets all job listing elements from the page
     * @return List of WebElement representing job listings
     */
    List<WebElement> getAllJobs();

    /**
     * getJobPosition
     * Extracts the position title from a job element
     * @param job WebElement representing a job listing
     * @return Position title as String
     */
    String getJobPosition(WebElement job);

    /**
     * getJobDepartment
     * Extracts the department from a job element
     * @param job WebElement representing a job listing
     * @return Department name as String
     */
    String getJobDepartment(WebElement job);

    /**
     * getJobLocation
     * Extracts the location from a job element
     * @param job WebElement representing a job listing
     * @return Location as String
     */
    String getJobLocation(WebElement job);

    /**
     * clickViewRole
     * Clicks the "View Role" button for a specific job
     * Opens the job application in a new tab
     * @param job WebElement representing a job listing
     */
    void clickViewRole(WebElement job);

    /**
     * switchToNewTab
     * Switches to the newly opened tab (Lever application page)
     */
    void switchToNewTab();

    /**
     * isLeverPageOpened
     * Checks if the current page is the Lever application form page
     * @return true if URL contains "lever.co", false otherwise
     */
    boolean isLeverPageOpened();
}
