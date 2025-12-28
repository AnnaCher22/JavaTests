package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WikipediaHomePage {
    private final WebDriver driver;
    private final By searchInput = By.cssSelector("input#searchInput");
    private final By languageLinkEn = By.cssSelector("a#js-link-box-en");
    private final By languageLinkRu = By.cssSelector("a#js-link-box-ru");

    public WikipediaHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void selectEnglish() {
        driver.findElement(languageLinkEn).click();
    }

    public void selectRussian() {
        driver.findElement(languageLinkRu).click();
    }

    public void typeSearch(String query) {
        driver.findElement(searchInput).sendKeys(query);
    }

    public void submitSearch() {
        driver.findElement(searchInput).submit();
    }

    public boolean isLoaded() {
        WebElement input = driver.findElement(searchInput);
        return input.isDisplayed();
    }
}