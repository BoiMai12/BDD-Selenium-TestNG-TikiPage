package com.automation.driver;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    private static WebDriver driver;

    private DriverManager() {
        // Prevent creating DriverManager object directly
    }

    public static void createDriver() {

        System.setProperty(
                "webdriver.chrome.driver",
                "C:\\Drivers\\BrowserDiver\\chromedriver-win64\\chromedriver.exe"
        );


        if (driver != null) {
            return;
        }

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();

        // Block location permission
        prefs.put("profile.default_content_setting_values.geolocation", 2);

        // Block notifications
        prefs.put("profile.default_content_setting_values.notifications", 2);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--incognito");
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
    }

    public static WebDriver getDriver() {

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver has not been initialized. Call createDriver() first."
            );
        }

        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
