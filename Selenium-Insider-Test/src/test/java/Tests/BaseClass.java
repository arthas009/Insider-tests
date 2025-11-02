package Tests;

import Resources.POM.Common.CommonMethods;
import Resources.POM.PageObjects.CareersPage;
import Resources.POM.PageObjects.HomePage;
import Resources.POM.PageObjects.OpenPositionsPage;
import Resources.POM.PageObjects.QualityAssurancePage;
import Resources.Utility.CustomDrivers.CustomChromeDriver;
import Resources.Utility.CustomDrivers.CustomEdgeDriver;
import Resources.Utility.CustomDrivers.CustomFirefoxDriver;
import Resources.Utility.ScreenshotHandler;
import Resources.Utility.YamlReader;
import org.openqa.selenium.WebDriver;

/**
 * BaseClass
 * Base class for test classes providing common functionality
 * Provides driver management, configuration reading, and page object initialization
 */
public class BaseClass {

    private final String configurationFilePath = "src/test/resources/configuration.yaml";

    protected WebDriver driver;

    protected HomePage homePage;
    protected CareersPage careersPage;
    protected OpenPositionsPage openPositionsPage;
    protected QualityAssurancePage qualityAssurancePage;

    protected CommonMethods commonMethods;
    protected ScreenshotHandler screenshotHandler;

    protected String testingMainURL;
    protected String browserType;
    protected YamlReader configurationReader;

    /**
     * Default constructor
     * Reads browser and URL from configuration.yaml
     */
    protected BaseClass(){
        // Read configuration
        configurationReader = new YamlReader(configurationFilePath);
        browserType = configurationReader.getString("BROWSER");
        testingMainURL = configurationReader.getString("BASE_URL");

        initializeDriver(browserType, testingMainURL);
    }

    /**
     * Parameterized constructor
     * Allows overriding browser from suite parameters
     * @param browser Browser type from suite XML (can be null to use config)
     */
    protected BaseClass(String browser) {
        // Read configuration
        configurationReader = new YamlReader(configurationFilePath);

        // Use parameter if provided, otherwise use config
        browserType = (browser != null && !browser.isEmpty()) ? browser : configurationReader.getString("BROWSER");
        testingMainURL = configurationReader.getString("BASE_URL");

        initializeDriver(browserType, testingMainURL);
    }

    /**
     * initializeDriver
     * Initializes the WebDriver based on browser type and base URL
     * @param browser Browser type (Chrome, Firefox, Edge)
     * @param baseURL Base URL for testing
     */
    protected void initializeDriver(String browser, String baseURL) {
        browserType = browser;
        testingMainURL = baseURL;

        // Initialize browser based on parameter
        switch (browserType) {
            case "Firefox":
                String firefoxBinaryPath = configurationReader.getString("FIREFOX_BINARY_PATH");
                driver = new CustomFirefoxDriver(firefoxBinaryPath).getDriver();
                break;
            case "Edge":
                driver = new CustomEdgeDriver().getDriver();
                break;
            default:
                driver = new CustomChromeDriver().getDriver();
                break;
        }

        // Initialize common utilities and page objects
        commonMethods = new CommonMethods(driver);
        homePage = new HomePage(driver, commonMethods);
        openPositionsPage = new OpenPositionsPage(driver,commonMethods);
        qualityAssurancePage = new QualityAssurancePage(driver,commonMethods);
        careersPage = new CareersPage(driver,commonMethods);

        screenshotHandler = new ScreenshotHandler();
        driver.get(testingMainURL);
    }

    /**
     * getTestingMainURL
     * Gets the base URL for testing
     * @return The base URL from configuration
     */
    public String getTestingMainURL() {
        return testingMainURL;
    }

    /**
     * getDriver
     * Gets the WebDriver instance
     * @return WebDriver instance
     */
    public WebDriver getDriver() {
        return driver;
    }

    /**
     * getCommonMethods
     * Gets the CommonMethods instance
     * @return CommonMethods instance
     */
    public CommonMethods getCommonMethods() {
        return commonMethods;
    }

    /**
     * getHomePage
     * Gets the HomePage instance
     * @return HomePage instance
     */
    public HomePage getHomePage() {
        return homePage;
    }
}
