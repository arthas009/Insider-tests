package RequestHandling.Requests;

import RequestHandling.RequestInfo;
import Utility.Variables.StatusCodes;
import actions.HttpOperation;
import interfaces.IRequest;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * Class PetStoreRequest
 * This Class is designed to perform Petstore API Requests using Rest Assured Library.
 * Handles POST, PUT, DELETE with JSON body and GET requests
 */
public class PetStoreRequest implements IRequest {

    /**
     * Constructor for class PetStoreRequest
     */
    public PetStoreRequest() {
    }


    /**
     * doRequest
     * Performs REST request to Petstore API
     *
     * @param requestInfo: Information holder class for following variables:
     *                     requestType: Type of request (GET, POST, PUT, DELETE)
     *                     apiUrl: API Url
     *                     operation: Operation endpoint
     *                     params: JSON body or query parameters
     *                     expectedResult: Expected pet ID (for validation)
     *                     statusCode: Expected response status code
     */
    @Override
    public void doRequest(RequestInfo requestInfo) {
        HttpOperation requestType = requestInfo.getRequestType();
        String fullUrl = requestInfo.getApiUrl() + "/" + requestInfo.getOperation();

        switch (requestType) {
            case POST:
                performPostRequest(fullUrl, requestInfo);
                break;
            case PUT:
                performPutRequest(fullUrl, requestInfo);
                break;
            case GET:
                performGetRequest(fullUrl, requestInfo);
                break;
            case DELETE:
                performDeleteRequest(fullUrl, requestInfo);
                break;
            default:
                throw new IllegalArgumentException("Unsupported request type: " + requestType);
        }
    }

    /**
     * performPostRequest
     * Performs POST request with JSON body
     */
    private void performPostRequest(String url, RequestInfo requestInfo) {
        if (requestInfo.getStatusCode() == StatusCodes.STATUS_OK) {
            // Positive case - validate response body
            // Extract the ID from JSON body to handle Long values properly
            Long expectedId = extractIdFromJson(requestInfo.getParams());

            if (expectedId != null) {
                // Validate with extracted Long ID
                given()
                    .contentType(ContentType.JSON)
                    .body(requestInfo.getParams())
                    .when()
                    .post(url)
                    .then()
                    .statusCode(requestInfo.getStatusCode())
                    .body("id", equalTo(expectedId));
            } else {
                // Fall back to int comparison if extraction fails
                given()
                    .contentType(ContentType.JSON)
                    .body(requestInfo.getParams())
                    .when()
                    .post(url)
                    .then()
                    .statusCode(requestInfo.getStatusCode())
                    .body("id", equalTo((long) requestInfo.getExpectedResult()));
            }
        } else {
            // Negative case - only validate status code
            given()
                .contentType(ContentType.JSON)
                .body(requestInfo.getParams())
                .when()
                .post(url)
                .then()
                .statusCode(requestInfo.getStatusCode());
        }
    }

    /**
     * performPutRequest
     * Performs PUT request with JSON body
     */
    private void performPutRequest(String url, RequestInfo requestInfo) {
        if (requestInfo.getStatusCode() == StatusCodes.STATUS_OK) {
            // Positive case - validate response body
            // Extract the ID from JSON body to handle Long values properly
            Long expectedId = extractIdFromJson(requestInfo.getParams());

            if (expectedId != null) {
                // Validate with extracted Long ID
                given()
                    .contentType(ContentType.JSON)
                    .body(requestInfo.getParams())
                    .when()
                    .put(url)
                    .then()
                    .statusCode(requestInfo.getStatusCode())
                    .body("id", equalTo(expectedId));
            } else {
                // Fall back to int comparison if extraction fails
                given()
                    .contentType(ContentType.JSON)
                    .body(requestInfo.getParams())
                    .when()
                    .put(url)
                    .then()
                    .statusCode(requestInfo.getStatusCode())
                    .body("id", equalTo((long) requestInfo.getExpectedResult()));
            }
        } else {
            // Negative case - only validate status code
            given()
                .contentType(ContentType.JSON)
                .body(requestInfo.getParams())
                .when()
                .put(url)
                .then()
                .statusCode(requestInfo.getStatusCode());
        }
    }

    /**
     * performGetRequest
     * Performs GET request
     */
    private void performGetRequest(String url, RequestInfo requestInfo) {
        // Check if it's a query by status or by ID
        if (requestInfo.getOperation().contains("findByStatus")) {
            // GET /pet/findByStatus?status=available
            given()
                .queryParam("status", requestInfo.getParams())
                .when()
                .get(url)
                .then()
                .statusCode(requestInfo.getStatusCode());
        } else {
            // GET /pet/{petId}
            String fullUrlWithId = url + "/" + requestInfo.getParams();

            if (requestInfo.getStatusCode() == StatusCodes.STATUS_OK) {
                // Positive case - validate response body
                // Convert expectedResult to Long for comparison since Petstore API returns Long IDs
                given()
                    .when()
                    .get(fullUrlWithId)
                    .then()
                    .statusCode(requestInfo.getStatusCode())
                    .body("id", equalTo((long) requestInfo.getExpectedResult()));
            } else {
                // Negative case - only validate status code
                given()
                    .when()
                    .get(fullUrlWithId)
                    .then()
                    .statusCode(requestInfo.getStatusCode());
            }
        }
    }

    /**
     * performDeleteRequest
     * Performs DELETE request
     */
    private void performDeleteRequest(String url, RequestInfo requestInfo) {
        String fullUrlWithId = url + "/" + requestInfo.getParams();

        given()
            .when()
            .delete(fullUrlWithId)
            .then()
            .statusCode(requestInfo.getStatusCode());
    }

    /**
     * extractIdFromJson
     * Extracts the "id" field from JSON body to handle Long values correctly
     *
     * @param jsonBody: JSON string containing the pet data
     * @return Long ID value, or null if not found or parsing fails
     */
    private Long extractIdFromJson(String jsonBody) {
        try {
            // Simple JSON parsing to extract id field
            // Format: {"id": 123456789, ...}
            if (jsonBody != null && jsonBody.contains("\"id\"")) {
                String idPart = jsonBody.substring(jsonBody.indexOf("\"id\""));
                idPart = idPart.substring(idPart.indexOf(":") + 1);
                idPart = idPart.trim();

                // Find the end of the number (comma or closing brace)
                int endIndex = 0;
                for (int i = 0; i < idPart.length(); i++) {
                    char c = idPart.charAt(i);
                    if (c == ',' || c == '}' || c == ' ' || c == '\n' || c == '\r') {
                        endIndex = i;
                        break;
                    }
                }

                if (endIndex > 0) {
                    idPart = idPart.substring(0, endIndex).trim();
                    return Long.parseLong(idPart);
                }
            }
        } catch (Exception e) {
            // If parsing fails, return null to use fallback
            System.out.println("Warning: Could not extract ID from JSON: " + e.getMessage());
        }
        return null;
    }
}

