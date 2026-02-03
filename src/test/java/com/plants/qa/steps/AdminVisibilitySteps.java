package com.plants.qa.steps;

import com.plants.qa.config.TestConfig;
import com.plants.qa.pages.LoginPage;
import com.plants.qa.pages.PlantListPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.steps.UIInteractions;
import org.assertj.core.api.Assertions;

/**
 * Step definitions for Admin vs User visibility: Add Plant button, Edit, Delete.
 */
public class AdminVisibilitySteps extends UIInteractions {

    private LoginPage loginPage() { return new LoginPage(getDriver()); }
    private PlantListPage plantListPage() { return new PlantListPage(getDriver()); }

    @Given("accounts exist for Admin and User roles")
    public void accountsExistForAdminAndUser() {
        // Precondition: test data exists.
    }

    @Then("{string} button is visible")
    public void addPlantButtonIsVisible(String buttonText) {
        if ("Add a Plant".equals(buttonText)) {
            Assertions.assertThat(plantListPage().isAddPlantButtonVisible())
                    .as("Add a Plant button should be visible for Admin").isTrue();
        }
    }

    @Then("{string} button is NOT visible")
    public void addPlantButtonIsNotVisible(String buttonText) {
        if ("Add a Plant".equals(buttonText)) {
            Assertions.assertThat(plantListPage().isAddPlantButtonVisible())
                    .as("Add a Plant button should NOT be visible for User").isFalse();
        }
    }

    @Then("{string} action is visible under Actions column for each plant in the list")
    public void editActionVisibleForEachPlant(String action) {
        if ("Edit".equals(action)) {
            Assertions.assertThat(plantListPage().isEditActionVisible())
                    .as("Edit action should be visible for Admin").isTrue();
        } else if ("Delete".equals(action)) {
            Assertions.assertThat(plantListPage().isDeleteActionVisible())
                    .as("Delete action should be visible for Admin").isTrue();
        }
    }

    @Then("{string} action is NOT visible under Actions column for any plant in the list")
    public void editActionNotVisibleForAnyPlant(String action) {
        if ("Edit".equals(action)) {
            Assertions.assertThat(plantListPage().isEditActionVisible())
                    .as("Edit action should NOT be visible for User").isFalse();
        } else if ("Delete".equals(action)) {
            Assertions.assertThat(plantListPage().isDeleteActionVisible())
                    .as("Delete action should NOT be visible for User").isFalse();
        }
    }
}
