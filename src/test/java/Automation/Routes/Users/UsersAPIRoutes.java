package Automation.Routes.Users;

import Automation.Payloads.UserPayload;
import Automation.Utilities.Constants;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * User API Routes - Encapsulates all user-related API endpoints
 */
public class UsersAPIRoutes {
    
    private static final Logger logger = LoggerFactory.getLogger(UsersAPIRoutes.class);
    
    /**
     * Create a new user
     */
    public static Response createUser(UserPayload userPayload) {
        logger.info("Calling POST: {}{}", Constants.BASE_URL, Constants.USER_ENDPOINT);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                    .body(userPayload)
                .when()
                    .post(Constants.BASE_URL + Constants.USER_ENDPOINT)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Get user by username
     */
    public static Response getUserByUsername(String username) {
        logger.info("Calling GET: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, username);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                .when()
                    .get(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + username)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Update user
     */
    public static Response updateUser(String username, UserPayload userPayload) {
        logger.info("Calling PUT: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, username);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                    .body(userPayload)
                .when()
                    .put(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + username)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
    
    /**
     * Delete user by username
     */
    public static Response deleteUser(String username) {
        logger.info("Calling DELETE: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, username);
        
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.APPLICATION_JSON)
                .when()
                    .delete(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + username)
                .then()
                    .extract()
                    .response();
        
        logger.info("Status Code: {}", response.getStatusCode());
        return response;
    }
}
