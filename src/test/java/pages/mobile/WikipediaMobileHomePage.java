package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WikipediaMobileHomePage {
    private final AndroidDriver driver;

    // Common selectors (may vary by app version; adjust if needed)
    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");
    private final By resultItemTitle = By.id("org.wikipedia:id/page_list_item_title");

    public WikipediaMobileHomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return !driver.findElements(searchContainer).isEmpty();
    }

    public void openSearch() {
        driver.findElement(searchContainer).click();
    }

    public void typeSearch(String query) {
        driver.findElement(searchInput).sendKeys(query);
    }

    public void tapFirstResult() {
        WebElement first = driver.findElements(resultItemTitle).get(0);
        first.click();
    }
}