# Selenium Insider Test - Complete Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Architecture & Design Patterns](#architecture--design-patterns)
3. [Project Structure](#project-structure)
4. [Configuration Management](#configuration-management)
5. [Dependencies & Technologies](#dependencies--technologies)
6. [Core Components](#core-components)
7. [Page Object Model (POM)](#page-object-model-pom)
8. [Test Implementation](#test-implementation)
9. [Test Execution](#test-execution)
10. [Reporting & Screenshots](#reporting--screenshots)
11. [Cross-Browser Testing](#cross-browser-testing)
12. [Best Practices & Patterns](#best-practices--patterns)
13. [Setup & Installation](#setup--installation)
14. [Troubleshooting](#troubleshooting)
15. [Future Enhancements](#future-enhancements)

---

## Project Overview

### Purpose
This is a comprehensive Selenium WebDriver test automation framework designed to test the Insider company website's career pages. The framework specifically validates the end-to-end flow of browsing Quality Assurance job positions on the Insider website.

### Test Scope
The framework automates the following test scenarios:
1. **Home Page Verification**: Verifies the Insider homepage loads correctly
2. **Careers Page Navigation**: Navigates to the Careers page and validates key sections
3. **QA Jobs Filtering**: Filters Quality Assurance positions by location and department
4. **Job Details Validation**: Validates all jobs meet the specified criteria
5. **Application Redirect**: Verifies redirection to the Lever application page

### Technology Stack
- **Language**: Java 16
- **Test Framework**: TestNG 7.7.0
- **Automation Tool**: Selenium WebDriver 4.5.0
- **Build Tool**: Maven
- **Configuration**: YAML (SnakeYAML 1.33)
- **Browser Management**: WebDriverManager 6.3.2
- **Supported Browsers**: Chrome, Firefox, Edge

---

## Architecture & Design Patterns

### Design Patterns Used

#### 1. **Page Object Model (POM)**
The project implements a comprehensive Page Object Model pattern where each web page is represented as a Java class:
- Encapsulates page elements and interactions
- Improves maintainability and reusability
- Reduces code duplication
- Separates test logic from page-specific code

#### 2. **Interface-Based Design**
All page objects and utility classes implement interfaces:
- **Benefit**: Allows for multiple implementations and easy mocking
- **Benefit**: Enforces contract-based programming
- **Examples**: `IHomePage`, `ICareersPage`, `ICommonMethods`, etc.

#### 3. **Factory Pattern (Custom Drivers)**
Browser driver creation uses a factory-like approach:
- Abstract `DriverClass` provides the base contract
- Concrete implementations: `CustomChromeDriver`, `CustomFirefoxDriver`, `CustomEdgeDriver`
- Centralized driver configuration and options

#### 4. **Facade Pattern (CommonMethods)**
The `CommonMethods` class provides a simplified interface to complex Selenium operations:
- Hides complexity of WebDriver interactions
- Provides retry logic for stale element exceptions
- Centralized wait mechanisms

#### 5. **Strategy Pattern (Wait Strategies)**
`CustomWait` encapsulates different wait strategies:
- Wait until visible
- Wait until clickable
- Wait until invisible
- Configurable timeout and polling intervals

### Architectural Layers

```
┌─────────────────────────────────────────┐
│         Test Layer                       │
│  (InsiderCareersTest, BaseClass)        │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│      Page Object Layer                   │
│  (HomePage, CareersPage, etc.)          │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│    Utility/Helper Layer                  │
│  (CommonMethods, CustomWait, etc.)      │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│    Infrastructure Layer                  │
│  (Custom Drivers, Config, Reports)      │
└─────────────────────────────────────────┘
```

---

## Project Structure

```
Selenium-Insider-Test/
│
├── pom.xml                          # Maven configuration and dependencies
├── BrowserDrivers/                  # Browser driver storage (optional with WebDriverManager)
│   └── README.md
│
├── src/test/
│   ├── java/
│   │   ├── Tests/                   # Test classes
│   │   │   ├── BaseClass.java      # Base test class with setup/teardown
│   │   │   └── InsiderCareersTest.java # Main test implementation
│   │   │
│   │   └── Resources/
│   │       ├── POM/                 # Page Object Model components
│   │       │   ├── Common/
│   │       │   │   └── CommonMethods.java # Common utility methods
│   │       │   │
│   │       │   ├── Interfaces/      # Interface definitions
│   │       │   │   ├── ICareersPage.java
│   │       │   │   ├── ICommonMethods.java
│   │       │   │   ├── ICustomWait.java
│   │       │   │   ├── IElementInteractions.java
│   │       │   │   ├── IHomePage.java
│   │       │   │   ├── IOpenPositionsPage.java
│   │       │   │   └── IQualityAssurancePage.java
│   │       │   │
│   │       │   └── PageObjects/     # Page object implementations
│   │       │       ├── CareersPage.java
│   │       │       ├── HomePage.java
│   │       │       ├── OpenPositionsPage.java
│   │       │       ├── PageHeader.java
│   │       │       └── QualityAssurancePage.java
│   │       │
│   │       └── Utility/             # Utility classes
│   │           ├── CustomDrivers/   # Custom browser driver implementations
│   │           │   ├── CustomChromeDriver.java
│   │           │   ├── CustomEdgeDriver.java
│   │           │   ├── CustomFirefoxDriver.java
│   │           │   └── DriverClass.java
│   │           │
│   │           ├── CustomWait/      # Custom wait implementations
│   │           │   └── CustomWait.java
│   │           │
│   │           ├── ScreenshotHandler.java # Screenshot utility
│   │           └── YamlReader.java        # YAML configuration reader
│   │
│   └── resources/
│       ├── configuration.yaml        # Test configuration file
│       └── insider-suite.xml         # TestNG suite definition
│
├── target/                          # Maven build output
│   ├── generated-test-sources/
│   └── test-classes/
│
└── test-output/                     # Test execution output
    ├── emailable-report.html        # TestNG HTML report
    └── Screenshots/                 # Test screenshots (organized by timestamp)
        └── Test - DD MM YYYY-HH MM SS/
```

---

## Configuration Management

### configuration.yaml

Location: `src/test/resources/configuration.yaml`

```yaml
BASE_URL: https://useinsider.com/
BROWSER: Chrome
TEST_OUTPUT_DIRECTORY: test-output
FIREFOX_BINARY_PATH: C:\\Program Files\\Mozilla Firefox\\firefox.exe
ELEMENT_VISIBLE_TIMEOUT: 10000      # milliseconds
ELEMENT_VISIBLE_POLLING: 1000       # milliseconds
```

#### Configuration Parameters

| Parameter | Description | Default Value |
|-----------|-------------|---------------|
| `BASE_URL` | The base URL of the application under test | https://useinsider.com/ |
| `BROWSER` | Default browser to use (Chrome/Firefox/Edge) | Chrome |
| `TEST_OUTPUT_DIRECTORY` | Directory for test outputs and screenshots | test-output |
| `FIREFOX_BINARY_PATH` | Path to Firefox executable | C:\\Program Files\\Mozilla Firefox\\firefox.exe |
| `ELEMENT_VISIBLE_TIMEOUT` | Maximum wait time for elements (ms) | 10000 |
| `ELEMENT_VISIBLE_POLLING` | Polling interval for element checks (ms) | 1000 |

### insider-suite.xml

Location: `src/test/resources/insider-suite.xml`

This TestNG suite file defines parallel test execution across multiple browsers:

```xml
<suite name="Insider Careers Test Suite" parallel="tests" thread-count="2">
    <listeners>
        <listener class-name="Resources.Utility.ScreenshotHandler"/>
    </listeners>

    <!-- Chrome Test -->
    <test name="Insider Careers Test - Chrome">
       <parameter name="browser" value="Chrome"/>
       <classes>
           <class name="Tests.InsiderCareersTest">
               <methods>
                   <include name="testInsiderCareersFullFlow"/>
               </methods>
           </class>
       </classes>
   </test>

    <!-- Edge Test -->
    <test name="Insider Careers Test - Edge">
        <parameter name="browser" value="Edge"/>
        <classes>
            <class name="Tests.InsiderCareersTest">
                <methods>
                    <include name="testInsiderCareersFullFlow"/>
                </methods>
            </class>
        </classes>
    </test>
</suite>
```

**Features:**
- **Parallel Execution**: Runs 2 browsers simultaneously
- **Browser Parameters**: Overrides configuration.yaml browser setting
- **Test Listeners**: Automatic screenshot capture on failure
- **Selective Test Execution**: Can include/exclude specific test methods

---

## Dependencies & Technologies

### Maven Dependencies (pom.xml)

#### Core Dependencies

1. **Selenium WebDriver 4.5.0**
   ```xml
   <dependency>
       <groupId>org.seleniumhq.selenium</groupId>
       <artifactId>selenium-api</artifactId>
       <version>4.5.0</version>
   </dependency>
   ```
   - Core Selenium API for browser automation
   - Includes Chrome, Firefox, and Edge driver support

2. **TestNG 7.7.0**
   ```xml
   <dependency>
       <groupId>org.testng</groupId>
       <artifactId>testng</artifactId>
       <version>7.7.0</version>
   </dependency>
   ```
   - Test framework for organizing and executing tests
   - Provides annotations, assertions, and reporting

3. **WebDriverManager 6.3.2**
   ```xml
   <dependency>
       <groupId>io.github.bonigarcia</groupId>
       <artifactId>webdrivermanager</artifactId>
       <version>6.3.2</version>
   </dependency>
   ```
   - Automatic browser driver management
   - No need for manual driver downloads

#### Configuration Dependencies

4. **SnakeYAML 1.33**
   ```xml
   <dependency>
       <groupId>org.yaml</groupId>
       <artifactId>snakeyaml</artifactId>
       <version>1.33</version>
   </dependency>
   ```
   - Parses YAML configuration files

#### Utility Dependencies

5. **Apache Commons Lang3 3.13.0**
   ```xml
   <dependency>
       <groupId>org.apache.commons</groupId>
       <artifactId>commons-lang3</artifactId>
       <version>3.13.0</version>
   </dependency>
   ```
   - String utilities and helper functions

6. **Commons IO 2.11.0**
   ```xml
   <dependency>
       <groupId>commons-io</groupId>
       <artifactId>commons-io</artifactId>
       <version>2.11.0</version>
   </dependency>
   ```
   - File and stream utilities

7. **JSoup 1.15.3**
   ```xml
   <dependency>
       <groupId>org.jsoup</groupId>
       <artifactId>jsoup</artifactId>
       <version>1.15.3</version>
   </dependency>
   ```
   - HTML parsing and manipulation

8. **JavaMail 1.6.2**
   ```xml
   <dependency>
       <groupId>com.sun.mail</groupId>
       <artifactId>javax.mail</artifactId>
       <version>1.6.2</version>
   </dependency>
   ```
   - Email functionality (for potential test result notifications)

---

## Core Components

### 1. YamlReader

**Location**: `Resources.Utility.YamlReader`

**Purpose**: Reads and parses YAML configuration files.

```java
public class YamlReader {
    static Map<String, Object> yamlMaps;
    
    public YamlReader(String path) {
        // Loads YAML file into map
    }
    
    public String getString(String varName) {
        // Returns string value
    }
    
    public int getInt(String varName) {
        // Returns integer value
    }
}
```

**Usage Example**:
```java
YamlReader config = new YamlReader("src/test/resources/configuration.yaml");
String baseUrl = config.getString("BASE_URL");
int timeout = config.getInt("ELEMENT_VISIBLE_TIMEOUT");
```

---

### 2. CustomWait

**Location**: `Resources.Utility.CustomWait.CustomWait`

**Purpose**: Provides flexible and configurable wait mechanisms for web elements.

**Key Features**:
- Fluent Wait implementation
- Configurable timeout and polling from YAML
- Automatic screenshot on timeout
- Ignores `NoSuchElementException` during polling

**Methods**:

```java
// Wait for element to be visible
public boolean waitUntilElementIsVisible(By element)

// Wait for element to be visible and clickable
public boolean waitUntilElementIsVisibleAndClickable(By element)
public boolean waitUntilElementIsVisibleAndClickable(String xPath)

// Wait for element to become invisible
public boolean waitUntilElementIsInvisible(By element)
```

**Configuration**:
```java
// From configuration.yaml
timeout = 10000 ms (10 seconds)
polling = 1000 ms (1 second)
```

**Error Handling**:
- On timeout, captures screenshot
- Logs error message to TestNG Reporter
- Returns `false` to allow graceful test failure

---

### 3. CommonMethods

**Location**: `Resources.POM.Common.CommonMethods`

**Purpose**: Centralized utility class for common Selenium operations.

**Implements**: `ICommonMethods` (which extends `IElementInteractions`)

**Key Methods**:

#### Element Interaction Methods

```java
// Input text into element
void inputText(By element, String text)

// Click element with retry logic for stale elements
void clickElement(By element)
void clickElement(WebElement element)

// Click body then element (for focus management)
void clickBodyAndElement(By element)

// Hover over element
void hoverElement(By element)
void hoverElement(WebElement element)

// Scroll element into view
void bringElementIntoView(By element)
void bringElementIntoView(WebElement element)
```

#### Validation Methods

```java
// Check if element exists in DOM
boolean verifyElementExists(By element)

// Verify URL contains fragment
boolean verifyCurrentURLContains(String urlFragment)

// Check if image is loaded
boolean imageExists(WebElement image)
```

#### Utility Methods

```java
// Get element text
String getElementText(By element)

// Select from dropdown by visible text
void selectFromList(By element, String text)

// Generate XPath for WebElement
String generateXPATH(WebElement element)

// Window management
void closeAllTabs()
void clickBody()
```

#### Wait Methods (Delegated to CustomWait)

```java
boolean waitUntilElementIsVisible(By element)
boolean waitUntilElementIsVisibleAndClickable(By element)
boolean waitUntilElementIsVisibleAndClickable(String element_xpath)
boolean waitUntilElementInvisible(By element)
```

---

### 4. ScreenshotHandler

**Location**: `Resources.Utility.ScreenshotHandler`

**Purpose**: Captures screenshots on test failures.

**Features**:
- Automatic screenshot on test failure
- Organizes screenshots by test run timestamp
- Uses TestNG listener pattern
- Configurable output directory

**Directory Structure**:
```
test-output/Screenshots/
└── Test - 30 10 2025-05 14 52/
    ├── 30 10 2025-05 14 55.png
    └── 30 10 2025-05 14 58.png
```

**Usage**:
```java
// In test class
@AfterMethod
public void teardownTest(ITestResult result) {
    if (result.getStatus() == ITestResult.FAILURE) {
        screenshotHandler.screenshotError(driver);
    }
}
```

---

### 5. Custom Driver Classes

**Location**: `Resources.Utility.CustomDrivers`

**Purpose**: Encapsulate browser-specific configurations and options.

#### Base Class: DriverClass

```java
public abstract class DriverClass {
    protected WebDriver customDriver;
    public abstract WebDriver getDriver();
}
```

#### CustomChromeDriver

```java
public class CustomChromeDriver extends DriverClass {
    public CustomChromeDriver() {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("enable-automation");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-browser-side-navigation");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        
        super.customDriver = new ChromeDriver(options);
    }
}
```

**Chrome Options Explained**:
- `start-maximized`: Opens browser in maximized window
- `--no-sandbox`: Disables Chrome sandbox (useful in CI/CD)
- `--disable-infobars`: Removes "Chrome is being controlled" infobar
- `--disable-dev-shm-usage`: Prevents shared memory issues in Docker
- `--disable-gpu`: Disables GPU hardware acceleration
- `--remote-allow-origins=*`: Allows remote connections (Selenium 4.x)

#### CustomFirefoxDriver

```java
public class CustomFirefoxDriver extends DriverClass {
    public CustomFirefoxDriver(String binaryPath) {
        WebDriverManager.firefoxdriver().setup();
        
        FirefoxOptions options = new FirefoxOptions();
        FirefoxBinary binary = new FirefoxBinary(new File(binaryPath));
        options.setBinary(binary);
        
        super.customDriver = new FirefoxDriver(options);
        super.customDriver.manage().window().maximize();
    }
}
```

**Features**:
- Custom binary path support
- Automatic window maximization

#### CustomEdgeDriver

```java
public class CustomEdgeDriver extends DriverClass {
    public CustomEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        
        EdgeOptions options = new EdgeOptions();
        options.addArguments("start-maximized");
        options.addArguments("enable-automation");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-infobars");
        
        super.customDriver = new EdgeDriver(options);
    }
}
```

---

## Page Object Model (POM)

### Interface Hierarchy

```
IElementInteractions
       ↑
       |
ICommonMethods
       ↑
       |
    [Used by all Page Objects]
       ↑
       |
    ┌──┴──┬──────┬──────────┐
    |     |      |          |
IHomePage ICareersPage IOpenPositionsPage IQualityAssurancePage
```

### Page Objects

#### 1. HomePage

**File**: `Resources.POM.PageObjects.HomePage`

**Implements**: `IHomePage`

**Purpose**: Represents the Insider home page.

**Locators**:
```java
private By cookieAcceptButton = By.id("wt-cli-accept-all-btn");
private By insiderLogo = By.xpath("//a[@id='navigation-logo' or contains(@class, 'navbar-brand')]");
private By careersLink = By.xpath("//a[contains(text(),'Careers') and contains(@href, 'careers')]");
private By companyMenu = By.xpath("//a[contains(text(),'Company')]/..");
```

**Key Methods**:

```java
// Accept cookie consent banner
public void acceptCookie()

// Navigate to home page
public void navigateToHomePage(String url)

// Verify home page is loaded
public boolean isHomePageOpened()

// Hover over Company menu
public void hoverCompanyMenu()

// Click Careers link
public void clickCareersLink()
```

**Test Flow**:
1. Accept cookies if present
2. Verify logo is visible
3. Hover over Company menu
4. Click Careers link

---

#### 2. CareersPage

**File**: `Resources.POM.PageObjects.CareersPage`

**Implements**: `ICareersPage`

**Purpose**: Represents the Careers page with various career sections.

**Locators**:
```java
private By locationsBlock = By.xpath("//section[@id='career-our-location']");
private By teamsBlock = By.xpath("//section[@id = 'career-find-our-calling']//h3[normalize-space() = 'Find your calling']");
private By lifeAtInsiderBlock = By.xpath("//section[contains(@class, 'elementor-section')]//h2[contains(text(), 'Life at Insider')]");
```

**Key Methods**:

```java
// Verify Locations section is displayed
public boolean isLocationsBlockDisplayed()

// Verify Teams section is displayed
public boolean isTeamsBlockDisplayed()

// Verify Life at Insider section is displayed
public boolean isLifeAtInsiderBlockDisplayed()

// Navigate to Quality Assurance page
public void navigateToQAPage()
```

**Validation Points**:
- ✓ Locations block visible
- ✓ Teams block visible
- ✓ Life at Insider block visible

---

#### 3. QualityAssurancePage

**File**: `Resources.POM.PageObjects.QualityAssurancePage`

**Implements**: `IQualityAssurancePage`

**Purpose**: Represents the Quality Assurance careers page.

**Locators**:
```java
private By seeAllQAJobsButton = By.xpath("//a[contains(text(),'See all QA jobs')]");
```

**Key Methods**:

```java
// Click "See all QA jobs" button
public void clickSeeAllQAJobs()
```

---

#### 4. OpenPositionsPage

**File**: `Resources.POM.PageObjects.OpenPositionsPage`

**Implements**: `IOpenPositionsPage`

**Purpose**: Represents the job listings page with filtering capabilities.

**Locators**:

```java
// Filter dropdowns
private By locationFilterDropdown = By.id("select2-filter-by-location-container");
private By departmentFilterDropdown = By.id("select2-filter-by-department-container");

// Job list container
private By jobsList = By.xpath("//div[contains(@class,'position-location text-large')]");

// Job item elements (relative locators)
private By jobPosition = By.xpath("//p[@class='position-title font-weight-bold']");
private By jobDepartment = By.xpath("//span[@class='position-department text-large font-weight-600 text-primary']");
private By jobLocation = By.xpath("//div[@class='position-location text-large']");
private By viewRoleButton = By.xpath("//a[text()='View Role']");
```

**Key Methods**:

```java
// Filter jobs by location
public void filterByLocation(String location)

// Filter jobs by department
public void filterByDepartment(String department)

// Wait for jobs to load after filtering
public void waitForJobsToLoad()

// Check if jobs are present
public boolean areJobsPresent()

// Get all job listings
public List<WebElement> getAllJobs()

// Extract job details
public String getJobPosition(WebElement job)
public String getJobDepartment(WebElement job)
public String getJobLocation(WebElement job)

// Click View Role button
public void clickViewRole(WebElement job)

// Switch to Lever application tab
public void switchToNewTab()

// Verify Lever page is opened
public boolean isLeverPageOpened()
```

**Filtering Flow**:
1. Click location dropdown
2. Select "Istanbul, Turkiye"
3. Wait for jobs to load
4. Click department dropdown
5. Select "Quality Assurance"
6. Wait for jobs to load

**Validation Flow**:
1. Get all job elements
2. For each job:
   - Extract position, department, location
   - Verify position contains "Quality Assurance"
   - Verify department contains "Quality Assurance"
   - Verify location contains "Istanbul, Turkiye"

---

## Test Implementation

### BaseClass

**File**: `Tests.BaseClass`

**Purpose**: Base class providing common test infrastructure.

**Responsibilities**:
1. Driver initialization
2. Configuration loading
3. Page object initialization
4. Utility class setup

**Constructors**:

```java
// Default constructor - uses configuration.yaml browser
protected BaseClass()

// Parameterized constructor - allows browser override from suite
protected BaseClass(String browser)
```

**Initialization Flow**:

```java
protected void initializeDriver(String browser, String baseURL) {
    // 1. Select browser
    switch (browserType) {
        case "Firefox":
            driver = new CustomFirefoxDriver(firefoxBinaryPath).getDriver();
            break;
        case "Edge":
            driver = new CustomEdgeDriver().getDriver();
            break;
        default:
            driver = new CustomChromeDriver().getDriver();
            break;
    }
    
    // 2. Initialize utilities
    commonMethods = new CommonMethods(driver);
    screenshotHandler = new ScreenshotHandler();
    
    // 3. Initialize page objects
    homePage = new HomePage(driver, commonMethods);
    careersPage = new CareersPage(driver, commonMethods);
    qualityAssurancePage = new QualityAssurancePage(driver, commonMethods);
    openPositionsPage = new OpenPositionsPage(driver, commonMethods);
    
    // 4. Navigate to base URL
    driver.get(testingMainURL);
}
```

**Available Getters**:
```java
public String getTestingMainURL()
public WebDriver getDriver()
public CommonMethods getCommonMethods()
public HomePage getHomePage()
```

---

### InsiderCareersTest

**File**: `Tests.InsiderCareersTest`

**Extends**: `BaseClass`

**Purpose**: Main test class containing test scenarios.

#### Constructor

```java
@Parameters({"browser"})
public InsiderCareersTest(@Optional String browser) {
    super(browser);
}
```
- Accepts browser parameter from TestNG suite
- `@Optional` allows running without suite (uses config default)

#### Test Methods

##### 1. testInsiderCareersFullFlow

**Complete end-to-end test of the careers job search flow.**

```java
@Test
public void testInsiderCareersFullFlow()
```

**Test Steps**:

**Step 1: Verify Home Page**
```java
homePage.acceptCookie();
Assert.assertTrue(homePage.isHomePageOpened(),
    "Home page is not opened - logo is not visible");
```
- Accepts cookie consent
- Verifies Insider logo is visible

**Step 2: Navigate to Careers Page**
```java
homePage.hoverCompanyMenu();
homePage.clickCareersLink();

Assert.assertTrue(careersPage.isLocationsBlockDisplayed(),
    "Locations block is not displayed on Careers page");
Assert.assertTrue(careersPage.isTeamsBlockDisplayed(),
    "Teams block is not displayed on Careers page");
Assert.assertTrue(careersPage.isLifeAtInsiderBlockDisplayed(),
    "Life at Insider block is not displayed on Careers page");
```
- Hovers over Company menu
- Clicks Careers link
- Validates three main sections are displayed

**Step 3: Filter QA Jobs**
```java
careersPage.navigateToQAPage();
qualityAssurancePage.clickSeeAllQAJobs();
Thread.sleep(3000);

openPositionsPage.filterByLocation("Istanbul, Turkiye");
openPositionsPage.waitForJobsToLoad();

openPositionsPage.filterByDepartment("Quality Assurance");
openPositionsPage.waitForJobsToLoad();

Assert.assertTrue(openPositionsPage.areJobsPresent(),
    "No jobs found after applying filters");
```
- Navigates to QA page
- Clicks "See all QA jobs"
- Filters by Istanbul, Turkiye
- Filters by Quality Assurance department
- Verifies jobs are present

**Step 4: Validate Job Details**
```java
List<WebElement> jobs = openPositionsPage.getAllJobs();
Assert.assertFalse(jobs.isEmpty(), "Job list is empty");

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
```
- Retrieves all job elements
- For each job, validates:
  - Position contains "Quality Assurance"
  - Department contains "Quality Assurance"
  - Location contains "Istanbul, Turkiye"
- Logs job details to TestNG report

**Step 5: Verify Lever Redirect**
```java
WebElement firstJob = jobs.get(0);
commonMethods.hoverElement(firstJob);
commonMethods.bringElementIntoView(firstJob);
openPositionsPage.clickViewRole(firstJob);

Assert.assertTrue(openPositionsPage.isLeverPageOpened(),
    "Lever application page is not opened - URL does not contain 'lever.co'");
Reporter.log("Current URL: " + driver.getCurrentUrl(), true);
```
- Hovers over first job
- Scrolls job into view
- Clicks "View Role" button
- Switches to new tab
- Verifies URL contains "lever.co"

##### 2. testInsiderHomePageOnly

**Simple smoke test for home page accessibility.**

```java
@Test
public void testInsiderHomePageOnly() {
    Reporter.log("Testing home page accessibility", true);
    homePage.acceptCookie();
    Assert.assertTrue(homePage.isHomePageOpened(),
        "Home page is not opened");
    Reporter.log("Home page test passed", true);
}
```
- Quick test to verify site is accessible
- Useful for smoke testing

#### Teardown

```java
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
```
- Executes after each test method
- Captures screenshot if test failed
- Closes browser to clean up resources

---

## Test Execution

### Running Tests

#### Option 1: Run from IDE
1. Right-click on `InsiderCareersTest.java`
2. Select "Run 'InsiderCareersTest'"
3. Uses default browser from configuration.yaml

#### Option 2: Run via Maven Command Line

**Run all tests with default browser:**
```bash
mvn clean test
```

**Run with TestNG suite (parallel browsers):**
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/insider-suite.xml
```

**Run specific test method:**
```bash
mvn clean test -Dtest=InsiderCareersTest#testInsiderCareersFullFlow
```

**Run with specific browser (override config):**
```bash
mvn clean test -Dbrowser=Edge
```

#### Option 3: Run TestNG Suite Directly

**From IDE:**
1. Right-click on `insider-suite.xml`
2. Select "Run 'insider-suite.xml'"

**From Command Line:**
```bash
java -cp "target/test-classes;%MAVEN_REPO%\*" org.testng.TestNG src/test/resources/insider-suite.xml
```

### Parallel Execution

The suite is configured for parallel test execution:

```xml
<suite name="Insider Careers Test Suite" parallel="tests" thread-count="2">
```

**Benefits**:
- Faster execution time
- Tests multiple browsers simultaneously
- Better resource utilization

**Considerations**:
- Ensure sufficient system resources
- Each browser instance requires memory
- Screenshots are organized by test run

---

## Reporting & Screenshots

### TestNG Reports

**Location**: `test-output/emailable-report.html`

**Contents**:
- Test suite summary
- Pass/fail status for each test
- Execution time
- Reporter logs from tests
- Stack traces for failures

**Opening the Report**:
```bash
start test-output\emailable-report.html
```

### Screenshots

**Location**: `test-output/Screenshots/`

**Organization**:
```
test-output/Screenshots/
└── Test - 30 10 2025-05 14 52/
    ├── 30 10 2025-05 14 55.png  (failure screenshot 1)
    └── 30 10 2025-05 14 58.png  (failure screenshot 2)
```

**Naming Convention**:
- Folder: `Test - DD MM YYYY-HH MM SS` (test run start time)
- File: `DD MM YYYY-HH MM SS.png` (screenshot capture time)

**When Screenshots are Taken**:
1. Test failure (automatic in `@AfterMethod`)
2. Element wait timeout (automatic in `CustomWait`)
3. Explicit calls to `screenshotHandler.screenshotError(driver)`

### Logging

**TestNG Reporter Logs**:
```java
Reporter.log("Step 1: Verifying Insider home page is opened", true);
```

**Benefits**:
- Appears in emailable report
- Console output (when second parameter is `true`)
- Helps trace test execution flow
- Useful for debugging failures

---

## Cross-Browser Testing

### Supported Browsers

| Browser | Version | Driver Management |
|---------|---------|-------------------|
| Chrome | Latest | WebDriverManager (automatic) |
| Firefox | Latest | WebDriverManager (automatic) |
| Edge | Latest | WebDriverManager (automatic) |

### Browser Configuration

#### Chrome (Default)
- Maximized window
- No infobars
- Sandbox disabled (for CI/CD)
- GPU acceleration disabled
- Remote origins allowed

#### Firefox
- Custom binary path support
- Maximized window
- Gecko driver auto-managed

#### Edge
- Chromium-based Edge
- Similar options to Chrome
- Maximized window

### Switching Browsers

**Method 1: Configuration File**
```yaml
# configuration.yaml
BROWSER: Edge  # Change to Chrome, Firefox, or Edge
```

**Method 2: Suite Parameter**
```xml
<!-- insider-suite.xml -->
<test name="Test Name">
   <parameter name="browser" value="Firefox"/>
   ...
</test>
```

**Method 3: Maven Command**
```bash
mvn clean test -Dbrowser=Firefox
```

### Adding New Browsers

To add support for a new browser (e.g., Safari):

1. **Create Custom Driver Class**:
```java
public class CustomSafariDriver extends DriverClass {
    public CustomSafariDriver() {
        WebDriverManager.safaridriver().setup();
        SafariOptions options = new SafariOptions();
        super.customDriver = new SafariDriver(options);
    }
    
    public WebDriver getDriver() {
        return this.customDriver;
    }
}
```

2. **Update BaseClass**:
```java
switch (browserType) {
    case "Safari":
        driver = new CustomSafariDriver().getDriver();
        break;
    // ... other cases
}
```

3. **Add to Configuration**:
```yaml
BROWSER: Safari
```

---

## Best Practices & Patterns

### 1. Explicit Waits Over Implicit Waits
✅ **Good**: Uses explicit waits through `CustomWait`
```java
commonMethods.waitUntilElementIsVisible(element);
```

❌ **Avoid**: Implicit waits or Thread.sleep
```java
Thread.sleep(3000); // Only when absolutely necessary
```

### 2. Page Object Model
✅ **Good**: Elements and methods encapsulated in page objects
```java
homePage.clickCareersLink();
```

❌ **Avoid**: Direct driver calls in test methods
```java
driver.findElement(By.xpath("...")).click();
```

### 3. Meaningful Assertions
✅ **Good**: Clear assertion messages
```java
Assert.assertTrue(homePage.isHomePageOpened(),
    "Home page is not opened - logo is not visible");
```

❌ **Avoid**: Assertions without messages
```java
Assert.assertTrue(homePage.isHomePageOpened());
```

### 4. Proper Resource Cleanup
✅ **Good**: Cleanup in @AfterMethod
```java
@AfterMethod
public void teardownTest(ITestResult result) {
    if (driver != null) {
        driver.quit();
    }
}
```

### 5. Screenshot on Failure
✅ **Good**: Automatic screenshots
```java
if (result.getStatus() == ITestResult.FAILURE) {
    screenshotHandler.screenshotError(driver);
}
```

### 6. Logging Test Steps
✅ **Good**: Comprehensive logging
```java
Reporter.log("Step 1: Verifying Insider home page is opened", true);
```

### 7. Retry Logic for Stale Elements
✅ **Good**: Built-in retry in CommonMethods
```java
try {
    element.click();
} catch (StaleElementReferenceException e) {
    waitAndRetry();
    element.click();
}
```

### 8. Configuration Externalization
✅ **Good**: YAML configuration
```yaml
BASE_URL: https://useinsider.com/
ELEMENT_VISIBLE_TIMEOUT: 10000
```

### 9. Interface-Based Design
✅ **Good**: Page objects implement interfaces
```java
public class HomePage implements IHomePage
```

### 10. Exception Handling
✅ **Good**: Try-catch with proper logging
```java
try {
    // test steps
} catch (InterruptedException e) {
    e.printStackTrace();
    Assert.fail("Test interrupted: " + e.getMessage());
}
```

---

## Setup & Installation

### Prerequisites

1. **Java Development Kit (JDK) 16 or higher**
   - Download: https://www.oracle.com/java/technologies/downloads/
   - Verify: `java -version`

2. **Apache Maven 3.6+**
   - Download: https://maven.apache.org/download.cgi
   - Verify: `mvn -version`

3. **Supported Browsers**
   - Chrome: Latest version
   - Firefox: Latest version (optional)
   - Edge: Latest version (optional)

4. **IDE (Recommended)**
   - IntelliJ IDEA
   - Eclipse
   - VS Code with Java extensions

### Installation Steps

#### 1. Clone/Download Project
```bash
cd C:\Users\YourName\Desktop
git clone <repository-url>
cd Selenium-Insider-Test
```

#### 2. Install Dependencies
```bash
mvn clean install
```

This will:
- Download all Maven dependencies
- Compile the project
- Run tests (optional: use `mvn clean install -DskipTests` to skip)

#### 3. Configure Firefox (If Using)
Update `configuration.yaml` with correct Firefox path:
```yaml
FIREFOX_BINARY_PATH: C:\\Program Files\\Mozilla Firefox\\firefox.exe
```

#### 4. Verify Setup
```bash
mvn clean test -Dtest=InsiderCareersTest#testInsiderHomePageOnly
```

Should open browser and verify home page loads.

### IDE Setup

#### IntelliJ IDEA

1. **Import Project**:
   - File → Open → Select `pom.xml`
   - Import as Maven project

2. **Configure JDK**:
   - File → Project Structure → Project
   - Set SDK to Java 16

3. **Install TestNG Plugin**:
   - File → Settings → Plugins
   - Search "TestNG" → Install

4. **Run Configuration**:
   - Right-click on test class
   - Run 'InsiderCareersTest'

#### Eclipse

1. **Import Project**:
   - File → Import → Maven → Existing Maven Projects
   - Select project directory

2. **Configure JDK**:
   - Right-click project → Properties → Java Build Path
   - Set JRE to Java 16

3. **Install TestNG Plugin**:
   - Help → Eclipse Marketplace
   - Search "TestNG" → Install

### Troubleshooting Installation

#### Issue: Maven dependencies not downloading
```bash
# Clear Maven cache and re-download
mvn clean install -U
```

#### Issue: WebDriver not found
- WebDriverManager should handle this automatically
- Check internet connection (downloads drivers from GitHub)

#### Issue: Firefox binary not found
```bash
# Update configuration.yaml with correct path
FIREFOX_BINARY_PATH: C:\\Path\\To\\firefox.exe
```

#### Issue: Port already in use
```bash
# Kill existing browser/driver processes
taskkill /F /IM chromedriver.exe
taskkill /F /IM geckodriver.exe
```

---

## Troubleshooting

### Common Issues & Solutions

#### 1. Element Not Found

**Symptoms**:
- `NoSuchElementException`
- Test fails at element interaction

**Solutions**:
```java
// Increase timeout in configuration.yaml
ELEMENT_VISIBLE_TIMEOUT: 15000  // Increase to 15 seconds

// Add explicit wait before interaction
commonMethods.waitUntilElementIsVisible(element);

// Check if element locator is correct
// Try different locator strategies (ID, CSS, XPath)
```

#### 2. Stale Element Reference

**Symptoms**:
- `StaleElementReferenceException`
- Element was found but became stale

**Solutions**:
- Already handled by retry logic in `CommonMethods.clickElement()`
- If persists, re-find element:
```java
List<WebElement> jobs = openPositionsPage.getAllJobs();
for (WebElement job : jobs) {
    // Re-find element if needed
    job = driver.findElement(By.xpath(generateXPath(job)));
}
```

#### 3. Element Click Intercepted

**Symptoms**:
- `ElementClickInterceptedException`
- Another element is overlaying target element

**Solutions**:
```java
// Scroll element into view
commonMethods.bringElementIntoView(element);

// Use JavaScript click as fallback
JavascriptExecutor js = (JavascriptExecutor) driver;
js.executeScript("arguments[0].click();", element);
```

#### 4. Timeout Exceptions

**Symptoms**:
- `TimeoutException`
- Element doesn't appear within timeout

**Solutions**:
```java
// Increase timeout
ELEMENT_VISIBLE_TIMEOUT: 20000

// Check if element is on page
boolean exists = commonMethods.verifyElementExists(element);

// Verify page loaded correctly
String currentUrl = driver.getCurrentUrl();
System.out.println("Current URL: " + currentUrl);
```

#### 5. Browser Not Opening

**Symptoms**:
- Test starts but browser doesn't open
- Driver not found errors

**Solutions**:
```bash
# Update WebDriverManager
mvn clean install -U

# Clear WebDriverManager cache
# Windows: Delete C:\Users\<user>\.m2\repository\webdriver
# Mac/Linux: Delete ~/.m2/repository/webdriver

# Manually specify driver path (if needed)
System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");
```

#### 6. Parallel Test Failures

**Symptoms**:
- Tests pass individually but fail when run in parallel
- Race conditions

**Solutions**:
```xml
<!-- Reduce thread count -->
<suite parallel="tests" thread-count="1">

<!-- Or run sequentially -->
<suite parallel="false">
```

#### 7. Screenshot Not Captured

**Symptoms**:
- Test fails but no screenshot
- Screenshot directory not created

**Solutions**:
```java
// Verify test output directory exists
File directory = new File("test-output/Screenshots");
if (!directory.exists()) {
    directory.mkdirs();
}

// Check @AfterMethod is executing
System.out.println("Teardown executed");
```

#### 8. YAML Configuration Not Loading

**Symptoms**:
- NullPointerException when reading config
- Default values not working

**Solutions**:
```java
// Verify file path is correct
String path = "src/test/resources/configuration.yaml";
File file = new File(path);
System.out.println("File exists: " + file.exists());

// Check YAML syntax
# Ensure proper spacing and no tabs in YAML file
BASE_URL: https://useinsider.com/  # Must have space after colon
```

---

## Future Enhancements

### 1. Enhanced Reporting
- **Allure Reports**: More detailed and visual reports
- **ExtentReports**: Rich HTML reports with screenshots
- **Custom Dashboard**: Real-time test execution dashboard

**Implementation**:
```xml
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-testng</artifactId>
    <version>2.19.0</version>
</dependency>
```

### 2. Continuous Integration
- **Jenkins Integration**: Automated test execution on commit
- **GitHub Actions**: CI/CD pipeline
- **Docker Support**: Containerized test execution

**Example Jenkins Pipeline**:
```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Report') {
            steps {
                publishHTML([reportDir: 'test-output', reportFiles: 'emailable-report.html'])
            }
        }
    }
}
```

### 3. Database Validation
- **Database Queries**: Verify data persistence
- **API Integration**: Validate backend data

### 4. API Testing Integration
- **REST Assured**: Add API testing capabilities
- **Validate Backend**: Verify job postings via API

**Example**:
```java
Response response = RestAssured
    .get("https://api.useinsider.com/careers/jobs?location=Istanbul");
Assert.assertEquals(response.getStatusCode(), 200);
```

### 5. Test Data Management
- **Excel/CSV Data Provider**: External test data
- **Database Test Data**: Dynamic test data from DB
- **Test Data Factories**: Generate test data programmatically

**Example**:
```java
@DataProvider(name = "locations")
public Object[][] locationData() {
    return new Object[][] {
        {"Istanbul, Turkiye"},
        {"London, United Kingdom"},
        {"New York, United States"}
    };
}

@Test(dataProvider = "locations")
public void testMultipleLocations(String location) {
    // Test implementation
}
```

### 6. Performance Monitoring
- **Page Load Times**: Measure and report
- **Element Response Times**: Track slow elements
- **Performance Thresholds**: Fail tests if slow

### 7. Visual Regression Testing
- **Screenshot Comparison**: Detect UI changes
- **Percy.io Integration**: Visual testing platform
- **Applitools Integration**: AI-powered visual testing

### 8. Mobile Testing
- **Appium Integration**: Mobile app testing
- **Responsive Testing**: Different screen sizes
- **Device Farms**: Test on real devices

### 9. Enhanced Logging
- **Log4j Integration**: Structured logging
- **Log Levels**: DEBUG, INFO, WARN, ERROR
- **Log Files**: Separate log files per test run

**Example**:
```xml
<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-core</artifactId>
    <version>2.19.0</version>
</dependency>
```

### 10. Security Testing
- **OWASP ZAP Integration**: Security scanning
- **SSL/TLS Validation**: Certificate checking
- **XSS Testing**: Cross-site scripting validation

### 11. Accessibility Testing
- **aXe Integration**: Accessibility violations
- **WCAG Compliance**: Web accessibility standards
- **Screen Reader Testing**: Assistive technology support

### 12. Advanced Wait Strategies
- **Custom Conditions**: Business-specific waits
- **Intelligent Waits**: AI-based element prediction
- **Network Idle Waits**: Wait for network requests

### 13. Test Parameterization
- **Environment Support**: Dev, QA, Staging, Prod
- **Multi-Language Testing**: Different locales
- **User Roles**: Different user permissions

**Example**:
```yaml
environments:
  dev:
    BASE_URL: https://dev.useinsider.com/
  qa:
    BASE_URL: https://qa.useinsider.com/
  prod:
    BASE_URL: https://useinsider.com/
```

### 14. Retry Failed Tests
- **TestNG Retry Analyzer**: Auto-retry flaky tests
- **Max Retry Count**: Configurable retry attempts

**Implementation**:
```java
public class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount = 0;
    private static final int maxRetryCount = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            return true;
        }
        return false;
    }
}
```

### 15. Email Notifications
- **Test Results Email**: Automatic email on completion
- **Failure Alerts**: Immediate notification on failure
- **HTML Email Reports**: Rich formatted emails

**Using JavaMail (already in dependencies)**:
```java
public void sendEmailReport(String recipient) {
    Properties props = new Properties();
    props.put("mail.smtp.host", "smtp.gmail.com");
    // ... configure and send
}
```

---

## Appendix

### A. Locator Strategies

The project uses various XPath strategies:

**1. Attribute-Based**:
```java
By.xpath("//a[@id='navigation-logo']")
```

**2. Text-Based**:
```java
By.xpath("//a[contains(text(),'Careers')]")
```

**3. Multiple Conditions**:
```java
By.xpath("//a[contains(text(),'Careers') and contains(@href, 'careers')]")
```

**4. Normalize Space** (handles whitespace):
```java
By.xpath("//h3[normalize-space() = 'Find your calling']")
```

**5. Parent Navigation**:
```java
By.xpath("//a[contains(text(),'Company')]/..")
```

### B. TestNG Annotations Reference

| Annotation | Purpose | Example |
|------------|---------|---------|
| `@Test` | Marks method as test | `@Test public void testCase()` |
| `@BeforeMethod` | Runs before each test | Setup per test |
| `@AfterMethod` | Runs after each test | Cleanup per test |
| `@BeforeClass` | Runs once before class | Setup for class |
| `@AfterClass` | Runs once after class | Cleanup for class |
| `@Parameters` | Inject parameters | `@Parameters({"browser"})` |
| `@DataProvider` | Provide test data | Data-driven testing |
| `@Optional` | Optional parameter | `@Optional String browser` |

### C. Maven Commands Reference

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Run specific test class
mvn test -Dtest=InsiderCareersTest

# Run specific test method
mvn test -Dtest=InsiderCareersTest#testInsiderCareersFullFlow

# Skip tests
mvn clean install -DskipTests

# Run with specific suite
mvn test -DsuiteXmlFile=src/test/resources/insider-suite.xml

# Update dependencies
mvn clean install -U

# Generate site with reports
mvn site
```

### D. Git Ignore Recommendations

```.gitignore
# Compiled class files
target/
*.class

# IDE specific files
.idea/
.settings/
.classpath
.project
*.iml

# Test outputs
test-output/
Screenshots/

# Logs
*.log

# OS specific
.DS_Store
Thumbs.db

# Maven
.m2/

# Temporary files
*.tmp
*.bak
```

### E. Version Control Best Practices

**Branch Strategy**:
```
main (production-ready code)
├── develop (integration branch)
│   ├── feature/add-api-tests
│   ├── feature/enhance-reporting
│   └── bugfix/element-timeout
```

**Commit Message Format**:
```
<type>: <subject>

<body>

Types: feat, fix, docs, style, refactor, test, chore
Example:
feat: Add support for Safari browser
- Created CustomSafariDriver class
- Updated BaseClass with Safari switch case
- Added Safari configuration to YAML
```

---

## Conclusion

This documentation provides a comprehensive overview of the Selenium Insider Test automation framework. The framework demonstrates industry best practices including:

✓ **Page Object Model** for maintainability
✓ **Interface-based design** for flexibility  
✓ **Custom wait strategies** for reliability
✓ **Cross-browser support** for coverage
✓ **Detailed reporting** for visibility
✓ **Screenshot capture** for debugging
✓ **Configuration management** for adaptability
✓ **Parallel execution** for efficiency

The framework is production-ready and can be easily extended to cover additional test scenarios, integrate with CI/CD pipelines, and support various testing requirements.

---

**Document Version**: 1.0  
**Last Updated**: November 2, 2025  
**Author**: Test Automation Team  
**Contact**: [Project Repository/Contact Info]

---

## Quick Reference Card

### Most Common Tasks

**Run all tests:**
```bash
mvn clean test
```

**Run specific test:**
```bash
mvn test -Dtest=InsiderCareersTest#testInsiderCareersFullFlow
```

**Change browser:**
```yaml
# configuration.yaml
BROWSER: Edge
```

**View report:**
```bash
start test-output\emailable-report.html
```

**Check screenshots:**
```bash
cd test-output\Screenshots
dir
```

### Key Files

| File | Purpose |
|------|---------|
| `configuration.yaml` | Test configuration |
| `insider-suite.xml` | TestNG suite definition |
| `InsiderCareersTest.java` | Main test class |
| `BaseClass.java` | Test infrastructure |
| `HomePage.java` | Home page POM |
| `OpenPositionsPage.java` | Jobs page POM |

### Support

For issues or questions:
1. Check [Troubleshooting](#troubleshooting) section
2. Review test logs in console
3. Check screenshots in `test-output/Screenshots`
4. Review TestNG report in `test-output/emailable-report.html`

