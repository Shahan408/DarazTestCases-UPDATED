package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Logger;

public class BrandNameSearch_TC02 {

    private static final Logger log = Logger.getLogger(BrandNameSearch_TC02.class.getName());
    private WebDriver driver;
    private WebDriverWait wait;

    public BrandNameSearch_TC02() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }

    public void enterBrandName(String text) {
        driver.findElement(By.id("q")).sendKeys(text);
        log.info("Entered brand name: ");
    }

    public void clickSearchButton() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("Clicked search button");
    }

    public boolean isProductDisplayed(String keyword) {
        boolean result = driver.getTitle().toLowerCase().contains(keyword.toLowerCase());
        log.info("Product displayed for '" + keyword + "': " + result);
        return result;
    }
}