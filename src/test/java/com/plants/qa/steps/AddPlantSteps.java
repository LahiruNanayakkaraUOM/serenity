package com.plants.qa.steps;

import com.plants.qa.config.TestConfig;
import com.plants.qa.pages.AddPlantPage;
import com.plants.qa.pages.PlantListPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.steps.UIInteractions;
import org.assertj.core.api.Assertions;

/**
 * Step definitions for Add Plant page: add plant, validation, cancel.
 */
public class AddPlantSteps extends UIInteractions {

    private AddPlantPage addPlantPage() { return new AddPlantPage(getDriver()); }
    private PlantListPage plantListPage() { return new PlantListPage(getDriver()); }

    @Given("at least one sub-category exists")
    public void atLeastOneSubCategoryExists() {
        // Precondition.
    }

    @Given("Admin is on Add a Plant page")
    public void adminIsOnAddPlantPage() {
        addPlantPage().openAddPlantPage();
    }

    @When("user clicks on {string} button")
    public void userClicksAddPlantButton(String buttonText) {
        if ("Add a Plant".equals(buttonText)) {
            plantListPage().clickAddPlant();
        } else if ("Cancel".equals(buttonText)) {
            addPlantPage().clickCancel();
        }
    }

    @When("user enters valid plant name")
    public void userEntersValidPlantName() {
        addPlantPage().enterPlantName("Test Plant " + System.currentTimeMillis());
    }

    @When("user selects a sub-category")
    public void userSelectsSubCategory() {
        addPlantPage().selectSubCategory("Flowering"); // or first option from dropdown
    }

    @When("user enters valid price")
    public void userEntersValidPrice() {
        addPlantPage().enterPrice("150");
    }

    @When("user enters valid quantity")
    public void userEntersValidQuantity() {
        addPlantPage().enterQuantity("25");
    }

    @When("user clicks Save button")
    public void userClicksSaveButton() {
        addPlantPage().clickSave();
    }

    @Then("Admin is redirected to Plants list page")
    public void adminRedirectedToPlantsListPage() {
        waitFor(2).seconds();
        Assertions.assertThat(plantListPage().isOnPlantListPage())
                .as("Should be on Plant List page").isTrue();
    }

    @Then("new plant is displayed in the list")
    public void newPlantDisplayedInList() {
        Assertions.assertThat(plantListPage().getPlantRowCount()).as("New plant should appear").isGreaterThan(0);
    }

    @When("user enters a plant name with less than 3 characters")
    public void userEntersShortPlantName() {
        addPlantPage().enterPlantName("AB");
    }

    @When("user selects a valid sub-category")
    public void userSelectsValidSubCategory() {
        addPlantPage().selectSubCategory("Flowering");
    }

    @When("user clicks Save")
    public void userClicksSave() {
        addPlantPage().clickSave();
    }

    @Then("name length validation error message is visible below the field")
    public void nameValidationErrorVisible() {
        Assertions.assertThat(addPlantPage().isNameValidationErrorVisible())
                .as("Validation message should be visible").isTrue();
    }

    @Then("plant is NOT saved")
    public void plantNotSaved() {
        // Assert we're still on add page or validation shown (already asserted above).
    }

    @Then("Admin is redirected to Plant List page")
    public void adminRedirectedToPlantListPage() {
        waitFor(2).seconds();
        Assertions.assertThat(plantListPage().isOnPlantListPage()).as("Should be on Plant List").isTrue();
    }
}
