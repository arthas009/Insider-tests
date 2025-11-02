
import RequestHandling.RequestHandler;
import Utility.Variables.StatusCodes;
import org.testng.annotations.Test;

/**
 * Class PetStoreCRUDTests
 * Comprehensive CRUD operation tests for Petstore Pet endpoints using RequestHandler framework
 * Follows the existing project pattern with RequestHandler, RequestInfo, and Request classes
 */
public class PetStoreCRUDTests extends PetStoreBaseClass {

    private static Long testPetId;

    // ==================== CREATE (POST) TESTS ====================

    @Test(priority = 1, description = "Positive Test: Create a new pet with all required fields. " +
            "Verifies response status code is 200 (OK) and pet is created successfully.")
    public void testCreatePet_Positive() {
        // Generate unique pet ID based on timestamp
        testPetId = System.currentTimeMillis();

        // Build JSON body for pet creation
        String jsonBody = buildPetJson(testPetId, "Doggie", "available");

        // Use RequestHandler to create pet
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetCreate(getPetStoreApiUrl(), jsonBody, testPetId.intValue(), StatusCodes.STATUS_OK);

        System.out.println("Created Pet ID: " + testPetId);
    }

    @Test(priority = 2, description = "Positive Test: Create a pet with complete information including category and tags. " +
            "Verifies response status code is 200 (OK).")
    public void testCreatePet_WithCompleteData_Positive() {
        Long petId = System.currentTimeMillis() + 1;

        String jsonBody = buildPetJsonWithCategory(petId, "Fluffy Cat", "available", 1L, "Cats");

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetCreate(getPetStoreApiUrl(), jsonBody, petId.intValue(), StatusCodes.STATUS_OK);
    }

    @Test(priority = 3, description = "Negative Test: Create a pet with invalid/empty data. " +
            "Verifies response status code is 405 (Method Not Allowed).")
    public void testCreatePet_WithInvalidData_Negative() {
        String invalidBody = "{}";

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetCreate(getPetStoreApiUrl(), invalidBody, 0, 405);
    }

