package com.plants.qa.runner;

import io.cucumber.junit.platform.engine.Cucumber;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;

/**
 * Serenity Cucumber runner. Run all features by default.
 * Filter by tags: -Dcucumber.filter.tags="@ui" or "@api" or "@user" or "@admin"
 */
@Suite
@Cucumber
@SelectClasspathResource("features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:build/reports/cucumber/report.html")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.plants.qa")
public class RunCucumberTest {
}
