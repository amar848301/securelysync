package com.automation.stepdefinitions;

import com.automation.client.ApiClient;
import com.automation.config.ConfigManager;
import com.automation.utils.ReportManager;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationSteps {
    private Map<String, String> credentials;
    private Response response;

    @Given("I have valid client credentials")
    public void i_have_valid_client_credentials() {
        credentials = new HashMap<>();
        credentials.put("organization_id", ConfigManager.getTestOrganizationId());
        credentials.put("email", ConfigManager.getTestEmail());
        credentials.put("password", ConfigManager.getTestPassword());
        
        ReportManager.getTest().log(Status.INFO, "Valid credentials prepared for testing");
    }

    @Given("I have invalid client credentials")
    public void i_have_invalid_client_credentials() {
        credentials = new HashMap<>();
        credentials.put("organization_id", "invalid_org");
        credentials.put("email", "invalid@email.com");
        credentials.put("password", "wrongpassword");
        
        ReportManager.getTest().log(Status.INFO, "Invalid credentials prepared for testing");
    }

    @When("I send a POST request to {string} with the credentials")
    public void i_send_a_post_request_to_with_the_credentials(String endpoint) {
        response = ApiClient.post(endpoint, credentials);
        
        ReportManager.getTest().log(Status.INFO, 
            String.format("POST request sent to %s with credentials", endpoint));
        ReportManager.getTest().log(Status.INFO, 
            String.format("Response Status: %d", response.getStatusCode()));
        ReportManager.getTest().log(Status.INFO, 
            String.format("Response Body: %s", response.getBody().asString()));
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        
        if (actualStatusCode == expectedStatusCode) {
            ReportManager.getTest().log(Status.PASS, 
                String.format("Status code validation passed. Expected: %d, Actual: %d", 
                expectedStatusCode, actualStatusCode));
        } else {
            ReportManager.getTest().log(Status.FAIL, 
                String.format("Status code validation failed. Expected: %d, Actual: %d", 
                expectedStatusCode, actualStatusCode));
        }
        
        Assert.assertEquals(actualStatusCode, expectedStatusCode, 
            "Status code mismatch");
    }

    @Then("the response should contain authentication token")
    public void the_response_should_contain_authentication_token() {
        String responseBody = response.getBody().asString();
        
        // Check for common token fields
        boolean hasToken = responseBody.contains("token") || 
                          responseBody.contains("access_token") || 
                          responseBody.contains("jwt") ||
                          responseBody.contains("authToken");
        
        if (hasToken) {
            ReportManager.getTest().log(Status.PASS, 
                "Authentication token found in response");
        } else {
            ReportManager.getTest().log(Status.FAIL, 
                "Authentication token not found in response");
        }
        
        Assert.assertTrue(hasToken, "Authentication token not found in response");
    }

    @Then("the response should contain error message")
    public void the_response_should_contain_error_message() {
        String responseBody = response.getBody().asString();
        
        boolean hasError = responseBody.contains("error") || 
                          responseBody.contains("message") || 
                          responseBody.contains("invalid") ||
                          responseBody.contains("unauthorized");
        
        if (hasError) {
            ReportManager.getTest().log(Status.PASS, 
                "Error message found in response");
        } else {
            ReportManager.getTest().log(Status.FAIL, 
                "Error message not found in response");
        }
        
        Assert.assertTrue(hasError, "Error message not found in response");
    }
}