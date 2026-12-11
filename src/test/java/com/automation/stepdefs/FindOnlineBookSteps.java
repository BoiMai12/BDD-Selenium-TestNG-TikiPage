package com.automation.stepdefs;

import com.automation.pageobjects.NhaSachOnline;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Collections;
import java.util.List;

public class FindOnlineBookSteps {

    private NhaSachOnline nhaSachOnline;


    @When("^I am navigate to the page (.+)")
    public void iAmNavigateToThePageMenu(String menu) {
        nhaSachOnline = new NhaSachOnline();
        nhaSachOnline.clickMenu(menu);
//        String actualPage = nhaSachOnline.getTitlePage();
//        Assert.assertTrue(actualPage.toLowerCase().contains(menu.toLowerCase()),
//                "Expected menu [" + menu + "], but actual menu was [" + actualPage + "]"
//        );
    }

    @And("^choose the (.+) on the page")
    public void chooseTheSellerOnThePage(String bookCategory) {
//            String actualPage = nhaSachOnline.getTitlePage();
//            Assert.assertTrue(nhaSachOnline.isSellerCategoryDisplay(bookCategory), " Expected menu   "+ actualPage+"");

            nhaSachOnline.clickCategory(bookCategory);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @And("Pick random the product after filter the seller")
    public void pickRandomTheProductAfterFilterTheSeller() {
        nhaSachOnline.chooseProduct();
    }

    @Then("^the products (.+) should be displayed on the product detail page")
    public void theProductsSellerShouldBeDisplayedOnTheProductDetailPage(String seller) {
        String actualSellerLabel = nhaSachOnline.getSellerName();
        Assert.assertTrue(actualSellerLabel.toLowerCase().contains(seller.toLowerCase()),
                "Expected menu [" + seller + "], but actual menu was [" + actualSellerLabel + "]"
        );
//        Assert.assertEquals(actualSellerLabel, seller, " Seller label is correct");

    }

    @And("Get all price of the list book and find the lowest price")
    public void getAllPriceOfTheListBookAndFindTheLowestPrice() {
        List<Integer> prices =
                nhaSachOnline.getProductPrices();

        Assert.assertFalse(
                prices.isEmpty(),
                "No product prices were found."
        );

        System.out.println("All prices: " + prices);

        int lowestPrice = Collections.min(prices);

        System.out.println("Lowest price: " + lowestPrice);
    }
}
