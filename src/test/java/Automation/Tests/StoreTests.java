// package Automation.Tests;

// import Automation.Base.BaseTest;
// import Automation.Payloads.OrderPayload;
// import Automation.Routes.StoreAPIRoutes;
// import Automation.Utilities.Constants;
// import Automation.Utilities.ResponseValidator;
// import io.restassured.response.Response;
// import org.testng.annotations.Test;

// /**
//  * Store API Tests - Tests for store-related endpoints
//  * Demonstrates REST API automation with RestAssured
//  */
// public class StoreTests extends BaseTest {

//     /**
//      * Test: Get Available Inventory
//      * Validates the store inventory endpoint returns 200 status
//      */
//     @Test(description = "Test to get available stock from store")
//     public void getAvailableStock() {
//         logger.info("Starting test: getAvailableStock");
        
//         // Call the API
//         Response response = StoreAPIRoutes.getStoreInventory();
        
//         // Validate response
//         ResponseValidator.validateStatusCode(response, Constants.STATUS_OK);
//         ResponseValidator.validateResponseNotEmpty(response);
        
//         // Log response
//         ResponseValidator.logResponse(response);
        
//         logger.info("Test completed successfully: getAvailableStock");
//     }

//     /**
//      * Test: Place Order and Retrieve It
//      * Demonstrates request/response flow:
//      * 1. POST a new order
//      * 2. Extract order ID from POST response
//      * 3. GET the order using the extracted ID
//      * 4. Validate the retrieved order matches the placed order
//      */
//     @Test(description = "Test to place an order and retrieve it using the order ID")
//     public void placeOrderAndRetrieve() {
//         logger.info("Starting test: placeOrderAndRetrieve");
        
//         // Create order payload using DTO
//         OrderPayload orderPayload = new OrderPayload(
//             12345,                                  // id
//             54321,                                  // petId
//             5,                                      // quantity
//             "2024-06-01T12:00:00.000Z",           // shipDate
//             "placed",                               // status
//             false                                   // complete
//         );
        
//         // Step 1: Place order via POST
//         logger.info("Step 1: Placing order");
//         Response postResponse = StoreAPIRoutes.placeOrder(orderPayload);
//         ResponseValidator.validateStatusCode(postResponse, Constants.STATUS_OK);
//         ResponseValidator.logResponse(postResponse);
        
//         // Step 2: Extract order ID from POST response
//         logger.info("Step 2: Extracting order ID from response");
//         int orderId = postResponse.jsonPath().getInt("id");
//         logger.info("Order ID extracted: {}", orderId);
        
//         // Step 3: Retrieve order using the extracted ID
//         logger.info("Step 3: Retrieving order with ID: {}", orderId);
//         Response getResponse = StoreAPIRoutes.getOrderById(orderId);
//         ResponseValidator.validateStatusCode(getResponse, Constants.STATUS_OK);
//         ResponseValidator.validateFieldValue(getResponse, "id", orderId);
//         ResponseValidator.logResponse(getResponse);
        
//         logger.info("Test completed successfully: placeOrderAndRetrieve");
//     }
// }