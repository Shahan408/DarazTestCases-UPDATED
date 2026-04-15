package StepDefinitions;

import Frameworks.pages.MobileRange_TC06;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class MobileRange_Steps {

    private static final Logger log = LoggerFactory.getLogger(MobileRange_Steps.class);

    MobileRange_TC06 priceRange = new MobileRange_TC06();

    @When("User enters {string} in the search bar")
    public void user_enters_in_the_search_bar() {

        priceRange.enterSearchText(Constants.MOBILE_RANGE);
        priceRange.clickSearch();
    }

    @Then("The results should not include mobile phones above {int}")
    public void the_results_should_not_include_mobile_phones_above(Integer price) {

        log.info("Checking prices");

        boolean result = priceRange.checkPrices(price);

        Assert.assertTrue(result);
    }
}