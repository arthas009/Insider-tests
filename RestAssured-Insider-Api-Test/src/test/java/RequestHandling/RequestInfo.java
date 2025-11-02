package RequestHandling;

import actions.HttpOperation;

/**
 * Class RequestInfo
 * This class is designed to keep request information
 */
public class RequestInfo {
    private HttpOperation requestType;
    private String apiUrl;
    private String operation;
    private String params;
    private int expectedResult;
    private int statusCode;

    /**
     * Constructor for class RequestInfo
     *
     * @param requestType:    Type of Request (GET, POST or others) using HttpOperation enum.
     * @param apiUrl:         URL of api to do request.
     * @param operation:      Operation selector (pet, findByStatus etc.).
     * @param params:         Parameters to use in operation.
     * @param expectedResult: Expected result of operation.
     * @param statusCode:     Expected status code from request.
     */
    public RequestInfo(HttpOperation requestType, String apiUrl, String operation, String params, int expectedResult, int statusCode) {
        this.requestType = requestType;
        this.apiUrl = apiUrl;
        this.statusCode = statusCode;
        this.params = params;
        this.operation = operation;
        this.expectedResult = expectedResult;
    }

    /**
     * Getters for class variables
     */
    public HttpOperation getRequestType() {
        return requestType;
    }

    public String getApiUrl() {
        return apiUrl;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getOperation() {
        return operation;
    }

    public String getParams() {
        return params;
    }

    public int getExpectedResult() {
        return expectedResult;
    }
}
