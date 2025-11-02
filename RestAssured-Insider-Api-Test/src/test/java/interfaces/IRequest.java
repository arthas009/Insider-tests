package interfaces;

import RequestHandling.RequestInfo;

/**
 * Interface IRequest
 * Defines contract for HTTP request execution
 * This interface is already defined as Request in RequestHandling.Requests package
 * Creating an alias here for consistency in interfaces folder
 */
public interface IRequest {

    /**
     * Performs HTTP request based on RequestInfo
     *
     * @param requestInfo Request information containing URL, method, params, etc.
     */
    void doRequest(RequestInfo requestInfo);
}

