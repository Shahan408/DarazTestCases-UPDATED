package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class SearchWithOnlySpaces_TC09 {

    private static final Logger log = LoggerFactory.getLogger(SearchWithOnlySpaces_TC09.class);

    private WebDriver driver;
    private WebDriverWait wait;

    public void openPage(String baseUrl) {
        driver.get(Constants.BASE_URL);
    }
    public SearchWithOnlySpaces_TC09(){
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }
    public void enterSearchText(String text){
        driver.findElement(By.id("q")).sendKeys(text);
    }

    public void clickSearch() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("User clicked on Search button");

    }
}
