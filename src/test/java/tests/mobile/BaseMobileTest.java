package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.*;
import utils.AppiumDriverFactory;

public class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() {
        driver = AppiumDriverFactory.createAndroidDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}