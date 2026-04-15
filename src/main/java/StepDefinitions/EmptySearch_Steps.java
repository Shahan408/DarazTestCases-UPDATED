package StepDefinitions;

import Frameworks.pages.EmptySearch_TC08;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmptySearch_Steps {

    private static final Logger log = LoggerFactory.getLogger(EmptySearch_Steps.class);

    EmptySearch_TC08 emptySearch = new EmptySearch_TC08();


    @Then("System should not search Anything")
    public void system_should_show_message() {

        emptySearch.enterSearchText(Constants.EMPTY_INPUT);
        log.info("User searched for" + Constants.EMPTY_INPUT);
        emptySearch.clickSearch();
        log.info("User Searched for" + Constants.EMPTY_INPUT);
    }
}
