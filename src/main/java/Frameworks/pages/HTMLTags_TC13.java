package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class HTMLTags_TC13 {

    private static final Logger log =
            LoggerFactory.getLogger(HTMLTags_TC13.class);

    WebDriver driver;
    WebDriverWait wait;

    public HTMLTags_TC13(){
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }
    public void enterSearchText() {
        driver.findElement(By.id("q")).sendKeys(Constants.HTML_TAG);
        log.info("User Entered" + Constants.HTML_TAG);
    }
    public void clickSearch() {

        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("User clicked on Search button");

    }
    public String getPageSource() {
        return driver.getPageSource();
    }

}
