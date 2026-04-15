package StepDefinitions;

import Frameworks.pages.SearchwithNoSpaces_TC05;
import Frameworks.utils.Constants;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;


public class SearchwithNoSpaces_Steps {

    private static final Logger log = LoggerFactory.getLogger(SearchwithNoSpaces_Steps.class);

    SearchwithNoSpaces_TC05 noSpaces = new SearchwithNoSpaces_TC05();

    @When("User searches for a product without spaces")
    public void user_searches_for_a_product_without_spaces() {
        noSpaces.searchProduct(Constants.NO_SPACES);
        log.info("User searched for a Product with No Spaces");

        noSpaces.clickSearchButton();



    }
    @Then("User should be able to see relevant search results with no space without affecting the output")
    public void user_should_see_results() {
        Assert.assertTrue(noSpaces.areSearchResultsDisplayed(Constants.NO_SPACES));
        log.info("Searched for "+ Constants.NO_SPACES);
    }

}
