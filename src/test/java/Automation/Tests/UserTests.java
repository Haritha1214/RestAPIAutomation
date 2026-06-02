package Automation.Tests;

import Automation.Base.BaseTest;
import Automation.Payloads.UserPayload;
import Automation.Routes.UserAPIRoutes;
import Automation.Utilities.Constants;
import Automation.Utilities.ResponseValidator;
import Automation.Utilities.TestDataGenerator;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * User API Tests - Tests for user-related endpoints
 * Demonstrates REST API automation with RestAssured
 */
public class UserTests extends BaseTest {

    private static final String NONEXISTENT_USER = "nonexistentuser_" + System.currentTimeMillis();

    // Test: Create User (Positive Test)
    @Test(description = "Test to verify user creation via POST /user")
    public void createUser() {
        logger.info("Starting test: createUser");

        UserPayload userPayload = TestDataGenerator.createRandomUserPayload();
        Response response = UserAPIRoutes.createSingleUser(userPayload);
        String userName = userPayload.getUsername();

        ResponseValidator.validateStatusCode(response, Constants.STATUS_OK);
        ResponseValidator.validateResponseNotEmpty(response);
        ResponseValidator.logResponse(response);
        
        System.out.println("Created user: " + userName);
        logger.info("Created user: {}", userName);
        logger.info("Test completed successfully: createUser_Returns200");
        validateUserByUsername(userName);
        updateUserByUserName(userPayload);
        validateUserByUsername(userName);
        deleteUserByUserName(userName);
    }

    private void validateUserByUsername(String username) {
        logger.info("Validating GET user by username: {}", username);

        Response getResponse = UserAPIRoutes.getUserByUserName(username);
        ResponseValidator.validateStatusCode(getResponse, Constants.STATUS_OK);
        ResponseValidator.validateResponseNotEmpty(getResponse);
        ResponseValidator.logResponse(getResponse);

        logger.info("Validation completed successfully for username: {}", username);
        ResponseValidator.logResponse(getResponse);
        Assert.assertEquals(
        getResponse.jsonPath().getString("username"),
        username,
        "Username mismatch");
    }

    private void updateUserByUserName(UserPayload userPayload) {
        logger.info("Updating user by username: {}", userPayload.getUsername());

        Response updateResponse = UserAPIRoutes.updateUser(userPayload);
        ResponseValidator.validateStatusCode(updateResponse, Constants.STATUS_OK);
        ResponseValidator.validateResponseNotEmpty(updateResponse);
        ResponseValidator.logResponse(updateResponse);

        logger.info("Update completed successfully for username: {}", userPayload.getUsername());
    }

    private void deleteUserByUserName(String username){

        logger.info("Deleting user by username: {}", username);

        Response deleteResponse = UserAPIRoutes.deleteUser(username);
        ResponseValidator.validateStatusCode(deleteResponse, Constants.STATUS_OK);
        ResponseValidator.validateResponseNotEmpty(deleteResponse);
        ResponseValidator.logResponse(deleteResponse);

        logger.info("Deletion completed successfully for username: {}", username);
    }

    
    // /**
    //  * Test: Get Non-existent User (Negative Test)
    //  * Validates the get user endpoint returns 404 for non-existent users
    //  * This is a valid test case for API validation
    //  */
    // @Test(description = "Test to verify 404 response when getting non-existent user")
    // public void getNonexistentUser_Returns404() {
    //     logger.info("Starting test: getNonexistentUser_Returns404");
        
    //     // Call the API with a non-existent user
    //     Response response = UsersAPIRoutes.getUserByUsername(NONEXISTENT_USER);
        
    //     // Validate response returns 404 Not Found
    //     ResponseValidator.validateStatusCode(response, Constants.STATUS_NOT_FOUND);
        
    //     // Log response for debugging
    //     ResponseValidator.logResponse(response);
        
    //     logger.info("Test completed successfully: getNonexistentUser_Returns404");
    // }

}