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
 * Step definitions for login and navigation.
 */
public class LoginSteps extends UIInteractions {

    private LoginPage loginPage() { return new LoginPage(getDriver()); }
    private PlantListPage plantListPage() { return new PlantListPage(getDriver()); }

    @Given("user is logged in")
    public void userIsLoggedIn() {
        loginPage().openLoginPage();
        loginPage().loginAs(TestConfig.getUserUsername(), TestConfig.getUserPassword());
        getDriver().get(TestConfig.getBaseUrl() + "/ui/plants");
    }

    @Given("Admin is logged in")
    public void adminIsLoggedIn() {
        loginPage().openLoginPage();
        loginPage().loginAs(TestConfig.getAdminUsername(), TestConfig.getAdminPassword());
        getDriver().get(TestConfig.getBaseUrl() + "/ui/plants");
    }

    @When("user logs in with Admin credentials")
    public void userLogsInWithAdminCredentials() {
        loginPage().openLoginPage();
        loginPage().loginAs(TestConfig.getAdminUsername(), TestConfig.getAdminPassword());
    }

    @When("user logs in with User credentials")
    public void userLogsInWithUserCredentials() {
        loginPage().openLoginPage();
        loginPage().loginAs(TestConfig.getUserUsername(), TestConfig.getUserPassword());
    }

    @When("user logs out")
    public void userLogsOut() {
        getDriver().get(TestConfig.getBaseUrl() + "/ui/logout");
        waitFor(2).seconds();
    }

    @When("user navigates to Plant List page")
    public void userNavigatesToPlantListPage() {
        plantListPage().openPlantListPage();
    }

    @Then("user is redirected to Login page")
    public void userIsRedirectedToLoginPage() {
        Assertions.assertThat(loginPage().isOnLoginPage()).as("Should be on login page").isTrue();
    }

    @Given("user is on Plant List page")
    public void userIsOnPlantListPage() {
        plantListPage().openPlantListPage();
    }
}
