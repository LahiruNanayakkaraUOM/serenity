package com.plants.qa.support;

/**
 * Holds data shared across steps in a scenario (e.g. auth token, last response).
 */
public enum ScenarioContext {

    INSTANCE;

    private String authToken;
    private String currentRole; // "admin" or "user"
    private io.restassured.response.Response lastApiResponse;
    private String lastAddedPlantName;

    public void setAuthToken(String token) {
        this.authToken = token;
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setCurrentRole(String role) {
        this.currentRole = role;
    }

    public String getCurrentRole() {
        return currentRole;
    }

    public void setLastApiResponse(io.restassured.response.Response response) {
        this.lastApiResponse = response;
    }

    public io.restassured.response.Response getLastApiResponse() {
        return lastApiResponse;
    }

    public void setLastAddedPlantName(String name) {
        this.lastAddedPlantName = name;
    }

    public String getLastAddedPlantName() {
        return lastAddedPlantName;
    }

    public void reset() {
        authToken = null;
        currentRole = null;
        lastApiResponse = null;
        lastAddedPlantName = null;
    }
}
