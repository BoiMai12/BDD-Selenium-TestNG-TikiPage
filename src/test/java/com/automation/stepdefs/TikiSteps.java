package com.automation.stepdefs;

import com.automation.driver.DriverManager;
import com.automation.pageobjects.ResultPage;
import com.automation.pageobjects.TikiPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import java.util.List;

public class TikiSteps {

    private TikiPage tikiPage;
    private ResultPage resultPage;

    @Given("^I am on the commercial website (.+)")
    public void iAmOnTheCommercialWebsiteUrl(String url) {
       tikiPage = new TikiPage();
       tikiPage.openWebsite(url);
       tikiPage.closePopup();
    }

    @When("^I search product (.+)")
    public void iSearchProductProduct_search(String productName) {
        tikiPage.sendDataSearch(productName);
        tikiPage.clickSearch();

    }


    @Then("^the products (.+) should be displayed on the Result page")
    public void theProductsProduct_searchShouldBeDisplayedOnTheResultPage(String expectedProductName) {
        resultPage = new ResultPage();
        resultPage.resultPageIsDisplayed();
        List<WebElement> products = resultPage.getProducts(expectedProductName);

        Assert.assertFalse(products.isEmpty(),
                "No product containing [" + expectedProductName + "] was found.");

        Assert.assertTrue(products.size() > 1,
                "Expected more than 1 product containing ["
                        + expectedProductName
                        + "], but found: "
                        + products.size());

        for (WebElement product : products) {
            String actualProductName = product.getText().trim();
            System.out.println("Found ProductName is " + actualProductName);
        }
    }


}
