package com.automation.pageobjects;

import com.automation.driver.DriverManager;
import com.automation.selenium.SeleniumActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class TikiPage {

    private final SeleniumActions selenium;

    public TikiPage() {
        this.selenium =
                new SeleniumActions(DriverManager.getDriver());
    }

    private final By searchBox =
            By.xpath("//input[@data-view-id='main_search_form_input']");

    private final By searchIcon =
            By.xpath("//button[@data-view-id='main_search_form_button']");

    private final By resultPage = By.xpath("//span[contains(@title, 'Kết quả tìm kiếm ')]");
    private final By popup =By.xpath("//*[@id=\"VIP_BUNDLE\"]//img[1]");;



    public void openWebsite(String url) {
        selenium.openUrl(url);
    }

    public void sendDataSearch(String productName) {
        selenium.sendKeys(searchBox, productName);
    }

    public void closePopup() {
        selenium.click(popup);
    }

    public void clickSearch() {
        selenium.click(searchIcon);
    }

    public boolean returnToResultPage() {
        return selenium.isDisplayed(resultPage);
    }

}