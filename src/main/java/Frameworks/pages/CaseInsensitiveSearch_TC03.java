package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Logger;

public class CaseInsensitiveSearch_TC03 {

    private static final Logger log = Logger.getLogger(CaseInsensitiveSearch_TC03.class.getName());
    private WebDriver driver;
    private WebDriverWait wait;

    public CaseInsensitiveSearch_TC03(){
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }


    public void enterSearchText(String text){
        driver.findElement(By.id("q")).clear();
        driver.findElement(By.id("q")).sendKeys(text);
        log.info("Searching for: " + text);
    }

    public void clickSearchButton() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("Clicked search button");
    }

    public void goBackToHomePage() {
        driver.navigate().back();
        log.info("Navigated back to homepage");
    }
}