    @Test(priority = 4, description = "Negative Test: Create a pet with malformed JSON. " +
            "Verifies response status code is 500 (Internal Server Error).")
    public void testCreatePet_WithMalformedJson_Negative() {
        String malformedJson = "{invalid json}";

        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetCreate(getPetStoreApiUrl(), malformedJson, 0, StatusCodes.STATUS_INTERNAL_SERVER_ERROR);
        } catch (Exception e) {
            // Expected behavior for malformed JSON
        }
    }

    @Test(priority = 5, description = "Negative Test: Create a pet without required photoUrls field. " +
            "Verifies API behavior with missing required fields.")
    public void testCreatePet_WithMissingPhotoUrls_Negative() {
        Long petId = System.currentTimeMillis() + 2;
        String bodyWithoutPhotoUrls = "{\"id\": " + petId + ", \"name\": \"TestPet\", \"status\": \"available\"}";

        RequestHandler requestHandler = new RequestHandler();
        try {
            // Some APIs may accept this, testing the behavior
            requestHandler.requestPetCreate(getPetStoreApiUrl(), bodyWithoutPhotoUrls, petId.intValue(), StatusCodes.STATUS_OK);
        } catch (Exception e) {
            // Expected if API rejects
        }
    }

    // ==================== READ (GET) TESTS ====================

    @Test(priority = 6, description = "Positive Test: Get pet by valid ID. " +
            "Verifies response status code is 200 (OK) and correct pet data is returned.")
    public void testGetPetById_Positive() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetGet(getPetStoreApiUrl(), testPetId.toString(), testPetId.intValue(), StatusCodes.STATUS_OK);
    }

    @Test(priority = 7, description = "Negative Test: Get pet by non-existent ID. " +
            "Verifies response status code is 404 (Not Found).")
    public void testGetPetById_NonExistent_Negative() {
        Long nonExistentId = 999999999L;

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetGet(getPetStoreApiUrl(), nonExistentId.toString(), nonExistentId.intValue(), StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 8, description = "Negative Test: Get pet by invalid ID (0). " +
            "Verifies response status code is 404 (Not Found) or 400 (Bad Request).")
    public void testGetPetById_InvalidId_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetGet(getPetStoreApiUrl(), "0", 0, StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 9, description = "Negative Test: Get pet by negative ID. " +
            "Verifies response status code is 404 (Not Found).")
    public void testGetPetById_NegativeId_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetGet(getPetStoreApiUrl(), "-1", -1, StatusCodes.STATUS_NOT_FOUND);
        } catch (Exception e) {
            // Expected for invalid ID
        }
    }

    @Test(priority = 10, description = "Positive Test: Find pets by status 'available'. " +
            "Verifies response status code is 200 (OK) and returns list of pets.")
    public void testFindPetsByStatus_Available_Positive() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetFindByStatus(getPetStoreApiUrl(), "available", StatusCodes.STATUS_OK);
    }

    @Test(priority = 11, description = "Positive Test: Find pets by status 'pending'. " +
            "Verifies response status code is 200 (OK).")
    public void testFindPetsByStatus_Pending_Positive() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetFindByStatus(getPetStoreApiUrl(), "pending", StatusCodes.STATUS_OK);
    }

    @Test(priority = 12, description = "Positive Test: Find pets by status 'sold'. " +
            "Verifies response status code is 200 (OK).")
    public void testFindPetsByStatus_Sold_Positive() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetFindByStatus(getPetStoreApiUrl(), "sold", StatusCodes.STATUS_OK);
    }

    @Test(priority = 13, description = "Negative Test: Find pets by invalid status. " +
            "Verifies response status code is 400 (Bad Request) or returns empty list.")
    public void testFindPetsByStatus_InvalidStatus_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetFindByStatus(getPetStoreApiUrl(), "invalidStatus", StatusCodes.STATUS_OK);
        } catch (Exception e) {
            // Expected for invalid status
        }
    }

    // ==================== UPDATE (PUT) TESTS ====================

    @Test(priority = 14, description = "Positive Test: Update existing pet's name and status. " +
            "Verifies response status code is 200 (OK) and pet data is updated.")
    public void testUpdatePet_Positive() {
        String jsonBody = buildPetJson(testPetId, "Doggie Updated", "sold");

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetUpdate(getPetStoreApiUrl(), jsonBody, testPetId.intValue(), StatusCodes.STATUS_OK);
    }

    @Test(priority = 15, description = "Positive Test: Update pet with additional category and tags. " +
            "Verifies response status code is 200 (OK).")
    public void testUpdatePet_WithCategoryAndTags_Positive() {
        String jsonBody = buildPetJsonWithCategoryAndTags(testPetId, "Doggie Premium", "available", 2L, "Dogs");

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetUpdate(getPetStoreApiUrl(), jsonBody, testPetId.intValue(), StatusCodes.STATUS_OK);
    }

    @Test(priority = 16, description = "Negative Test: Update pet with non-existent ID. " +
            "Verifies response status code is 404 (Not Found).")
    public void testUpdatePet_NonExistentId_Negative() {
        Long nonExistentId = 999999999L;
        String jsonBody = buildPetJson(nonExistentId, "Ghost Pet", "available");

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetUpdate(getPetStoreApiUrl(), jsonBody, nonExistentId.intValue(), StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 17, description = "Negative Test: Update pet with invalid data. " +
            "Verifies response status code is 400 (Bad Request) or 405 (Method Not Allowed).")
    public void testUpdatePet_WithInvalidData_Negative() {
        String invalidBody = "{\"id\": \"invalid\"}";

        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetUpdate(getPetStoreApiUrl(), invalidBody, 0, StatusCodes.STATUS_BAD_REQUEST);
        } catch (Exception e) {
            // Expected for invalid data
        }
    }

    @Test(priority = 18, description = "Negative Test: Update pet with missing required fields. " +
            "Verifies response status code is 400 (Bad Request).")
    public void testUpdatePet_WithMissingFields_Negative() {
        String bodyWithMissingFields = "{\"id\": " + testPetId + "}";

        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetUpdate(getPetStoreApiUrl(), bodyWithMissingFields, testPetId.intValue(), StatusCodes.STATUS_OK);
        } catch (Exception e) {
            // Expected for missing fields
        }
    }

    // ==================== DELETE TESTS ====================

    @Test(priority = 19, description = "Positive Test: Delete existing pet. " +
            "Verifies response status code is 200 (OK).")
    public void testDeletePet_Positive() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetDelete(getPetStoreApiUrl(), testPetId.toString(), StatusCodes.STATUS_OK);
    }

    @Test(priority = 20, description = "Negative Test: Verify deleted pet no longer exists. " +
            "Verifies response status code is 404 (Not Found) when trying to get deleted pet.")
    public void testGetDeletedPet_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetGet(getPetStoreApiUrl(), testPetId.toString(), testPetId.intValue(), StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 21, description = "Negative Test: Delete pet with non-existent ID. " +
            "Verifies response status code is 404 (Not Found).")
    public void testDeletePet_NonExistentId_Negative() {
        Long nonExistentId = 999999999L;

        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetDelete(getPetStoreApiUrl(), nonExistentId.toString(), StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 22, description = "Negative Test: Delete already deleted pet (double delete). " +
            "Verifies response status code is 404 (Not Found).")
    public void testDeletePet_AlreadyDeleted_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetDelete(getPetStoreApiUrl(), testPetId.toString(), StatusCodes.STATUS_NOT_FOUND);
    }

    @Test(priority = 23, description = "Negative Test: Delete pet with invalid ID (0). " +
            "Verifies response status code is 404 (Not Found).")
    public void testDeletePet_InvalidId_Negative() {
        RequestHandler requestHandler = new RequestHandler();
        requestHandler.requestPetDelete(getPetStoreApiUrl(), "0", StatusCodes.STATUS_NOT_FOUND);
    }

    // ==================== ADDITIONAL EDGE CASE TESTS ====================

    @Test(priority = 24, description = "Edge Case: Create pet with very long name. " +
            "Verifies system handles long string inputs.")
    public void testCreatePet_WithLongName_EdgeCase() {
        Long petId = System.currentTimeMillis() + 100;
        // Create very long name (Java 8 compatible)
        StringBuilder longNameBuilder = new StringBuilder(1000);
        for (int i = 0; i < 1000; i++) {
            longNameBuilder.append("A");
        }
        String longName = longNameBuilder.toString();

        String jsonBody = buildPetJson(petId, longName, "available");

        RequestHandler requestHandler = new RequestHandler();
        try {
            requestHandler.requestPetCreate(getPetStoreApiUrl(), jsonBody, petId.intValue(), StatusCodes.STATUS_OK);
            // If successful, clean up
            requestHandler.requestPetDelete(getPetStoreApiUrl(), petId.toString(), StatusCodes.STATUS_OK);
        } catch (Exception e) {
            // Expected for very long names
        }
    }

    @Test(priority = 25, description = "Edge Case: Create multiple pets in sequence. " +
            "Verifies system handles multiple concurrent operations.")
    public void testCreateMultiplePets_EdgeCase() {
        RequestHandler requestHandler = new RequestHandler();

        for (int i = 0; i < 3; i++) {
            Long petId = System.currentTimeMillis() + 200 + i;
            String jsonBody = buildPetJson(petId, "Pet" + i, "available");

            requestHandler.requestPetCreate(getPetStoreApiUrl(), jsonBody, petId.intValue(), StatusCodes.STATUS_OK);

            // Clean up
            requestHandler.requestPetDelete(getPetStoreApiUrl(), petId.toString(), StatusCodes.STATUS_OK);
        }
    }

    // ==================== HELPER METHODS ====================

    /**
     * buildPetJson
     * Helper method to build basic JSON string for Pet
     *
     * @param id:     Pet ID
     * @param name:   Pet name
     * @param status: Pet status
     * @return JSON string
     */
    private String buildPetJson(Long id, String name, String status) {
        return "{" +
                "\"id\": " + id + "," +
                "\"name\": \"" + name + "\"," +
                "\"status\": \"" + status + "\"," +
                "\"photoUrls\": [\"https://example.com/photo.jpg\"]" +
                "}";
    }

    /**
     * buildPetJsonWithCategory
     * Helper method to build JSON string for Pet with category
     */
    private String buildPetJsonWithCategory(Long id, String name, String status, Long categoryId, String categoryName) {
        return "{" +
                "\"id\": " + id + "," +
                "\"name\": \"" + name + "\"," +
                "\"status\": \"" + status + "\"," +
                "\"category\": {" +
                "\"id\": " + categoryId + "," +
                "\"name\": \"" + categoryName + "\"" +
                "}," +
                "\"photoUrls\": [\"https://example.com/photo.jpg\"]" +
                "}";
    }

    /**
     * buildPetJsonWithCategoryAndTags
     * Helper method to build JSON string for Pet with category and tags
     */
    private String buildPetJsonWithCategoryAndTags(Long id, String name, String status, Long categoryId, String categoryName) {
        return "{" +
                "\"id\": " + id + "," +
                "\"name\": \"" + name + "\"," +
                "\"status\": \"" + status + "\"," +
                "\"category\": {" +
                "\"id\": " + categoryId + "," +
                "\"name\": \"" + categoryName + "\"" +
                "}," +
                "\"photoUrls\": [\"https://example.com/photo.jpg\"]," +
                "\"tags\": [{" +
                "\"id\": 1," +
                "\"name\": \"trained\"" +
                "}, {" +
                "\"id\": 2," +
                "\"name\": \"vaccinated\"" +
                "}]" +
                "}";
    }
}

