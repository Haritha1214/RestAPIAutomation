package Automation.Utilities;

import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

/**
 * Utility class for validating API responses
 */
public class ResponseValidator {
    
    private static final Logger logger = LoggerFactory.getLogger(ResponseValidator.class);
    
    /**
     * Validate HTTP status code
     */
    public static void validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        logger.info("Validating Status Code. Expected: {}, Actual: {}", expectedStatusCode, actualStatusCode);
        Assert.assertEquals(actualStatusCode, expectedStatusCode, 
            "Status code mismatch! Expected " + expectedStatusCode + " but got " + actualStatusCode);
    }
    
    /**
     * Validate response contains expected field
     */
    public static void validateFieldExists(Response response, String fieldPath) {
        try {
            Object value = response.jsonPath().get(fieldPath);
            Assert.assertNotNull(value, "Field '" + fieldPath + "' not found in response");
            logger.info("Field '{}' found with value: {}", fieldPath, value);
        } catch (Exception e) {
            logger.error("Field validation failed for: {}", fieldPath, e);
            throw new AssertionError("Field '" + fieldPath + "' validation failed: " + e.getMessage());
        }
    }
    
    /**
     * Validate specific field value
     */
    public static void validateFieldValue(Response response, String fieldPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(fieldPath);
        logger.info("Validating Field '{}'. Expected: {}, Actual: {}", fieldPath, expectedValue, actualValue);
        Assert.assertEquals(actualValue, expectedValue, 
            "Field value mismatch for '" + fieldPath + "'");
    }
    
    /**
     * Validate response is not empty/null
     */
    public static void validateResponseNotEmpty(Response response) {
        String body = response.getBody().asString();
        Assert.assertNotNull(body, "Response body is null");
        Assert.assertFalse(body.isEmpty(), "Response body is empty");
        logger.info("Response validation: Body is not empty");
    }
    
    /**
     * Log full response for debugging
     */
    public static void logResponse(Response response) {
        logger.info("=== Full Response ===");
        logger.info("Status Code: {}", response.getStatusCode());
        logger.info("Headers: {}", response.getHeaders());
        logger.info("Body: {}", response.getBody().asPrettyString());
        logger.info("====================");
    }
}
