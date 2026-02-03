package com.plants.qa.api;

import com.plants.qa.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Client for login/auth API to obtain tokens for API tests.
 * Adjust path and body to match your application's auth endpoint.
 */
public class AuthApiClient {

    private static final String BASE = TestConfig.getRestBaseUrl();

    /**
     * Login and return token. Adjust endpoint and payload to your API.
     * Common patterns: POST /api/auth/login, POST /api/login, POST /oauth/token
     */
    public Response login(String username, String password) {
        return RestAssured.given()
                .baseUri(BASE)
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "username", username,
                        "password", password
                ))
                .when()
                .post("/api/auth/login");
    }

    /**
     * Extract Bearer token from login response. Adjust key to your API (e.g. "token", "access_token").
     */
    public String extractToken(Response loginResponse) {
        String token = loginResponse.path("token");
        if (token == null) token = loginResponse.path("access_token");
        if (token == null) token = loginResponse.path("accessToken");
        return token;
    }

    public String getAdminToken() {
        Response r = login(TestConfig.getAdminUsername(), TestConfig.getAdminPassword());
        return extractToken(r);
    }

    public String getUserToken() {
        Response r = login(TestConfig.getUserUsername(), TestConfig.getUserPassword());
        return extractToken(r);
    }
}
