package com.plants.qa.steps;

import com.plants.qa.api.AuthApiClient;
import com.plants.qa.support.ScenarioContext;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

/**
 * Step definitions for API authentication (token for User/Admin).
 */
public class ApiAuthSteps {

    private final AuthApiClient authClient = new AuthApiClient();

    @Given("regular User is authenticated with valid token")
    public void regularUserAuthenticated() {
        String token = authClient.getUserToken();
        Assertions.assertThat(token).as("User token should be obtained").isNotBlank();
        ScenarioContext.INSTANCE.setAuthToken(token);
        ScenarioContext.INSTANCE.setCurrentRole("user");
    }

    @Given("regular user is authenticated with valid token")
    public void regularUserAuthenticatedAlias() {
        regularUserAuthenticated();
    }

    @Given("User is authenticated with valid User role access token")
    public void userAuthenticatedWithUserRole() {
        regularUserAuthenticated();
    }

    @Given("Admin user is authenticated with valid token")
    public void adminUserAuthenticated() {
        String token = authClient.getAdminToken();
        Assertions.assertThat(token).as("Admin token should be obtained").isNotBlank();
        ScenarioContext.INSTANCE.setAuthToken(token);
        ScenarioContext.INSTANCE.setCurrentRole("admin");
    }
}
