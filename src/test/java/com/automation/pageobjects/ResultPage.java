package com.automation.pageobjects;

import com.automation.driver.DriverManager;
import com.automation.selenium.SeleniumActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ResultPage {

    private final SeleniumActions selenium;

    public ResultPage() {
        this.selenium =
                new SeleniumActions(DriverManager.getDriver());
    }

    private final By resultPage =
            By.xpath("//span[contains(@title, 'Kết quả tìm kiếm ')]");


    private By productName(String productName) {
        return By.xpath(
                "//h3[contains(normalize-space(), '" + productName + "')]"
        );
    }

    public boolean resultPageIsDisplayed() {
        return selenium.isDisplayed(resultPage);
    }

    public List<WebElement> getProducts(String expectedProductName) {
        return selenium.waitForAllVisible(productName(expectedProductName));
    }
}