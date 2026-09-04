package com.automation.stepdefs;

import com.automation.driver.DriverManager;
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
    @Before
    public void setUp() {
        DriverManager.createDriver();
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Given("^I am on the commercial website (.+)")
    public void iAmOnTheCommercialWebsiteUrl(String url) {
       tikiPage = new TikiPage();
       tikiPage.openWebsite(url);
    }

    @When("^I search product (.+)")
    public void iSearchProductProduct_search(String productName) {
        tikiPage.closePopup();
        tikiPage.sendDataSearch(productName);
        tikiPage.clickSearch();

    }







    @Then("^the products (.+) should be displayed on the Result page")
    public void theProductsProduct_searchShouldBeDisplayedOnTheResultPage(String expectedProductName) {
        List<WebElement> products =
                tikiPage.getProducts(expectedProductName);

        Assert.assertFalse(
                products.isEmpty(),
                "No product containing [" + expectedProductName + "] was found."
        );

        Assert.assertTrue(
                products.size() > 1,
                "Expected more than 1 product containing ["
                        + expectedProductName
                        + "], but found: "
                        + products.size()
        );

        for (WebElement product : products) {

            String actualProductName = product.getText().trim();

            Assert.assertTrue(
                    actualProductName.toLowerCase()
                            .contains(expectedProductName.toLowerCase()),
                    "Expected product to contain ["
                            + expectedProductName
                            + "] but actual product was ["
                            + actualProductName
                            + "]"
            );
        }
    }


}
