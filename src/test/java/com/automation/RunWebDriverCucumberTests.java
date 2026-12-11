package com.automation;

import io.cucumber.testng.*;

@CucumberOptions(
        glue = {
                "com.automation.stepdefs",
                "com.automation.hooks"
        },
        features = "src/test/resources/features/test/BookSeller.feature",
        tags = "@regression",
        plugin = {
                "pretty",
                "html:reports/tests/cucumber/cucumber-pretty.html",
                "testng:reports/tests/cucumber/testng/cucumber.xml",
                "json:reports/tests/cucumber/json/cucumberTestReport.json"
        }
)
public class RunWebDriverCucumberTests extends AbstractTestNGCucumberTests {}
