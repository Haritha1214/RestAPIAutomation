package Automation.Routes;

import org.slf4j.LoggerFactory;

import Automation.Payloads.UserPayload;
import Automation.Utilities.Constants;
import org.slf4j.Logger;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserAPIRoutes {
    private static final Logger logger = LoggerFactory.getLogger(UserAPIRoutes.class);

    public static Response createSingleUser(UserPayload userData) {
                logger.info("Calling POST: {}{}", Constants.BASE_URL, Constants.USER_ENDPOINT);

        // Implementation for creating a single user
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON)
                    .header(Constants.ACCEPT, Constants.ACCEPT_JSON)
                    .body(userData)
                .when()
                    .post(Constants.BASE_URL + Constants.USER_ENDPOINT);

        return response;
    }

    public static Response getUserByUserName(String username){
        logger.info("Calling GET: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, username);

        // Implementation for getting a user by username

        Response response= RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON)
                    .header(Constants.ACCEPT, Constants.ACCEPT_JSON)
                .when()
                    .get(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + username)
                .then()
                    .extract()
                    .response();
                
        return response;
    }

    public static Response updateUser(UserPayload userData){
        logger.info("Calling PUT: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, userData.getUsername());

        // Implementation for updating a user by username
        userData.setEmail(
        userData.getEmail() + "_updated");

        Response response= RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON)
                    .header(Constants.ACCEPT, Constants.ACCEPT_JSON)
                    .body(userData)
                .when()
                    .put(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + userData.getUsername())
                .then()
                    .extract()
                    .response();
                
        return response;
    }

    public static Response deleteUser(String username){
        logger.info("Calling DELETE: {}{}/{}", Constants.BASE_URL, Constants.USER_ENDPOINT, username);

        // Implementation for deleting a user by username
        Response response = RestAssured
                .given()
                    .header(Constants.CONTENT_TYPE, Constants.CONTENT_TYPE_JSON)
                    .header(Constants.ACCEPT, Constants.ACCEPT_JSON)
                .when()
              
              .delete(Constants.BASE_URL + Constants.USER_ENDPOINT + "/" + username);
    return response;
            }
}
