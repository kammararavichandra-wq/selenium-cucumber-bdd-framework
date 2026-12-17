package com.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Re-runs only the scenarios that failed in the last run (listed in target/failed_scenarios.txt).
 * mvn test -DsuiteXmlFile=testng-rerun.xml
 */
@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue = {"com.qa.stepdefinitions", "com.qa.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/rerun.html"
        },
        monochrome = true
)
public class FailedTestRunner extends AbstractTestNGCucumberTests {
}
