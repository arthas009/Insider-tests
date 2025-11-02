package Resources.POM.PageObjects;

import Resources.POM.Common.CommonMethods;
import Resources.POM.Interfaces.IQualityAssurancePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * QualityAssurancePage
 * This class represents the Quality Assurance careers page of Insider website
 * Contains locators and methods for accessing QA job listings
 */
public class QualityAssurancePage implements IQualityAssurancePage {
    private final WebDriver driver;
    private final CommonMethods commonMethods;

    // Locators for QA page elements
    private final By seeAllQAJobsButton = By.xpath("//a[contains(text(),'See all QA jobs')]");

    /**
     * Constructor for QualityAssurancePage
     * @param driver WebDriver instance
     * @param commonMethods CommonMethods instance for reusable operations
     */
    public QualityAssurancePage(WebDriver driver, CommonMethods commonMethods) {
        this.driver = driver;
        this.commonMethods = commonMethods;
    }

    /**
     * clickSeeAllQAJobs
     * Clicks the "See all QA jobs" button to navigate to open positions
     * @return OpenPositionsPage instance
    @Override
     */
    public void clickSeeAllQAJobs() {
        commonMethods.clickElement(seeAllQAJobsButton);
    }
}

