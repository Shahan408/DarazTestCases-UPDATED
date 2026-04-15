package StepDefinitions;

import Frameworks.pages.CaseInsensitiveSearch_TC03;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;

import java.util.logging.Logger;

public class CaseInsensitiveSearch_Steps {

    private static final Logger log = Logger.getLogger(CaseInsensitiveSearch_Steps.class.getName());

    CaseInsensitiveSearch_TC03 searchPage = new CaseInsensitiveSearch_TC03();

    @When("User searches for MOBILE")
    public void user_searches_for_mobile_uppercase() {
        searchPage.enterSearchText(Constants.INSENSITIVE_SEARCH);
        searchPage.clickSearchButton();
        log.info("User searched for MOBILE");
    }

    @When("User searches for mobile")
    public void user_searches_for_mobile_lowercase() {
        searchPage.enterSearchText(Constants.INSENSITIVE_SEARCH2);
        searchPage.clickSearchButton();
        log.info("User searched for mobile");
    }

    @And("User goes back to homepage")
    public void user_goes_back_to_homepage() {
        searchPage.goBackToHomePage();
    }

    @Then("User should be able to see different Mobiles")
    public void user_should_be_able_to_see_different_mobiles() {
        log.info("Results are displayed");
    }
}