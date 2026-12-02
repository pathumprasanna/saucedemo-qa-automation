package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
    protected static final Logger logger =
            LogManager.getLogger(BaseTest.class);
    public WebDriver driver;
    protected WebDriverWait wait;
    @BeforeMethod(alwaysRun = true)
    public void setUp(){
        driver = new ChromeDriver();
        logger.info("Chrome browser launched successfully");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        logger.info("SauceDemo application opened");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        logger.info("Closing browser");
        driver.quit();
        logger.info("Browser closed successfully");

    }

}


