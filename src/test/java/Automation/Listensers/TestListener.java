package Automation.Listensers;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TestNG Listener for test execution tracking and custom reporting
 */
public class TestListener implements ITestListener {
    
    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);
    
    @Override
    public void onStart(ITestContext context) {
        logger.info("========================================");
        logger.info("Test Suite: {} - STARTED", context.getName());
        logger.info("========================================");
    }
    
    @Override
    public void onFinish(ITestContext context) {
        logger.info("========================================");
        logger.info("Test Suite: {} - FINISHED", context.getName());
        logger.info("Total Tests: {}", context.getAllTestMethods().length);
        logger.info("Passed: {}", context.getPassedTests().size());
        logger.info("Failed: {}", context.getFailedTests().size());
        logger.info("Skipped: {}", context.getSkippedTests().size());
        logger.info("========================================");
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        logger.info("TEST STARTED: {} - Class: {}", 
            result.getMethod().getMethodName(), 
            result.getTestClass().getName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("TEST PASSED: {} - Duration: {}ms", 
            result.getMethod().getMethodName(),
            (result.getEndMillis() - result.getStartMillis()));
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("TEST FAILED: {} - Reason: {}", 
            result.getMethod().getMethodName(),
            result.getThrowable().getMessage());
        logger.error("Stack Trace: ", result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("TEST SKIPPED: {} - Reason: {}", 
            result.getMethod().getMethodName(),
            result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown");
    }
}
