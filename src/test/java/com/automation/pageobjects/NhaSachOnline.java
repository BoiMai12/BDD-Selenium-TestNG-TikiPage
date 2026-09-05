package com.automation.pageobjects;

import com.automation.driver.DriverManager;
import com.automation.selenium.SeleniumActions;
import org.openqa.selenium.By;

public class NhaSachOnline {

    private final SeleniumActions selenium;

    public NhaSachOnline() {
        this.selenium =
                new SeleniumActions(DriverManager.getDriver());
    }
    private By menuName(String menuName) {
        return By.xpath("//a[@title='" + menuName + "']");
    }
    private By titlePage = By.xpath("//div[contains(@class,'product_list_top_categories')]/following-sibling::div//h1");

    private By bookCategory(String bookCategory) {
        return By.xpath("//div[normalize-space()='" + bookCategory + "']");
    }

    private final By product = By.xpath("(//a[@data-view-id='product_list_item'])[1]");

    private  By sellerLabel = By.xpath("//*[contains(@class,'seller-name')]//span");


    public void openWebsite(String url) {
        selenium.openUrl(url);
    }

    public void clickMenu(String menu) {
        selenium.waitForClickable(menuName(menu)).click();
    }
    public String getTitlePage(){
        return selenium.waitForVisible(titlePage).getText();
    }

    public void clickCategory(String bookCategory) {
        selenium.waitForVisible(bookCategory(bookCategory));
        selenium.waitForClickable(bookCategory(bookCategory)).click();
    }
    public boolean isSellerCategoryDisplay(String bookCategory) {
        selenium.scrollDownByPercentage(0.3);
        return selenium.isDisplayed(bookCategory(bookCategory));
    }

    public void chooseProduct() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        selenium.scrollToElement(product);
        selenium.waitForClickable(product).click();
    }


    public String getSellerName() {
       return selenium.getText(sellerLabel);
    }



}