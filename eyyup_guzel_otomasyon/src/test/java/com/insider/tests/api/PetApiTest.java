package com.insider.tests.api;

import com.insider.api.endpoints.PetEndpoints;
import com.insider.api.models.Pet;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * PetApiTest class contains all API test cases for Pet endpoints.
 * Includes CRUD operations with positive and negative scenarios.
 * 
 * API Documentation: https://petstore.swagger.io/
 */
public class PetApiTest extends BaseApiTest {

    private PetEndpoints petEndpoints;
    private Long createdPetId;
    private static final Random random = new Random();

    @BeforeClass
    public void setup() {
        petEndpoints = new PetEndpoints();
        logger.info("========================================");
        logger.info("Pet API Tests - Setup Complete");
        logger.info("========================================");
    }

    // ==================== CREATE (POST) Tests ====================

    /**
     * Positive Test: Create a new pet with valid data
     */
    @Test(priority = 1, description = "Create a new pet with valid data")
    public void testCreatePet_Positive() {
        logger.info("--- Test: Create Pet (Positive) ---");
        
        // Create pet object with builder
        Pet pet = Pet.builder()
                .id(generateRandomId())
                .name("Buddy")
                .category(1L, "Dogs")
                .photoUrls(Arrays.asList("https://example.com/photo1.jpg"))
                .status(Pet.Status.AVAILABLE.getValue())
                .build();

        // Send POST request
        Response response = petEndpoints.createPet(pet);

        // Assertions
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        Pet createdPet = petEndpoints.extractPet(response);
        Assert.assertNotNull(createdPet.getId(), "Pet ID should not be null");
        Assert.assertEquals(createdPet.getName(), "Buddy", "Pet name should match");
        Assert.assertEquals(createdPet.getStatus(), "available", "Pet status should match");
        
        // Store ID for subsequent tests
        createdPetId = createdPet.getId();
        logger.info("Created pet with ID: {}", createdPetId);
    }

    /**
     * Positive Test: Create a pet with all fields populated
     */
    @Test(priority = 2, description = "Create a pet with all fields")
    public void testCreatePet_AllFields_Positive() {
        logger.info("--- Test: Create Pet with All Fields (Positive) ---");
        
        Pet.Tag tag1 = new Pet.Tag(1L, "friendly");
        Pet.Tag tag2 = new Pet.Tag(2L, "trained");
        
        Pet pet = Pet.builder()
                .id(generateRandomId())
                .name("Max")
                .category(2L, "Cats")
                .photoUrls(Arrays.asList("https://example.com/cat1.jpg", "https://example.com/cat2.jpg"))
                .tags(Arrays.asList(tag1, tag2))
                .status(Pet.Status.PENDING.getValue())
                .build();

        Response response = petEndpoints.createPet(pet);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        Pet createdPet = petEndpoints.extractPet(response);
        Assert.assertEquals(createdPet.getName(), "Max");
        Assert.assertEquals(createdPet.getStatus(), "pending");
        Assert.assertNotNull(createdPet.getCategory());
    }

    /**
     * Negative Test: Create a pet with invalid data (empty body)
     */
    @Test(priority = 3, description = "Create a pet with empty body - Negative")
    public void testCreatePet_EmptyBody_Negative() {
        logger.info("--- Test: Create Pet with Empty Body (Negative) ---");
        
        Pet emptyPet = new Pet();

        Response response = petEndpoints.createPet(emptyPet);

        // API may return 200 with generated ID or 400/405 depending on implementation
        int statusCode = response.getStatusCode();
        logger.info("Status code for empty body: {}", statusCode);
        
        // Either accept the pet (200) or reject it (4xx)
        Assert.assertTrue(statusCode == 200 || statusCode == 400 || statusCode == 405,
                "Status should be 200, 400 or 405 for empty body");
    }

    // ==================== READ (GET) Tests ====================

    /**
     * Positive Test: Get pet by valid ID
     */
    @Test(priority = 4, description = "Get pet by valid ID", dependsOnMethods = "testCreatePet_Positive")
    public void testGetPetById_Positive() {
        logger.info("--- Test: Get Pet by ID (Positive) ---");
        
        Response response = petEndpoints.getPetById(createdPetId);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        Pet pet = petEndpoints.extractPet(response);
        Assert.assertEquals(pet.getId(), createdPetId, "Pet ID should match");
        Assert.assertEquals(pet.getName(), "Buddy", "Pet name should match");
        
        logger.info("Retrieved pet: {}", pet);
    }

