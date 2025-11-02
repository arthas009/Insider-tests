package Resources.POM.PageObjects;

import Resources.POM.Common.CommonMethods;
import Resources.POM.Interfaces.IHomePage;
import Resources.Utility.YamlReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * HomePage
 * This class is used to keep functions and locators about web elements about main page
 * It also has a default Fluent wait which is used by itself and child classes to wait elements to be visible.
 * Fluent wait has 45 second timeout and polls every second
 */
public class HomePage implements IHomePage {
    protected String testOutputDirectory;
    private WebDriver driver;
    private CommonMethods commonMethods;
    private By cookieAcceptButton = By.id("wt-cli-accept-all-btn");

    // Locators for Insider website navigation
    private By insiderLogo = By.xpath("//a[@id='navigation-logo' or contains(@class, 'navbar-brand')]");
    private By careersLink = By.xpath("//a[contains(text(),'Careers') and contains(@href, 'careers')]");
    private By companyMenu = By.xpath("//a[contains(text(),'Company')]/..");
    /**
     * Constructor of HomePage
     *
     * @param driver: Driver instance to keep
     */
    public HomePage(WebDriver driver, CommonMethods commonMethods) {
        this.driver = driver;
        this.commonMethods = commonMethods;
        YamlReader configurationReader = new YamlReader("src/test/resources/configuration.yaml");
        testOutputDirectory = configurationReader.getString("TEST_OUTPUT_DIRECTORY");
    }

    /**
     * acceptCookie
     * Clicks on accept button when Accept Cookie window is shown
    @Override
     */
    public void acceptCookie() {
        commonMethods.clickElement(cookieAcceptButton);
    }

    /**
     * navigateToHomePage
     * Navigates to the Insider home page
    @Override
     */
    public void navigateToHomePage(String url) {
        driver.get(url);
    }

    /**
     * isHomePageOpened
     * Verifies that the Insider home page is opened by checking for the logo
     * @return true if home page is opened, false otherwise
    @Override
     */
    public boolean isHomePageOpened() {
        return commonMethods.waitUntilElementIsVisible(insiderLogo);
    }

    /**
     * clickCompanyMenu
     * Clicks on the Company menu in the navigation bar
    @Override
     */
    public void hoverCompanyMenu() {
        commonMethods.waitUntilElementIsVisibleAndClickable(companyMenu);
        commonMethods.hoverElement(companyMenu);
    }

    /**
     * clickCareersLink
     * Clicks on the Careers link and returns CareersPage instance
     * @return CareersPage instance
    @Overrides
     */
    public void clickCareersLink() {
        commonMethods.clickElement(careersLink);
    }

}
