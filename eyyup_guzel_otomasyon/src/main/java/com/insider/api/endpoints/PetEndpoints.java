package com.insider.api.endpoints;

import com.insider.api.models.Pet;
import com.insider.api.utils.ApiHelper;
import io.restassured.response.Response;

/**
 * PetEndpoints class handles all Pet-related API endpoints.
 * Provides methods for CRUD operations on Pet resources.
 */
public class PetEndpoints {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    
    // Endpoint paths
    private static final String PET_ENDPOINT = "/pet";
    private static final String PET_BY_ID_ENDPOINT = "/pet/{petId}";
    private static final String PET_BY_STATUS_ENDPOINT = "/pet/findByStatus";
    
    private final ApiHelper apiHelper;

    public PetEndpoints() {
        this.apiHelper = new ApiHelper(BASE_URL);
    }

    // ==================== CREATE (POST) ====================

    /**
     * Create a new pet
     * POST /pet
     */
    public Response createPet(Pet pet) {
        System.out.println("Creating pet: " + pet);
        return apiHelper.post(PET_ENDPOINT, pet);
    }

    // ==================== READ (GET) ====================

    /**
     * Get pet by ID
     * GET /pet/{petId}
     */
    public Response getPetById(Long petId) {
        System.out.println("Getting pet by ID: " + petId);
        return apiHelper.get(PET_BY_ID_ENDPOINT, "petId", petId);
    }

    /**
     * Find pets by status
     * GET /pet/findByStatus?status={status}
     */
    public Response getPetsByStatus(String status) {
        System.out.println("Getting pets by status: " + status);
        return apiHelper.getWithQueryParam(PET_BY_STATUS_ENDPOINT, "status", status);
    }

    /**
     * Find pets by status (using Pet.Status enum)
     */
    public Response getPetsByStatus(Pet.Status status) {
        return getPetsByStatus(status.getValue());
    }

    // ==================== UPDATE (PUT) ====================

    /**
     * Update an existing pet
     * PUT /pet
     */
    public Response updatePet(Pet pet) {
        System.out.println("Updating pet: " + pet);
        return apiHelper.put(PET_ENDPOINT, pet);
    }

    // ==================== DELETE ====================

    /**
     * Delete a pet by ID
     * DELETE /pet/{petId}
     */
    public Response deletePet(Long petId) {
        System.out.println("Deleting pet with ID: " + petId);
        return apiHelper.delete(PET_BY_ID_ENDPOINT, "petId", petId);
    }

    // ==================== Utility Methods ====================

    /**
     * Get ApiHelper instance for custom operations
     */
    public ApiHelper getApiHelper() {
        return apiHelper;
    }

    /**
     * Extract Pet object from response
     */
    public Pet extractPet(Response response) {
        return apiHelper.extractAs(response, Pet.class);
    }

    /**
     * Verify if response status code matches expected
     */
    public boolean verifyStatusCode(Response response, int expectedStatusCode) {
        return apiHelper.verifyStatusCode(response, expectedStatusCode);
    }
}