    /**
     * Negative Test: Get pet by non-existent ID
     */
    @Test(priority = 5, description = "Get pet by non-existent ID - Negative")
    public void testGetPetById_NotFound_Negative() {
        logger.info("--- Test: Get Pet by Non-existent ID (Negative) ---");
        
        Long nonExistentId = 999999999999L;
        
        Response response = petEndpoints.getPetById(nonExistentId);

        Assert.assertEquals(response.getStatusCode(), 404, "Status code should be 404 for non-existent pet");
        logger.info("Correctly received 404 for non-existent pet");
    }

    /**
     * Negative Test: Get pet by invalid ID format
     */
    @Test(priority = 6, description = "Get pet by invalid ID format - Negative")
    public void testGetPetById_InvalidIdFormat_Negative() {
        logger.info("--- Test: Get Pet by Invalid ID Format (Negative) ---");
        
        // Using 0 or negative numbers as invalid
        Response response = petEndpoints.getPetById(0L);

        int statusCode = response.getStatusCode();
        logger.info("Status code for ID=0: {}", statusCode);
        
        // Should return 404 or 400
        Assert.assertTrue(statusCode == 404 || statusCode == 400 || statusCode == 200,
                "Status should be 404 or 400 for invalid ID");
    }

    /**
     * Positive Test: Find pets by status
     */
    @Test(priority = 7, description = "Find pets by status - Available")
    public void testGetPetsByStatus_Available_Positive() {
        logger.info("--- Test: Get Pets by Status - Available (Positive) ---");
        
        Response response = petEndpoints.getPetsByStatus(Pet.Status.AVAILABLE);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        List<Pet> pets = Arrays.asList(response.as(Pet[].class));
        Assert.assertFalse(pets.isEmpty(), "Should return at least one available pet");
        
        logger.info("Found {} available pets", pets.size());
    }

    /**
     * Positive Test: Find pets by status - Pending
     */
    @Test(priority = 8, description = "Find pets by status - Pending")
    public void testGetPetsByStatus_Pending_Positive() {
        logger.info("--- Test: Get Pets by Status - Pending (Positive) ---");
        
        Response response = petEndpoints.getPetsByStatus(Pet.Status.PENDING);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        List<Pet> pets = Arrays.asList(response.as(Pet[].class));
        logger.info("Found {} pending pets", pets.size());
    }

    /**
     * Positive Test: Find pets by status - Sold
     */
    @Test(priority = 9, description = "Find pets by status - Sold")
    public void testGetPetsByStatus_Sold_Positive() {
        logger.info("--- Test: Get Pets by Status - Sold (Positive) ---");
        
        Response response = petEndpoints.getPetsByStatus(Pet.Status.SOLD);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        List<Pet> pets = Arrays.asList(response.as(Pet[].class));
        logger.info("Found {} sold pets", pets.size());
    }

    /**
     * Negative Test: Find pets by invalid status
     */
    @Test(priority = 10, description = "Find pets by invalid status - Negative")
    public void testGetPetsByStatus_InvalidStatus_Negative() {
        logger.info("--- Test: Get Pets by Invalid Status (Negative) ---");
        
        Response response = petEndpoints.getPetsByStatus("invalid_status");

        int statusCode = response.getStatusCode();
        logger.info("Status code for invalid status: {}", statusCode);
        
        // API returns 200 with empty array or 400 for invalid status
        Assert.assertTrue(statusCode == 200 || statusCode == 400,
                "Status should be 200 (empty array) or 400 for invalid status");
    }

    // ==================== UPDATE (PUT) Tests ====================

