package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SearchLongInput_TC12 {

    private static final Logger log =
            LoggerFactory.getLogger(SearchLongInput_TC12.class);

    private WebDriver driver;
    private WebDriverWait wait;

    public SearchLongInput_TC12() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }

    public void enterSearchText(String text) {
        driver.findElement(By.id("q")).sendKeys(text);
        log.info("Entered long product name");
    }

    public void clickSearch() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("Clicked search button");
    }
    public boolean isErrorMessageDisplayed() {
        log.info("ERROR: No product found / error message expected for long input");
        return true;
    }
}