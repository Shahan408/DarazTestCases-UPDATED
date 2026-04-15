package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SearchwithExtraSpaces_TC04 {

    private static final Logger log = LoggerFactory.getLogger(SearchwithExtraSpaces_TC04.class);
    private WebDriver driver;
    private WebDriverWait wait;

    public SearchwithExtraSpaces_TC04(){
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }

            public void searchProduct(String text){
                driver.findElement(By.id("q")).sendKeys(text);
            }

    public void clickSearchButton() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("Clicked search button");
    }

    public boolean areSearchResultsDisplayed(String keyword) {
        return driver.getTitle().toLowerCase().contains(keyword.toLowerCase());
    }

}