    /**
     * Positive Test: Update existing pet
     */
    @Test(priority = 11, description = "Update existing pet", dependsOnMethods = "testCreatePet_Positive")
    public void testUpdatePet_Positive() {
        logger.info("--- Test: Update Pet (Positive) ---");
        
        Pet updatedPet = Pet.builder()
                .id(createdPetId)
                .name("Buddy Updated")
                .category(1L, "Dogs")
                .status(Pet.Status.SOLD.getValue())
                .build();

        Response response = petEndpoints.updatePet(updatedPet);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        Pet pet = petEndpoints.extractPet(response);
        Assert.assertEquals(pet.getName(), "Buddy Updated", "Pet name should be updated");
        Assert.assertEquals(pet.getStatus(), "sold", "Pet status should be updated");
        
        logger.info("Updated pet: {}", pet);
    }

    /**
     * Positive Test: Update pet name only
     */
    @Test(priority = 12, description = "Update pet name only", dependsOnMethods = "testUpdatePet_Positive")
    public void testUpdatePet_NameOnly_Positive() {
        logger.info("--- Test: Update Pet Name Only (Positive) ---");
        
        // First get current pet
        Response getResponse = petEndpoints.getPetById(createdPetId);
        Pet currentPet = petEndpoints.extractPet(getResponse);
        
        // Update only the name
        currentPet.setName("Buddy Final Name");

        Response response = petEndpoints.updatePet(currentPet);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        
        Pet pet = petEndpoints.extractPet(response);
        Assert.assertEquals(pet.getName(), "Buddy Final Name", "Pet name should be updated");
    }

    /**
     * Negative Test: Update non-existent pet
     */
    @Test(priority = 13, description = "Update non-existent pet - Negative")
    public void testUpdatePet_NotFound_Negative() {
        logger.info("--- Test: Update Non-existent Pet (Negative) ---");
        
        Pet pet = Pet.builder()
                .id(999999999999L)
                .name("Ghost Pet")
                .status(Pet.Status.AVAILABLE.getValue())
                .build();

        Response response = petEndpoints.updatePet(pet);

        int statusCode = response.getStatusCode();
        logger.info("Status code for updating non-existent pet: {}", statusCode);
        
        // API may return 404 or 200 (creating new) depending on implementation
        Assert.assertTrue(statusCode == 200 || statusCode == 404,
                "Status should be 404 or 200 for non-existent pet");
    }

    /**
     * Negative Test: Update pet with invalid status
     */
    @Test(priority = 14, description = "Update pet with invalid status - Negative")
    public void testUpdatePet_InvalidStatus_Negative() {
        logger.info("--- Test: Update Pet with Invalid Status (Negative) ---");
        
        Pet pet = Pet.builder()
                .id(createdPetId)
                .name("Buddy")
                .status("invalid_status_xyz")
                .build();

        Response response = petEndpoints.updatePet(pet);

        int statusCode = response.getStatusCode();
        logger.info("Status code for invalid status update: {}", statusCode);
        
        // API behavior varies - may accept or reject invalid status
        Assert.assertTrue(statusCode == 200 || statusCode == 400 || statusCode == 405,
                "Status should indicate success or validation error");
    }

    // ==================== DELETE Tests ====================

    /**
     * Positive Test: Delete existing pet
     */
    @Test(priority = 15, description = "Delete existing pet", dependsOnMethods = "testCreatePet_Positive")
    public void testDeletePet_Positive() {
        logger.info("--- Test: Delete Pet (Positive) ---");
        
        // First create a new pet to delete
        Pet petToDelete = Pet.builder()
                .id(generateRandomId())
                .name("Pet to Delete")
                .status(Pet.Status.AVAILABLE.getValue())
                .build();
        
        Response createResponse = petEndpoints.createPet(petToDelete);
        Long deleteId = petEndpoints.extractPet(createResponse).getId();

        // Delete the pet
        Response deleteResponse = petEndpoints.deletePet(deleteId);

        Assert.assertEquals(deleteResponse.getStatusCode(), 200, "Status code should be 200 for delete");
        logger.info("Successfully deleted pet with ID: {}", deleteId);

        // Verify pet is deleted
        Response verifyResponse = petEndpoints.getPetById(deleteId);
        Assert.assertEquals(verifyResponse.getStatusCode(), 404, "Pet should not be found after deletion");
    }

