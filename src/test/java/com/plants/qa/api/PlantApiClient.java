package com.plants.qa.api;

import com.plants.qa.api.dto.PlantRequest;
import com.plants.qa.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

/**
 * REST client for Plant API. Uses RestAssured with Serenity reporting.
 */
public class PlantApiClient {

    private static final String BASE = TestConfig.getRestBaseUrl();
    private String authToken;

    public PlantApiClient withToken(String token) {
        this.authToken = token;
        return this;
    }

    private RequestSpecification given() {
        RequestSpecification spec = RestAssured.given()
                .baseUri(BASE)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
        if (authToken != null && !authToken.isEmpty()) {
            spec.header("Authorization", "Bearer " + authToken);
        }
        return spec;
    }

    public Response getPagedPlants(Map<String, Object> queryParams) {
        return given()
                .queryParams(queryParams)
                .when()
                .get("/api/plants/paged");
    }

    public Response getPlantById(int id) {
        return given()
                .when()
                .get("/api/plants/" + id);
    }

    public Response createPlant(int categoryId, PlantRequest body) {
        return given()
                .body(body)
                .when()
                .post("/api/plants/category/" + categoryId);
    }

    public Response updatePlant(int plantId, PlantRequest body) {
        return given()
                .body(body)
                .when()
                .put("/api/plants/" + plantId);
    }

    public Response deletePlant(int plantId) {
        return given()
                .when()
                .delete("/api/plants/" + plantId);
    }
}
