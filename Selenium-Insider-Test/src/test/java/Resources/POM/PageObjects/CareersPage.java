package Resources.POM.PageObjects;

import Resources.POM.Common.CommonMethods;
import Resources.POM.Interfaces.ICareersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * CareersPage
 * This class represents the Careers page of Insider website
 * Contains locators and methods for interacting with career-related elements
 */
public class CareersPage implements ICareersPage {
    private final WebDriver driver;
    private final CommonMethods commonMethods;

    // Locators for career page sections
    private final By locationsBlock = By.xpath("//section[@id='career-our-location']");
    private final By teamsBlock = By.xpath("//section[@id = 'career-find-our-calling']//h3[normalize-space() = 'Find your calling']");
    private final By lifeAtInsiderBlock = By.xpath("//section[contains(@class, 'elementor-section')]//h2[contains(text(), 'Life at Insider')]");

    /**
     * Constructor for CareersPage
     * @param driver WebDriver instance
     * @param commonMethods CommonMethods instance for reusable operations
     */
    public CareersPage(WebDriver driver, CommonMethods commonMethods) {
        this.driver = driver;
        this.commonMethods = commonMethods;
    }

    /**
     * isLocationsBlockDisplayed
     * Checks if the Locations block is visible on the page
     * @return true if Locations block is displayed, false otherwise
    @Override
     */
    public boolean isLocationsBlockDisplayed() {
        return commonMethods.waitUntilElementIsVisible(locationsBlock);
    }

    /**
     * isTeamsBlockDisplayed
     * Checks if the Teams block is visible on the page
     * @return true if Teams block is displayed, false otherwise
    @Override
     */
    public boolean isTeamsBlockDisplayed() {
        return commonMethods.waitUntilElementIsVisible(teamsBlock);
    }

    /**
     * isLifeAtInsiderBlockDisplayed
     * Checks if the Life at Insider block is visible on the page
     * @return true if Life at Insider block is displayed, false otherwise
    @Override
     */
    public boolean isLifeAtInsiderBlockDisplayed() {
        return commonMethods.waitUntilElementIsVisible(lifeAtInsiderBlock);
    }

    /**
     * navigateToQAPage
     * Navigates directly to the Quality Assurance careers page
     * @return QualityAssurancePage instance
    @Override
     */
    public void navigateToQAPage() {
        driver.get("https://useinsider.com/careers/quality-assurance/");
    }
}

