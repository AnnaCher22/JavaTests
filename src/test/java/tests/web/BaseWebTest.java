package tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.Config;
import utils.WebDriverFactory;

import java.time.Duration;

public class BaseWebTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createChrome();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        baseUrl = Config.get("web.baseUrl");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}