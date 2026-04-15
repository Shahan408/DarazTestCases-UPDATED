package StepDefinitions;

import Frameworks.pages.ValidProductSearch_TC01;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class ValidProductSearch_Steps {

    private static final Logger log = LoggerFactory.getLogger(ValidProductSearch_Steps.class);

    ValidProductSearch_TC01 searchPage = new ValidProductSearch_TC01();

    @Given("User is on Daraz Main Page")
    public void user_is_on_daraz_main_page() {
        searchPage.openLandingPage();
        log.info("User opened Daraz homepage");
    }

    @When("User searches for iPhone X")
    public void userSearchesForIPhoneX() {
        searchPage.enterSearchText(Constants.VALID_SEARCH);
        log.info("User entered iPhone X");
    }

    @And("User clicks on Search button")
    public void user_clicks_on_search_button() {
        searchPage.clickSearchButton();
        log.info("User clicked search button");
    }

    @Then("User should be able to see relevant products")
    public void user_should_be_able_to_see_relevant_products() {
        Assert.assertTrue(searchPage.isProductDisplayed("iPhone"));
        log.info("Relevant products are displayed");
    }


}
