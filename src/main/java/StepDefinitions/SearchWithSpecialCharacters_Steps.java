package StepDefinitions;

import Frameworks.pages.SearchWithSpecialCharacters_TC10;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SearchWithSpecialCharacters_Steps {

    private static final Logger log = LoggerFactory.getLogger(SearchWithSpecialCharacters_Steps.class);

    SearchWithSpecialCharacters_TC10 specialCharacters = new SearchWithSpecialCharacters_TC10();

    @When("User enters Special Characters in search bar")
    public void user_enters_special_characters_in_search_bar() {
        specialCharacters.enterSearchText(Constants.SPECIAL_CHARACTERS);
        log.info("User entered"+ Constants.SPECIAL_CHARACTERS);

        specialCharacters.clickSearch();
        log.info("User Clicked on Search Button");
    }

}
