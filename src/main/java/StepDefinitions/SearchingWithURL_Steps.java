package StepDefinitions;

import Frameworks.pages.SearchingwithURL_TC11;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SearchingWithURL_Steps {
    private static final Logger log = LoggerFactory.getLogger(SearchingWithURL_Steps.class);

    SearchingwithURL_TC11 searchURL = new SearchingwithURL_TC11();

    @When("User enters URL in search bar")
    public void user_enters_url_in_search_bar() {

        searchURL.enterSearchText(Constants.URL_SEARCH);
        log.info("User entered"+ Constants.URL_SEARCH);

        searchURL.clickSearch();

    }
}
