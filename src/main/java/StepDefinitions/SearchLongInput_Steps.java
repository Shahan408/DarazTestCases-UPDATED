package StepDefinitions;

import Frameworks.pages.SearchLongInput_TC12;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class SearchLongInput_Steps {

    private static final Logger log =
            LoggerFactory.getLogger(SearchLongInput_Steps.class);

    SearchLongInput_TC12 longInput = new SearchLongInput_TC12();

    @When("User enters a very long text in the search bar")
    public void user_enters_a_very_long_text_in_the_search_bar() {

        longInput.enterSearchText(Constants.CHARACTER_LIMIT);
        log.info("User entered " + Constants.CHARACTER_LIMIT);
    }

    @And("User clicks search button")
    public void user_clicks_search_button() {
            longInput.clickSearch();
    }

    @Then("The system should display an error message for long input")
    public void The_system_should_display_an_error_message_for_long_input() {

        log.info("Validating error scenario for long input");

        Assert.assertTrue(longInput.isErrorMessageDisplayed(), "Expected error scenario but it was not handled");
    }
}