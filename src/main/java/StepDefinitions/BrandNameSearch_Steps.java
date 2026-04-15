package StepDefinitions;

import Frameworks.pages.BrandNameSearch_TC02;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.logging.Logger;

public class BrandNameSearch_Steps {

    private static final Logger log = Logger.getLogger(BrandNameSearch_Steps.class.getName());

    BrandNameSearch_TC02 searchPage = new BrandNameSearch_TC02();

    @When("User searches for Samsung")
    public void userSearchesForSamsung() {
        searchPage.enterBrandName(Constants.BRAND_SEARCH);
        searchPage.clickSearchButton();
        log.info("User searched for Samsung");
    }

    @Then("User should be able to see different Samsung Mobiles")
    public void userShouldBeAbleToSeeDifferentSamsungMobiles() {
        boolean isDisplayed = searchPage.isProductDisplayed("Samsung");
        Assert.assertTrue(isDisplayed, "Samsung products are not displayed!");
        log.info("Samsung products are visible");
    }
}