package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ValidProductSearch_TC01 {

    private WebDriver driver;
    private WebDriverWait wait;


    public ValidProductSearch_TC01() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }

    public void openLandingPage() {
        driver.get(Constants.BASE_URL);
    }

    public void enterSearchText(String text) {
        driver.findElement(By.id("q")).sendKeys(text);
    }


    public void clickSearchButton() {
        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
    }


    public boolean isProductDisplayed(String keyword) {
        return driver.getTitle().toLowerCase().contains(keyword.toLowerCase());
    }
}