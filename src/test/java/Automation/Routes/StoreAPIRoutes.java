package Automation.Routes;

import Automation.Utilities.Constants;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Store API Routes - Encapsulates all store-related API endpoints
 */
public class StoreAPIRoutes {
    
    private static final Logger logger = LoggerFactory.getLogger(StoreAPIRoutes.class);
    
    /**
     * Get available inventory
     */
    public static Response getStoreInventory() {
        logger.info("Calling GET: {}{}", Constants.BASE_URL, Constants.STORE_INVENTORY_ENDPOINT);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                .when()
                    .get(Constants.BASE_URL + Constants.STORE_INVENTORY_ENDPOINT)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Place a new order
     */
    public static Response placeOrder(Object orderPayload) {
        logger.info("Calling POST: {}{}", Constants.BASE_URL, Constants.STORE_ORDER_ENDPOINT);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                    .header(Constants.ACCEPT, Constants.APPLICATION_JSON)
                    .body(orderPayload)
                .when()
                    .post(Constants.BASE_URL + Constants.STORE_ORDER_ENDPOINT)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Get order by order ID
     */
    public static Response getOrderById(long orderId) {
        logger.info("Calling GET: {}{}/{}", Constants.BASE_URL, Constants.STORE_ORDER_ENDPOINT, orderId);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                    .header(Constants.ACCEPT, Constants.APPLICATION_JSON)
                .when()
                    .get(Constants.BASE_URL + Constants.STORE_ORDER_ENDPOINT + "/" + orderId)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Delete order by order ID
     */
    public static Response deleteOrderById(long orderId) {
        logger.info("Calling DELETE: {}{}/{}", Constants.BASE_URL, Constants.STORE_ORDER_ENDPOINT, orderId);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                .when()
                    .delete(Constants.BASE_URL + Constants.STORE_ORDER_ENDPOINT + "/" + orderId)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
}
