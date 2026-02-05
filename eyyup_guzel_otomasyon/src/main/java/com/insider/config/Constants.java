package com.insider.config;

/**
 * Central configuration class for all constants.
 * Contains URLs, timeouts, and other shared values.
 */
public final class Constants {

    // Private constructor to prevent instantiation
    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    // ==================== URLs ====================
    
    public static final String INSIDER_HOME_URL = "https://insiderone.com/";
    public static final String QA_CAREERS_URL = "https://insiderone.com/careers/quality-assurance/";
    public static final String OPEN_POSITIONS_URL = "https://insiderone.com/careers/open-positions/";
    public static final String PETSTORE_API_BASE_URL = "https://petstore.swagger.io/v2";

    // ==================== Timeouts (in seconds) ====================
    // Note: Only explicit waits are used - no implicit waits
    
    public static final int DEFAULT_TIMEOUT = 15;
    public static final int ELEMENT_TIMEOUT = 10;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    public static final int TEXT_LOAD_TIMEOUT = 10;

    // ==================== Retry ====================
    
    public static final int DEFAULT_RETRY_COUNT = 3;

    // ==================== Filter Values ====================
    
    public static final String LOCATION_ISTANBUL = "Istanbul, Turkey";
    public static final String DEPARTMENT_QA = "Quality Assurance";
}
