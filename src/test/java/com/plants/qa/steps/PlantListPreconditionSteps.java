package com.plants.qa.steps;

import io.cucumber.java.en.Given;
import net.serenitybdd.core.steps.UIInteractions;

/**
 * Precondition steps for plant list scenarios.
 * In a real project these might call API to seed data or assume test data exists.
 */
public class PlantListPreconditionSteps extends UIInteractions {

    @Given("plants {string}, {string}, and {string} exist in the system")
    public void plantsExistInSystem(String p1, String p2, String p3) {
        // Precondition: data exists. In integration tests, seed via API or DB.
    }

    @Given("no plants contain {string} in their names")
    public void noPlantsContainInNames(String substring) {
        // Precondition: ensure no plant has "Rose" in name, or use a unique search term.
    }

    @Given("plants exist in categories {string} and {string}")
    public void plantsExistInCategories(String c1, String c2) {
        // Precondition: categories and plants exist.
    }

    @Given("no plants exist for the category {string}")
    public void noPlantsExistForCategory(String category) {
        // Precondition: category exists but has no plants.
    }

    @Given("plants exist with various prices")
    public void plantsExistWithVariousPrices() {
        // Precondition: plants with different prices exist.
    }

    @Given("plant {string} exists with Quantity {string}")
    public void plantExistsWithQuantity(String plantName, String quantity) {
        // Precondition: plant with given quantity exists (e.g. Orchid/2, Bamboo/15).
    }
}