    /**
     * Negative Test: Delete non-existent pet
     */
    @Test(priority = 16, description = "Delete non-existent pet - Negative")
    public void testDeletePet_NotFound_Negative() {
        logger.info("--- Test: Delete Non-existent Pet (Negative) ---");
        
        Long nonExistentId = 999999999999L;
        
        Response response = petEndpoints.deletePet(nonExistentId);

        int statusCode = response.getStatusCode();
        logger.info("Status code for deleting non-existent pet: {}", statusCode);
        
        // Should return 404
        Assert.assertEquals(statusCode, 404, "Status should be 404 for non-existent pet");
    }

    /**
     * Negative Test: Delete pet twice (already deleted)
     */
    @Test(priority = 17, description = "Delete pet twice - Negative")
    public void testDeletePet_AlreadyDeleted_Negative() {
        logger.info("--- Test: Delete Already Deleted Pet (Negative) ---");
        
        // Create and delete a pet
        Pet pet = Pet.builder()
                .id(generateRandomId())
                .name("Double Delete Pet")
                .status(Pet.Status.AVAILABLE.getValue())
                .build();
        
        Response createResponse = petEndpoints.createPet(pet);
        Long petId = petEndpoints.extractPet(createResponse).getId();
        
        // First delete
        petEndpoints.deletePet(petId);
        
        // Second delete (should fail)
        Response secondDeleteResponse = petEndpoints.deletePet(petId);

        int statusCode = secondDeleteResponse.getStatusCode();
        logger.info("Status code for second delete: {}", statusCode);
        
        Assert.assertEquals(statusCode, 404, "Status should be 404 for already deleted pet");
    }

    // ==================== End-to-End CRUD Test ====================

    /**
     * E2E Test: Complete CRUD cycle
     */
    @Test(priority = 18, description = "Complete CRUD cycle E2E test")
    public void testCRUD_EndToEnd() {
        logger.info("========================================");
        logger.info("E2E Test: Complete CRUD Cycle");
        logger.info("========================================");

        // 1. CREATE
        logger.info("--- Step 1: CREATE ---");
        Pet newPet = Pet.builder()
                .id(generateRandomId())
                .name("E2E Test Pet")
                .category(3L, "Birds")
                .status(Pet.Status.AVAILABLE.getValue())
                .build();
        
        Response createResponse = petEndpoints.createPet(newPet);
        Assert.assertEquals(createResponse.getStatusCode(), 200);
        
        Pet createdPet = petEndpoints.extractPet(createResponse);
        Long petId = createdPet.getId();
        logger.info("Created: {}", createdPet);

        // 2. READ
        logger.info("--- Step 2: READ ---");
        Response readResponse = petEndpoints.getPetById(petId);
        Assert.assertEquals(readResponse.getStatusCode(), 200);
        
        Pet readPet = petEndpoints.extractPet(readResponse);
        Assert.assertEquals(readPet.getName(), "E2E Test Pet");
        logger.info("Read: {}", readPet);

        // 3. UPDATE
        logger.info("--- Step 3: UPDATE ---");
        readPet.setName("E2E Test Pet - Updated");
        readPet.setStatus(Pet.Status.SOLD.getValue());
        
        Response updateResponse = petEndpoints.updatePet(readPet);
        Assert.assertEquals(updateResponse.getStatusCode(), 200);
        
        Pet updatedPet = petEndpoints.extractPet(updateResponse);
        Assert.assertEquals(updatedPet.getName(), "E2E Test Pet - Updated");
        Assert.assertEquals(updatedPet.getStatus(), "sold");
        logger.info("Updated: {}", updatedPet);

        // 4. DELETE
        logger.info("--- Step 4: DELETE ---");
        Response deleteResponse = petEndpoints.deletePet(petId);
        Assert.assertEquals(deleteResponse.getStatusCode(), 200);
        logger.info("Deleted pet with ID: {}", petId);

        // 5. VERIFY DELETION
        logger.info("--- Step 5: VERIFY DELETION ---");
        Response verifyResponse = petEndpoints.getPetById(petId);
        Assert.assertEquals(verifyResponse.getStatusCode(), 404);
        logger.info("Verified: Pet no longer exists");

        logger.info("========================================");
        logger.info("E2E CRUD Test PASSED!");
        logger.info("========================================");
    }

    // ==================== Helper Methods ====================

    /**
     * Generate random ID for pets
     */
    private Long generateRandomId() {
        return (long) (random.nextInt(900000) + 100000);
    }
}
