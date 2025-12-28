package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WikipediaArticlePage {
    private final WebDriver driver;
    private final By title = By.id("firstHeading");
    private final By toc = By.id("toc"); // table of contents

    public WikipediaArticlePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public boolean hasTableOfContents() {
        return !driver.findElements(toc).isEmpty() && driver.findElement(toc).isDisplayed();
    }

    public void scrollToElement(By by) {
        WebElement el = driver.findElement(by);
        el.scrollIntoView(true);
    }
}