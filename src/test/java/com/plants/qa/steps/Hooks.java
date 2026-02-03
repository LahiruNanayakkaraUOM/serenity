package com.plants.qa.steps;

import com.plants.qa.support.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Cucumber hooks: reset context after each scenario.
 */
public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        ScenarioContext.INSTANCE.reset();
    }

    @After
    public void afterScenario(Scenario scenario) {
        ScenarioContext.INSTANCE.reset();
    }
}
