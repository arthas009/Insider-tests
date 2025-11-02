package Resources.POM.Interfaces;

/**
 * ICareersPage
 * Interface defining the contract for CareersPage operations
 */
public interface ICareersPage {

    /**
     * isLocationsBlockDisplayed
     * Checks if the Locations block is visible on the page
     * @return true if Locations block is displayed, false otherwise
     */
    boolean isLocationsBlockDisplayed();

    /**
     * isTeamsBlockDisplayed
     * Checks if the Teams block is visible on the page
     * @return true if Teams block is displayed, false otherwise
     */
    boolean isTeamsBlockDisplayed();

    /**
     * isLifeAtInsiderBlockDisplayed
     * Checks if the Life at Insider block is visible on the page
     * @return true if Life at Insider block is displayed, false otherwise
     */
    boolean isLifeAtInsiderBlockDisplayed();

    /**
     * navigateToQAPage
     * Navigates directly to the Quality Assurance careers page
     * @return QualityAssurancePage instance
     */
    void navigateToQAPage();
}

