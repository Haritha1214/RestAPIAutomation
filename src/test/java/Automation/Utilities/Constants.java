package Automation.Utilities;

/**
 * Central constants class for API endpoints, headers, and status codes
 */
public class Constants {
    
    // Base URLs
    public static final String BASE_URL = "https://petstore.swagger.io/v2";
    
    // Store Endpoints
    public static final String STORE_INVENTORY_ENDPOINT = "/store/inventory";
    public static final String STORE_ORDER_ENDPOINT = "/store/order";
    
    // Pet Endpoints
    public static final String PET_ENDPOINT = "/pet";
    
    // User Endpoints
    public static final String USER_ENDPOINT = "/user";
    
    // HTTP Status Codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_INTERNAL_SERVER_ERROR = 500;
    
    // Request/Response Timeouts
    public static final int REQUEST_TIMEOUT_MS = 5000;
    public static final int CONNECTION_TIMEOUT_MS = 5000;

    //CONTENT TYPE AND ACCEPT HEADERS
    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String ACCEPT_JSON = "application/json";

    // HTTP Headers
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String ACCEPT = "accept";
    public static final String APPLICATION_JSON = "application/json";
}
