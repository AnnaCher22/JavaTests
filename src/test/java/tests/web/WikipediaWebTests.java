package tests.web;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaHomePage;

public class WikipediaWebTests extends BaseWebTest {

    @Test(description = "Главная страница загружается; выбор языка EN ведет на en.wikipedia.org")
    public void openHomeAndSelectEnglish() {
        WikipediaHomePage home = new WikipediaHomePage(driver);
        home.open(baseUrl);
        Assert.assertTrue(home.isLoaded(), "Home page should show search input");

        home.selectEnglish();
        Assert.assertTrue(driver.getCurrentUrl().contains("en.wikipedia.org"),
                "Should navigate to English Wikipedia");
    }

    @Test(description = "Поиск статьи и проверка корректного заголовка")
    public void searchArticleAndCheckTitle() {
        WikipediaHomePage home = new WikipediaHomePage(driver);
        home.open(baseUrl);
        home.selectEnglish();

        driver.findElement(By.name("search")).sendKeys("Selenium (software)");
        driver.findElement(By.name("go")).click();

        WikipediaArticlePage article = new WikipediaArticlePage(driver);
        Assert.assertTrue(article.getTitle().contains("Selenium"), "Article title should contain Selenium");
    }

    @Test(description = "Проверка наличия оглавления (Table of Contents) на странице статьи")
    public void checkTableOfContentsPresence() {
        driver.get("https://en.wikipedia.org/wiki/Software_testing");
        WikipediaArticlePage article = new WikipediaArticlePage(driver);
        Assert.assertTrue(article.hasTableOfContents(), "Article should have Table of Contents");
    }

    @Test(description = "Навигация по локали: выбор RU и проверка домена ru.wikipedia.org")
    public void selectRussianLanguage() {
        WikipediaHomePage home = new WikipediaHomePage(driver);
        home.open(baseUrl);
        home.selectRussian();
        Assert.assertTrue(driver.getCurrentUrl().contains("ru.wikipedia.org"),
                "Should navigate to Russian Wikipedia");
    }
}