package Frameworks.driver;


import Frameworks.utils.ConfigReader;
import Frameworks.utils.Constants;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.logging.Logger;

public class DriverManager {

    private static final Logger log = Logger.getLogger(DriverManager.class.getName());
    private static WebDriver driver;

    public static void openBrowser() {

        String browser = Constants.BROWSER.toLowerCase();

        log.info("Opening browser: " + browser);

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();


        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

        if (Constants.HEADLESS) {
            options.addArguments("--headless=new");
            log.info("Browser running in HEADLESS mode");
        } else {
            log.info("Browser running in NORMAL mode");
        }


        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        log.info("Browser opened successfully");
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void closeBrowser() {
        if (driver != null) {
            log.info("Closing browser");
            driver.quit();
            driver = null;
        }
    }
}