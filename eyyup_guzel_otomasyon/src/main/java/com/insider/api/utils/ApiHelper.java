package com.insider.api.utils;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

/**
 * ApiHelper class provides utility methods for API testing.
 * Handles common REST operations: GET, POST, PUT, DELETE
 */
public class ApiHelper {

    private RequestSpecification requestSpec;
    private ResponseSpecification responseSpec;

    public ApiHelper(String baseUrl) {
        // Build request specification
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();

        // Build default response specification
        responseSpec = new ResponseSpecBuilder()
                .log(LogDetail.ALL)
                .build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    /**
     * Get the request specification
     */
    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }

    /**
     * Get the response specification
     */
    public ResponseSpecification getResponseSpec() {
        return responseSpec;
    }

    // ==================== GET Methods ====================

    /**
     * Perform GET request
     */
    public Response get(String endpoint) {
        return given()
                .spec(requestSpec)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    /**
     * Perform GET request with path parameter
     */
    public Response get(String endpoint, String pathParamName, Object pathParamValue) {
        return given()
                .spec(requestSpec)
                .pathParam(pathParamName, pathParamValue)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    /**
     * Perform GET request with query parameter
     */
    public Response getWithQueryParam(String endpoint, String paramName, Object paramValue) {
        return given()
                .spec(requestSpec)
                .queryParam(paramName, paramValue)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    // ==================== POST Methods ====================

    /**
     * Perform POST request with body
     */
    public Response post(String endpoint, Object body) {
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    /**
     * Perform POST request without body
     */
    public Response post(String endpoint) {
        return given()
                .spec(requestSpec)
                .when()
                .post(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    // ==================== PUT Methods ====================

    /**
     * Perform PUT request with body
     */
    public Response put(String endpoint, Object body) {
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    // ==================== DELETE Methods ====================

    /**
     * Perform DELETE request
     */
    public Response delete(String endpoint) {
        return given()
                .spec(requestSpec)
                .when()
                .delete(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    /**
     * Perform DELETE request with path parameter
     */
    public Response delete(String endpoint, String pathParamName, Object pathParamValue) {
        return given()
                .spec(requestSpec)
                .pathParam(pathParamName, pathParamValue)
                .when()
                .delete(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    // ==================== Utility Methods ====================

    /**
     * Extract response as specific class
     */
    public <T> T extractAs(Response response, Class<T> clazz) {
        return response.as(clazz);
    }

    /**
     * Get status code from response
     */
    public int getStatusCode(Response response) {
        return response.getStatusCode();
    }

    /**
     * Get response body as string
     */
    public String getResponseBody(Response response) {
        return response.getBody().asString();
    }

    /**
     * Get specific field from JSON response
     */
    public <T> T getJsonPath(Response response, String jsonPath) {
        return response.jsonPath().get(jsonPath);
    }

    /**
     * Verify status code
     */
    public boolean verifyStatusCode(Response response, int expectedStatusCode) {
        return response.getStatusCode() == expectedStatusCode;
    }
}
