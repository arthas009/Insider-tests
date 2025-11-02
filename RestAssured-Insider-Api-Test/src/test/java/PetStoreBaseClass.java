
import Utility.YamlReader;
import listeners.ExtentTestManager;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

/**
 * Class PetStoreBaseClass
 * Base class for Petstore API tests
 */
public class PetStoreBaseClass {
    public YamlReader configurationReader;
    private String PETSTORE_API_URL;

    /**
     * Constructor for class PetStoreBaseClass
     */
    public PetStoreBaseClass() {
        configurationReader = new YamlReader("Configuration/configuration.yaml");
        this.PETSTORE_API_URL = configurationReader.getVariable("PETSTORE_URL");
    }

    /**
     * beforeMethod
     * Initialize ExtentReports test before each test method
     */
    @BeforeMethod
    public void beforeMethod(Method method) {
        try {
            // Get test description from @Test annotation if available
            String testName = method.getName();
            String testDesc = "";

            if (method.isAnnotationPresent(org.testng.annotations.Test.class)) {
                org.testng.annotations.Test testAnnotation = method.getAnnotation(org.testng.annotations.Test.class);
                testDesc = testAnnotation.description();
            }

            ExtentTestManager.startTest(testName, testDesc);
        } catch (Exception e) {
            // If ExtentReports initialization fails, continue without it
            System.out.println("Warning: Could not initialize ExtentReports: " + e.getMessage());
        }
    }

    /**
     * getPetStoreApiUrl
     * Gets Petstore API URL which is read from configuration.yaml
     *
     * @return Petstore API URL
     */
    public String getPetStoreApiUrl() {
        return PETSTORE_API_URL;
    }
}

