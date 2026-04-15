package StepDefinitions;

import Frameworks.pages.SearchwithExtraSpaces_TC04;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class SearchwithExtraSpaces_Steps {

    private static final Logger log = LoggerFactory.getLogger(SearchwithExtraSpaces_Steps.class);

    SearchwithExtraSpaces_TC04 extraSpaces = new SearchwithExtraSpaces_TC04();

    @When("User searches with any product with extra spaces")
    public void user_searches_with_any_product_with_extra_spaces() {

            extraSpaces.searchProduct(Constants.EXTRA_SPACES);
            log.info("User search for a Product with Extra Spaces");

            extraSpaces.clickSearchButton();
    }

    @Then("User should be able to see relevant search results with extra spaces without affecting the output")
    public void user_should_be_able_to_see_relevant_search_results_without_affecting_the_output() {
        Assert.assertTrue(extraSpaces.areSearchResultsDisplayed(Constants.EXTRA_SPACES));
        log.info("Searched for "+ Constants.EXTRA_SPACES);
    }
}
