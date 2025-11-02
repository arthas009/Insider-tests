package RequestHandling;


import RequestHandling.Requests.PetStoreRequest;
import Utility.Variables.Operations;
import actions.HttpOperation;
import interfaces.IRequestHandler;

/**
 * Class RequestHandler
 * This class is designed to operate and perform which requests.
 * Implements IRequestHandler interface
 */
public class RequestHandler implements IRequestHandler {

    /**
     * Constructor for class RequestHandler
     */
    public RequestHandler() {
    }


    // ==================== PETSTORE API METHODS ====================

    /**
     * requestPetCreate
     * Creates a new pet in Petstore API (POST /pet)
     *
     * @param apiURL:     Petstore API base URL
     * @param jsonBody:   JSON body for pet creation
     * @param petId:      Expected pet ID in response
     * @param statusCode: Expected HTTP status code
     */
    public void requestPetCreate(String apiURL, String jsonBody, int petId, int statusCode) {
        RequestInfo requestInfo = new RequestInfo(HttpOperation.POST, apiURL, Operations.PET_CREATE, jsonBody, petId, statusCode);
        new PetStoreRequest().doRequest(requestInfo);
    }

    /**
     * requestPetGet
     * Retrieves a pet by ID from Petstore API (GET /pet/{petId})
     *
     * @param apiURL:        Petstore API base URL
     * @param petId:         Pet ID to retrieve (as string)
     * @param petIdIntValue: Pet ID as integer for validation
     * @param statusCode:    Expected HTTP status code
     */
    public void requestPetGet(String apiURL, String petId, int petIdIntValue, int statusCode) {
        RequestInfo requestInfo = new RequestInfo(HttpOperation.GET, apiURL, Operations.PET_GET, petId, petIdIntValue, statusCode);
        new PetStoreRequest().doRequest(requestInfo);
    }

    /**
     * requestPetUpdate
     * Updates an existing pet in Petstore API (PUT /pet)
     *
     * @param apiURL:     Petstore API base URL
     * @param jsonBody:   JSON body for pet update
     * @param petId:      Expected pet ID in response
     * @param statusCode: Expected HTTP status code
     */
    public void requestPetUpdate(String apiURL, String jsonBody, int petId, int statusCode) {
        RequestInfo requestInfo = new RequestInfo(HttpOperation.PUT, apiURL, Operations.PET_UPDATE, jsonBody, petId, statusCode);
        new PetStoreRequest().doRequest(requestInfo);
    }

    /**
     * requestPetDelete
     * Deletes a pet by ID from Petstore API (DELETE /pet/{petId})
     *
     * @param apiURL:     Petstore API base URL
     * @param petId:      Pet ID to delete
     * @param statusCode: Expected HTTP status code
     */
    public void requestPetDelete(String apiURL, String petId, int statusCode) {
        RequestInfo requestInfo = new RequestInfo(HttpOperation.DELETE, apiURL, Operations.PET_DELETE, petId, 0, statusCode);
        new PetStoreRequest().doRequest(requestInfo);
    }

    /**
     * requestPetFindByStatus
     * Finds pets by status from Petstore API (GET /pet/findByStatus?status=xxx)
     *
     * @param apiURL:     Petstore API base URL
     * @param status:     Status value (available, pending, sold)
     * @param statusCode: Expected HTTP status code
     */
    public void requestPetFindByStatus(String apiURL, String status, int statusCode) {
        RequestInfo requestInfo = new RequestInfo(HttpOperation.GET, apiURL, Operations.PET_FIND_BY_STATUS, status, 0, statusCode);
        new PetStoreRequest().doRequest(requestInfo);
    }
}
