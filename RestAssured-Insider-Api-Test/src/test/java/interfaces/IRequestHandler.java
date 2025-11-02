package interfaces;

/**
 * Interface IRequestHandler
 * Defines contract for handling API requests with different operations
 */
public interface IRequestHandler {
    /**
     * Creates a pet in Petstore API
     *
     * @param apiURL API URL
     * @param jsonBody JSON body
     * @param petId Expected pet ID
     * @param statusCode Expected status code
     */
    void requestPetCreate(String apiURL, String jsonBody, int petId, int statusCode);

    /**
     * Gets a pet from Petstore API
     *
     * @param apiURL API URL
     * @param petId Pet ID
     * @param petIdIntValue Pet ID as integer
     * @param statusCode Expected status code
     */
    void requestPetGet(String apiURL, String petId, int petIdIntValue, int statusCode);

    /**
     * Updates a pet in Petstore API
     *
     * @param apiURL API URL
     * @param jsonBody JSON body
     * @param petId Expected pet ID
     * @param statusCode Expected status code
     */
    void requestPetUpdate(String apiURL, String jsonBody, int petId, int statusCode);

    /**
     * Deletes a pet from Petstore API
     *
     * @param apiURL API URL
     * @param petId Pet ID
     * @param statusCode Expected status code
     */
    void requestPetDelete(String apiURL, String petId, int statusCode);

    /**
     * Finds pets by status in Petstore API
     *
     * @param apiURL API URL
     * @param status Status value
     * @param statusCode Expected status code
     */
    void requestPetFindByStatus(String apiURL, String status, int statusCode);
}

