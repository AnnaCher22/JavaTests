package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WikipediaMobileArticlePage {
    private final AndroidDriver driver;

    private final By articleTitle = By.id("org.wikipedia:id/view_page_title_text");
    private final By contentScroll = By.id("org.wikipedia:id/page_contents_container");

    public WikipediaMobileArticlePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(articleTitle).getText();
    }

    public void scrollDown() {
        WebElement container = driver.findElement(contentScroll);
        // Simple scroll via Android touch actions; Appium W3C actions recommended
        driver.executeScript("mobile: scroll", 
            java.util.Map.of("direction", "down", "elementId", container.getAttribute("resourceId")));
    }
}