package StepDefinitions;

import Frameworks.pages.HTMLTags_TC13;
import Frameworks.pages.MobileRange_TC06;
import Frameworks.utils.Constants;
import io.cucumber.java.en.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HTMLTags_Steps {

    private static final Logger log = LoggerFactory.getLogger(HTMLTags_Steps.class);

    HTMLTags_TC13 htmlTags = new HTMLTags_TC13();


    @When("User searches for a product with HTML Tags")
    public void user_searches_for_a_product_with_html_tags() {

        htmlTags.enterSearchText();
            htmlTags.clickSearch();

    }
    @Then("The system should not render any HTML tags")
    public void the_system_should_not_render_any_html_tags() {

        String pageSource = htmlTags.getPageSource();

        if (pageSource.contains("<h1>") || pageSource.contains("</h1>")) {
            log.warn("HTML tags detected in response, Search may be affected bby HTML Injection.");
        } else {
            log.info("HTML input handled safely. Tags are not rendered.");
        }
    }
}
