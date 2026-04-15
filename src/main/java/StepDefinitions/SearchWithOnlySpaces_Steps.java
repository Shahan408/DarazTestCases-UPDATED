package StepDefinitions;

import Frameworks.pages.SearchWithOnlySpaces_TC09;
import Frameworks.utils.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SearchWithOnlySpaces_Steps {

    private static final Logger log = LoggerFactory.getLogger(SearchwithNoSpaces_Steps.class);

    SearchWithOnlySpaces_TC09 onlySpaces = new SearchWithOnlySpaces_TC09();


    @Given("User is at Daraz Main Page")
    public void user_is_at_Daraz_Main_Page(){
    onlySpaces.openPage(Constants.BASE_URL);

    }
    @When("User enters only spaces in search bar")
    public void user_enters_only_spaces_in_search_bar() {

        onlySpaces.enterSearchText(Constants.ONLY_SPACES);
        log.info("User entered " + Constants.ONLY_SPACES);

        onlySpaces.clickSearch();
        log.info("User searched for" + Constants.ONLY_SPACES);
    }
}
