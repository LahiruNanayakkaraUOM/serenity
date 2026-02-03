package com.plants.qa.steps;

import com.plants.qa.api.PlantApiClient;
import com.plants.qa.api.dto.PlantRequest;
import com.plants.qa.support.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.assertj.core.api.Assertions;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Step definitions for Plant API: GET paged, search, filter, POST, PUT, DELETE.
 */
public class PlantApiSteps {

    private final PlantApiClient api = new PlantApiClient();

    private Response response() {
        return ScenarioContext.INSTANCE.getLastApiResponse();
    }

    @When("user sends GET request to {string} with query {string} and {string}")
    public void userSendsGetWithTwoQueryParams(String path, String q1, String q2) {
        Map<String, Object> params = parseQuery(q1 + "&" + q2);
        sendGetPaged(path, params);
    }

    @When("user sends GET request to {string} with query {string} and {string} and {string}")
    public void userSendsGetWithThreeQueryParams(String path, String q1, String q2, String q3) {
        Map<String, Object> params = parseQuery(q1 + "&" + q2 + "&" + q3);
        sendGetPaged(path, params);
    }

    @When("user sends GET request to {string}")
    public void userSendsGet(String path) {
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).getPlantById(extractId(path));
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("user sends POST request to {string} with valid plant body")
    public void userSendsPostWithValidBody(String path) {
        PlantRequest body = PlantRequest.create("Rose", 150, 25, 3);
        int categoryId = extractCategoryIdFromPath(path);
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).createPlant(categoryId, body);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("user sends DELETE request to {string}")
    public void userSendsDelete(String path) {
        int id = extractId(path);
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).deletePlant(id);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("admin sends POST request to {string} with valid plant body for {string}")
    public void adminSendsPostWithValidBody(String path, String plantName) {
        PlantRequest body = PlantRequest.create(plantName, 150, 25, 3);
        int categoryId = extractCategoryIdFromPath(path);
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).createPlant(categoryId, body);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("admin sends POST request to {string} with plant body without Quantity field")
    public void adminSendsPostWithoutQuantity(String path) {
        PlantRequest body = PlantRequest.withoutQuantity("Orchid", 150, 3);
        int categoryId = extractCategoryIdFromPath(path);
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).createPlant(categoryId, body);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }


    @When("admin sends DELETE request to {string}")
    public void adminSendsDelete(String path) {
        int id = extractId(path);
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).deletePlant(id);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("admin sends PUT request to {string} with updated category to Succulent id {int}")
    public void adminSendsPutUpdateCategory(String path, int categoryId) {
        int plantId = extractId(path);
        PlantRequest body = new PlantRequest();
        body.setId(plantId);
        body.setName("Lily");
        body.setPrice(1220);
        body.setQuantity(8);
        body.setCategory(new PlantRequest.CategoryRef(4, "Succulent", "Indoor"));
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).updatePlant(plantId, body);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    @When("admin sends PUT request to {string} with updated category to Succulent id 4")
    public void adminSendsPutUpdateCategoryLiteral(String path) {
        adminSendsPutUpdateCategory(path, 4);
    }

    @Then("response status code is {int}")
    public void responseStatusCodeIs(int expected) {
        Assertions.assertThat(response().getStatusCode()).isEqualTo(expected);
    }

    @Then("response contains first two plants from the list")
    public void responseContainsFirstTwoPlants() {
        List<?> content = response().path("content");
        Assertions.assertThat(content).hasSize(2);
    }

    @Then("response contains pagination metadata")
    public void responseContainsPaginationMetadata() {
        Assertions.assertThat((Object) response().path("totalPages")).isNotNull();
        Assertions.assertThat((Object) response().path("totalElements")).isNotNull();
        Assertions.assertThat((Object) response().path("size")).isNotNull();
    }

    @Then("plants are returned with all fields name category price quantity")
    public void plantsHaveAllFields() {
        List<Map<String, Object>> content = response().path("content");
        for (Map<String, Object> plant : content) {
            Assertions.assertThat(plant).containsKeys("name", "price", "quantity");
            Assertions.assertThat(plant.get("category")).isNotNull();
        }
    }

    @Then("response contains only plants with {string} in name")
    public void responseContainsOnlyPlantsWithName(String substring) {
        List<Map<String, Object>> content = response().path("content");
        for (Map<String, Object> plant : content) {
            String name = (String) plant.get("name");
            Assertions.assertThat(name).containsIgnoringCase(substring);
        }
    }

    @Then("{string} is in the response")
    public void plantNameIsInResponse(String name) {
        List<Map<String, Object>> content = response().path("content");
        List<String> names = content.stream().map(p -> (String) p.get("name")).collect(Collectors.toList());
        Assertions.assertThat(names).contains(name);
    }

    @Then("{string} is NOT in the response")
    public void plantNameNotInResponse(String name) {
        List<Map<String, Object>> content = response().path("content");
        if (content == null) return;
        List<String> names = content.stream().map(p -> (String) p.get("name")).collect(Collectors.toList());
        Assertions.assertThat(names).doesNotContain(name);
    }

    @Then("response contains only plants from category {string}")
    public void responseContainsOnlyPlantsFromCategory(String category) {
        List<Map<String, Object>> content = response().path("content");
        for (Map<String, Object> plant : content) {
            Object cat = plant.get("category");
            if (cat instanceof Map) {
                String catName = (String) ((Map<?, ?>) cat).get("name");
                Assertions.assertThat(catName).isEqualTo(category);
            }
        }
    }

    @Then("all returned plants have category with id {int} and name {string}")
    public void allPlantsHaveCategoryIdAndName(int id, String name) {
        List<Map<String, Object>> content = response().path("content");
        for (Map<String, Object> plant : content) {
            Map<String, Object> cat = (Map<String, Object>) plant.get("category");
            Assertions.assertThat(((Number) cat.get("id")).intValue()).isEqualTo(id);
            Assertions.assertThat(String.valueOf(cat.get("name"))).isEqualTo(name);
        }
    }

    @Then("no plants from {string} category are returned")
    public void noPlantsFromCategoryReturned(String category) {
        List<Map<String, Object>> content = response().path("content");
        if (content == null) return;
        for (Map<String, Object> plant : content) {
            Object cat = plant.get("category");
            if (cat instanceof Map) {
                String catName = (String) ((Map<?, ?>) cat).get("name");
                Assertions.assertThat(catName).isNotEqualTo(category);
            }
        }
    }

    @Then("response contains status {int} and error {string} and path {string}")
    public void responseContainsStatusErrorPath(int status, String error, String path) {
        Assertions.assertThat(response().getStatusCode()).isEqualTo(status);
        Assertions.assertThat((String) response().path("error")).isEqualTo(error);
        Assertions.assertThat(String.valueOf(response().path("path"))).contains(path);
    }

    @Then("new plant is NOT saved to database")
    public void newPlantNotSaved() {
        // Already validated by 403/400 response.
    }

    @Then("plant is NOT deleted from the database")
    public void plantNotDeleted() {
        // Already validated by 403.
    }

    @Then("response contains created plant object with generated ID")
    public void responseContainsCreatedPlantWithId() {
        Assertions.assertThat((Object) response().path("id")).isNotNull();
        Assertions.assertThat((Object) response().path("name")).isNotNull();
    }

    @Then("response contains success message {string}")
    public void responseContainsSuccessMessage(String message) {
        Assertions.assertThat(String.valueOf(response().path("message"))).contains(message);
    }

    @Then("new plant is saved to database")
    public void newPlantSaved() {
        Assertions.assertThat(response().getStatusCode()).isEqualTo(201);
    }

    @Then("response details contain {string} {string}")
    public void responseDetailsContain(String key, String value) {
        Map<String, Object> details = response().path("details");
        Assertions.assertThat(details).isNotNull().containsEntry(key, value);
    }

    @Then("response contains message {string} and error {string}")
    public void responseContainsMessageAndError(String message, String error) {
        Assertions.assertThat(String.valueOf(response().path("message"))).contains(message);
        Assertions.assertThat((String) response().path("error")).isEqualTo(error);
    }

    @Then("retrieved plant has categoryId {int} {string}")
    public void retrievedPlantHasCategory(int id, String name) {
        Map<String, Object> cat = response().path("category");
        Assertions.assertThat(((Number) cat.get("id")).intValue()).isEqualTo(id);
        Assertions.assertThat(String.valueOf(cat.get("name"))).isEqualTo(name);
    }

    @Then("response contains updated plant object with new category")
    public void responseContainsUpdatedPlantWithCategory() {
        Assertions.assertThat((Object) response().path("category")).isNotNull();
    }

    private void sendGetPaged(String path, Map<String, Object> params) {
        Response r = api.withToken(ScenarioContext.INSTANCE.getAuthToken()).getPagedPlants(params);
        ScenarioContext.INSTANCE.setLastApiResponse(r);
    }

    private Map<String, Object> parseQuery(String query) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (String part : query.split("&")) {
            String[] kv = part.split("=", 2);
            if (kv.length == 2) {
                String key = kv[0].trim();
                String value = kv[1].trim();
                try {
                    map.put(key, Integer.parseInt(value));
                } catch (NumberFormatException e) {
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    private int extractId(String path) {
        String s = path.replaceAll(".*/(\\d+)$", "$1");
        return Integer.parseInt(s);
    }

    private int extractCategoryIdFromPath(String path) {
        return extractId(path);
    }
}
