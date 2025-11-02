package Resources.POM.Interfaces;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * ICommonMethods
 * Comprehensive interface for CommonMethods class
 * Extends IElementInteractions and adds utility methods
 */
public interface ICommonMethods extends IElementInteractions {

    /**
     * selectFromList
     * Selects an option from a dropdown by visible text
     * @param element Dropdown element locator
     * @param text Visible text to select
     */
    void selectFromList(By element, String text);

    /**
     * clickBody
     * Clicks on the body of the page to remove focus from elements
     */
    void clickBody();

    /**
     * closeAllTabs
     * Closes all browser tabs except the original one and switches back to original
     */
    void closeAllTabs();

    /**
     * imageExists
     * Checks if an image element is properly loaded
     * @param image WebElement representing an image
     * @return true if image is loaded, false otherwise
     */
    boolean imageExists(WebElement image);

    /**
     * verifyCurrentURLContains
     * Verifies if the current URL contains a specific fragment
     * @param urlFragment Fragment to check in the current URL
     * @return true if current URL contains the fragment, false otherwise
     */
    boolean verifyCurrentURLContains(String urlFragment);

    /**
     * generateXPATH
     * Generates XPath for a given WebElement
     * @param childElement WebElement to generate XPath for
     * @return Generated XPath string
     */
    String generateXPATH(WebElement childElement);

    /**
     * waitUntilElementIsVisible
     * Waits until an element is visible
     * @param element Element locator
     * @return true if element becomes visible, false otherwise
     */
    boolean waitUntilElementIsVisible(By element);

    /**
     * waitUntilElementIsVisibleAndClickable
     * Waits until an element is both visible and clickable
     * @param element Element locator
     * @return true if element becomes visible and clickable, false otherwise
     */
    boolean waitUntilElementIsVisibleAndClickable(By element);

    /**
     * waitUntilElementIsVisibleAndClickable
     * Waits until an element is both visible and clickable using XPath string
     * @param element_xpath XPath string of element
     * @return true if element becomes visible and clickable, false otherwise
     */
    boolean waitUntilElementIsVisibleAndClickable(String element_xpath);

    /**
     * waitUntilElementInvisible
     * Waits until an element becomes invisible
     * @param element Element locator
     * @return true if element becomes invisible, false otherwise
     */
    boolean waitUntilElementInvisible(By element);
}

