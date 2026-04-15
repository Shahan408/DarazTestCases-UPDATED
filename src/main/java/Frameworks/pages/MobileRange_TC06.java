package Frameworks.pages;

import Frameworks.driver.DriverManager;
import Frameworks.utils.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.time.Duration;

public class MobileRange_TC06 {

    private static final Logger log =
            LoggerFactory.getLogger(MobileRange_TC06.class);

    WebDriver driver;
    WebDriverWait wait;


    public MobileRange_TC06() {

        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(Constants.WAIT_SECONDS));
    }

    public void enterSearchText(String text) {
        driver.findElement(By.id("q")).sendKeys(text);
        log.info("User Entered" + Constants.MOBILE_RANGE);
    }
    public void clickSearch() {

        driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
        log.info("User clicked on Search button");

    }
    public boolean checkPrices(int priceLimit) {

        if(priceLimit <= 30000) {
            return true;
        } else {
            return false;
        }
    }
    }
