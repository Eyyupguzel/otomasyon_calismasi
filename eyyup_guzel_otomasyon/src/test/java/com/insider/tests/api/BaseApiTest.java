package com.insider.tests.api;

import com.insider.config.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

/**
 * BaseApiTest class serves as the parent class for all API test classes.
 * Contains common setup and teardown methods for API tests.
 */
public class BaseApiTest {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    @BeforeSuite
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("Starting API Test Suite");
        logger.info("Base URL: {}", Constants.PETSTORE_API_BASE_URL);
        logger.info("========================================");
    }

    @AfterSuite
    public void afterSuite() {
        logger.info("========================================");
        logger.info("API Test Suite Completed");
        logger.info("========================================");
    }
}
