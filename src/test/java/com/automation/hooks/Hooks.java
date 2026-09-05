package com.automation.hooks;

import com.automation.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("===== BEFORE SCENARIO =====");
        DriverManager.createDriver();
    }

    @After
    public void tearDown() {
        System.out.println("===== AFTER SCENARIO =====");
        DriverManager.quitDriver();
    }
}