package Resources.POM.Interfaces;

/**
 * IHomePage
 * Interface defining the contract for HomePage operations
 */

public interface IHomePage {

    /**
     * acceptCookie
     * Clicks on accept button when Accept Cookie window is shown
     */
    void acceptCookie();

    /**
     * navigateToHomePage
     * Navigates to the Insider home page
     * @param url URL to navigate to
     */
    void navigateToHomePage(String url);

    /**
     * isHomePageOpened
     * Verifies that the Insider home page is opened by checking for the logo
     * @return true if home page is opened, false otherwise
     */
    boolean isHomePageOpened();

    /**
     * clickCompanyMenu
     * Clicks on the Company menu in the navigation bar
     */
    void hoverCompanyMenu();

    /**
     * clickCareersLink
     * Clicks on the Careers link and returns CareersPage instance
     * @return CareersPage instance
     */
    void clickCareersLink();
}

