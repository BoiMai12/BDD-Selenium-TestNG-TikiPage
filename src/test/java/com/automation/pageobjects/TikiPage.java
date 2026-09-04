package com.automation.pageobjects;

import com.automation.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class TikiPage {
    private WebDriver webDriver;

    private String selectedProductName;

    public TikiPage() {
        this.webDriver = DriverManager.getDriver();

    }

    private By searchBox = By.xpath("//input[@data-view-id='main_search_form_input']");

    private By searchIcon = By.xpath("//button[@data-view-id='main_search_form_button']");

    private By resultPage = By.xpath("//span[contains(@title, 'Kết quả tìm kiếm ')]");
    private By productName(String productName) {
        return By.xpath("//h3[contains(normalize-space(), '" + productName + "')]");
    }
    private By popup = By.xpath("//*[@id=\"VIP_BUNDLE\"]//img[1]");


    public void openWebsite(String url) {
        webDriver.get(url);
    }
    public void sendDataSearch(String productName) {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        searchInput.clear();
        searchInput.sendKeys(productName);

    }
    public void closePopup() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
        WebElement closePopup = wait.until(ExpectedConditions.visibilityOfElementLocated(popup));
        closePopup.click();

    }


    public void clickSearch() {
        webDriver.findElement(searchIcon).click();
    }


    public Boolean returnToResultPage() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
        WebElement searchResult = wait.until(ExpectedConditions.visibilityOfElementLocated(resultPage));
        return searchResult.isDisplayed();
    }

   public List<WebElement> getProducts(String expectedProductName){
       WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
       try {
           return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                           productName(expectedProductName))
           );
       } catch (TimeoutException e) {
           return Collections.emptyList();
       }
   }




}
