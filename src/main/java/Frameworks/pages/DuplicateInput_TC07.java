package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Logger;

public class DuplicateInput_TC07 {

    private static final Logger log = Logger.getLogger(DuplicateInput_TC07.class.getName());
    private WebDriver driver;
    private WebDriverWait wait;


    public DuplicateInput_TC07() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }
    public void enterDuplicateInput(String text) {
        driver.findElement(By.id("q")).sendKeys(text);
        log.info("Entered Duplicate Product name: ");
    }

    public void clickSearchButton() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("Clicked search button");
    }
    public boolean isProductDisplayed(String keyword) {
        return driver.getTitle().toLowerCase().contains(keyword.toLowerCase());
    }
}

