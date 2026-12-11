package com.automation.pageobjects;

import com.automation.driver.DriverManager;
import com.automation.selenium.SeleniumActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class NhaSachOnline {

    private final SeleniumActions selenium;

    public NhaSachOnline() {
        this.selenium =
                new SeleniumActions(DriverManager.getDriver());
    }
    private By menuName(String menuName) {
        return By.xpath("//a[@title='" + menuName + "']");
    }
    private final By titlePage = By.xpath("//div[contains(@class,'product_list_top_categories')]/following-sibling::div//h1");

    private By bookCategory(String bookCategory) {
        return By.xpath("//div[normalize-space()='" + bookCategory + "']");
    }

    private final By product = By.xpath("(//a[@data-view-id='product_list_item'])[1]");

    private final By sellerLabel = By.xpath("//*[contains(@class,'seller-name')]//span");

    private final By listProductPrice = By.xpath("//div[contains(@class,'gHqeOl')]/div//div[contains(@class,'price-discount__price')]");

    public void openWebsite(String url) {
        selenium.openUrl(url);
    }

    public void clickMenu(String menu) {
        selenium.waitForClickable(menuName(menu)).click();
    }
    public String getTitlePage(){
        return selenium.waitForVisible(titlePage).getText();
    }

    public List<Integer> getProductPrices() {
        selenium.scrollDownByPercentage(0.7);
        List<WebElement> priceElements =
                selenium.waitForAllVisible(listProductPrice);
        System.out.println("Total products found: " + priceElements.size());

        for (WebElement price : priceElements) {
            System.out.println("Product price: " + price.getText().trim());
        }
        List<Integer> prices = new ArrayList<>();
        for (WebElement element : priceElements) {
            String priceText = element.getText().trim();
            // Example: "109.000 ₫" -> "109000"
            String numberOnly = priceText.replaceAll("[^0-9]", "");
            int price = Integer.parseInt(numberOnly);
            prices.add(price);
        }

        return prices;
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