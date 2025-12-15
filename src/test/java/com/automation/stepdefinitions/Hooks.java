package com.automation.stepdefinitions;

import com.automation.utils.ReportManager;
import com.aventstack.extentreports.Status;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        ReportManager.createTest(scenario.getName());
        ReportManager.getTest().log(Status.INFO, "Test started: " + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            ReportManager.getTest().log(Status.FAIL, "Test failed: " + scenario.getName());
        } else {
            ReportManager.getTest().log(Status.PASS, "Test passed: " + scenario.getName());
        }
    }
}