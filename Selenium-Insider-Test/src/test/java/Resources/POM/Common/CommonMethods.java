package Resources.POM.Common;

import Resources.POM.Interfaces.ICommonMethods;
import Resources.Utility.CustomWait.CustomWait;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.awt.*;
import java.util.List;

/**
 * CommonMethods
 * Comprehensive utility class providing common methods for web element interactions
 * Implements ICommonMethods which extends IElementInteractions
 */
public class CommonMethods implements ICommonMethods {
    private final CustomWait customWait;
    private final WebDriver driver;
    String originalHandle;

    public CommonMethods(WebDriver driver) {
        this.driver = driver;
        this.customWait = new CustomWait(driver);
        this.originalHandle = driver.getWindowHandle();
    }

    /**
     * inputText
     * Inputs text into a web element
     * @param element Element locator
     * @param text Text to input
     */
    @Override
    public void inputText(By element, String text) {
        waitUntilElementIsVisible(element);
        driver.findElement(element).sendKeys(text);
    }

    /**
     * clickElement
     * Clicks on a web element with retry logic for stale element exceptions
     * @param element Element locator
     */
    @Override
    public void clickElement(By element) {
        waitUntilElementIsVisibleAndClickable(element);
        // To avoid stale element exception
        try {
            driver.findElement(element).click();
        } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
            waitUntilElementIsVisibleAndClickable(element);
            driver.findElement(element).click();
        }
    }

    /**
     * clickElement
     * Clicks on a web element with retry logic for stale element exceptions
     * @param element Element locator
     */
    @Override
    public void clickElement(WebElement element) {
        waitUntilElementIsVisibleAndClickable((By.xpath(this.generateXPATH(element))));
        // To avoid stale element exception
        try {
            element.click();
        } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
            waitUntilElementIsVisibleAndClickable((By.xpath(this.generateXPATH(element))));
            element.click();
        }
    }

    /**
     * clickBodyAndElement
     * Clicks body first, then clicks the element to ensure focus
     * @param element Element locator
     */
    @Override
    public void clickBodyAndElement(By element) {
        waitUntilElementIsVisibleAndClickable(element);
        this.clickBody();
        // To avoid stale element exception
        try {
            driver.findElement(element).click();
        } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
            driver.findElement(element).click();
        }
    }

    /**
     * hoverElement
     * Hovers over a web element
     * @param element Element locator
     */
    @Override
    public void hoverElement(By element) {
        Actions action = new Actions(driver);
        this.waitUntilElementIsVisibleAndClickable(element);
        WebElement webElement = driver.findElement(element);
        action.moveToElement(webElement).perform();

    }

    /**
     * hoverElement
     * Hovers over a web element
     * @param el Element locator
     */
    @Override
    public void hoverElement(WebElement el) {
        Actions action = new Actions(driver);
        action.moveToElement(el).perform();
    }

    /**
     * bringElementIntoView
     * Brings a web element into view using JavaScript scrollIntoView
     * @param element Element locator (By)
     */
    @Override
    public void bringElementIntoView(By element) {
        waitUntilElementIsVisible(element);
        WebElement webElement = driver.findElement(element);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", webElement);
    }

    /**
     * bringElementIntoView
     * Brings a web element into view using JavaScript scrollIntoView
     * @param element Element to bring into view (WebElement)
     */
    @Override
    public void bringElementIntoView(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    /**
     * verifyElementExists
     * Checks if an element exists in the DOM
     * @param element Element locator
     * @return true if element exists, false otherwise
     */
    @Override
    public boolean verifyElementExists(By element) {
        return !driver.findElements(element).isEmpty();
    }

    /**
     * getElementText
     * Gets the text content of a web element
     * @param element Element locator
     * @return Text content of the element
     */
    @Override
    public String getElementText(By element) {
        WebElement webElement = driver.findElement(element);
        return webElement.getText();
    }

    /**
     * selectFromList
     * Selects an option from a dropdown by visible text
     * @param element Dropdown element locator
     * @param text Visible text to select
     */
    @Override
    public void selectFromList(By element, String text){
        waitUntilElementIsVisibleAndClickable(element);
        Select dropdown = new Select(driver.findElement(element));
        dropdown.selectByVisibleText(text);
    }

    /**
     * clickBody
     * Clicks on the body of the page to remove focus from elements
     */
    @Override
    public void clickBody() {
        Actions action = new Actions(driver);
        Robot robot = null;

        try {
            robot = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }

        assert robot != null;
        robot.mouseMove(1, 1);
        action.click().build().perform();
    }

    /**
     * verifyCurrentURLContains
     * Verifies if the current URL contains a specific fragment
     * @param urlFragment Fragment to check in the current URL
     * @return true if current URL contains the fragment, false otherwise
     */
    @Override
    public boolean verifyCurrentURLContains(String urlFragment) {
        return driver.getCurrentUrl().contains(urlFragment);
    }

    /**
     * closeAllTabs
     * Closes all browser tabs except the original one and switches back to original
     */
    @Override
    public void closeAllTabs() {
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(originalHandle);
    }

    /**
     * imageExists
     * Checks if an image element is properly loaded
     * @param image WebElement representing an image
     * @return true if image is loaded, false otherwise
     */
    @Override
    public boolean imageExists(WebElement image) {
        return !image.getAttribute("naturalWidth").equals("0");
    }

    /**
     * generateXPATH
     * Generates XPath for a given WebElement
     * @param childElement WebElement to generate XPath for
     * @return Generated XPath string
     */
    @Override
    public String generateXPATH(WebElement childElement) {
        String childTag = childElement.getTagName();
        if (childTag.equals("html")) {
            return "/html[1]";
        }
        WebElement parentElement = childElement.findElement(By.xpath(".."));
        List<WebElement> childrenElements = parentElement.findElements(By.xpath("*"));
        int count = 0;
        for (WebElement childrenElement : childrenElements) {
            String childrenElementTag = childrenElement.getTagName();
            if (childTag.equals(childrenElementTag)) {
                count++;
            }
            if (childElement.equals(childrenElement)) {
                return generateXPATH(parentElement);
            }
        }
        return null;
    }

    /**
     * waitUntilElementIsVisible
     * Waits until an element is visible
     * @param element Element locator
     * @return true if element becomes visible, false otherwise
     */
    @Override
    public boolean waitUntilElementIsVisible(By element) {
        return customWait.waitUntilElementIsVisible(element);
    }

    /**
     * waitUntilElementIsVisibleAndClickable
     * Waits until an element is both visible and clickable
     * @param element Element locator
     * @return true if element becomes visible and clickable, false otherwise
     */
    @Override
    public boolean waitUntilElementIsVisibleAndClickable(By element) {
        return customWait.waitUntilElementIsVisibleAndClickable(element);
    }

    /**
     * waitUntilElementIsVisibleAndClickable
     * Waits until an element is both visible and clickable using XPath string
     * @param element_xpath XPath string of element
     * @return true if element becomes visible and clickable, false otherwise
     */
    @Override
    public boolean waitUntilElementIsVisibleAndClickable(String element_xpath) {
        return customWait.waitUntilElementIsVisibleAndClickable(element_xpath);
    }

    /**
     * waitUntilElementInvisible
     * Waits until an element becomes invisible
     * @param element Element locator
     * @return true if element becomes invisible, false otherwise
     */
    @Override
    public boolean waitUntilElementInvisible(By element) {
        return customWait.waitUntilElementIsInvisible(element);
    }
}
