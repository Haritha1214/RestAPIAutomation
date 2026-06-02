package Automation.Base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Abstract base test class providing common setup/teardown and shared utilities
 * for all API tests
 */
public abstract class BaseTest {
    
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    
    @BeforeSuite
    public void setupSuite() {
        logger.info("=== Test Suite Started ===");
    }
    
    @BeforeMethod
    public void setupTest() {
        // Initialize RestAssured configuration
        RestAssured.reset();
        logger.info("Test method initialized");
    }
}
