package StepDefinitions;

import Frameworks.pages.DuplicateInput_TC07;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.logging.Logger;

public class DuplicateInput_Steps {

    private static final Logger log = Logger.getLogger(DuplicateInput_Steps.class.getName());

    DuplicateInput_TC07 duplicateInput = new DuplicateInput_TC07();

    @When("User enters duplicate text in search bar")
    public void user_enters_duplicate_text_in_search_bar() {
            duplicateInput.enterDuplicateInput(Constants.DUPLICATE_INPUT);
            duplicateInput.clickSearchButton();
            log.info("User searched for laptop laptop laptop");
    }
    @Then("System should search for Single Keyword")
    public void system_should_search_for_single_keyword() {

        boolean result = duplicateInput.isProductDisplayed("laptop");

        Assert.assertTrue(result);
    }


}


