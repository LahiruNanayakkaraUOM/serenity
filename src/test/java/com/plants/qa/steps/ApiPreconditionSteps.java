package com.plants.qa.steps;

import io.cucumber.java.en.Given;

/**
 * Precondition steps for API scenarios.
 */
public class ApiPreconditionSteps {

    @Given("at least 4 plants exist in the database")
    public void atLeast4PlantsExist() {
        // Precondition: seed data or assume test data exists.
    }

    @Given("plants {string}, {string}, and {string} exist in database")
    public void plantsExistInDatabase(String p1, String p2, String p3) {
        // Precondition.
    }

    @Given("plants exist in category {string} with id {int} and {string} with id {int}")
    public void plantsExistInCategoriesWithIds(String c1, int id1, String c2, int id2) {
        // Precondition.
    }

    @Given("at least one sub-category exists in the system")
    public void atLeastOneSubCategoryExists() {
        // Precondition.
    }

    @Given("at least one plant exists with id {int}")
    public void atLeastOnePlantExistsWithId(int id) {
        // Precondition.
    }

    @Given("plant with Id {int} exists in the system")
    public void plantWithIdExists(int id) {
        // Precondition.
    }

    @Given("two sub-categories exist Flowering id 3 and Succulent id 4")
    public void twoSubCategoriesExist() {
        // Precondition.
    }

    @Given("plant with id 1 exists with name {string} price {int} quantity {int} category Flowering")
    public void plantWithDetailsExists(String name, int price, int quantity) {
        // Precondition.
    }

    @Given("parent category {string} with id {int} exists in the system")
    public void parentCategoryExists(String name, int id) {
        // Precondition.
    }

    @Given("at least one plant exist in the system")
    public void atLeastOnePlantExists() {
        // Precondition for UI admin visibility.
    }
}
