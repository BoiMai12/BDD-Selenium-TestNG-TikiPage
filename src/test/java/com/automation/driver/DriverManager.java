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

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        ChromeDriver chromeDriver = (ChromeDriver) driver;

        Map<String, Object> permission = new HashMap<>();
        permission.put("name", "geolocation");

        Map<String, Object> params = new HashMap<>();
        params.put("permission", permission);
        params.put("setting", "denied");
        params.put("origin", "https://tiki.vn");

        chromeDriver.executeCdpCommand(
                "Browser.setPermission",
                params
        );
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
