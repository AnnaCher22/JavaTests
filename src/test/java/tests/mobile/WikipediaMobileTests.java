package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.WikipediaMobileArticlePage;
import pages.mobile.WikipediaMobileHomePage;

public class WikipediaMobileTests extends BaseMobileTest {

    @Test(description = "Главный экран загружается")
    public void homeScreenLoads() {
        WikipediaMobileHomePage home = new WikipediaMobileHomePage(driver);
        Assert.assertTrue(home.isLoaded(), "Home screen should show search");
    }

    @Test(description = "Поиск статьи и проверка заголовка открытой страницы")
    public void searchArticleAndVerifyTitle() {
        WikipediaMobileHomePage home = new WikipediaMobileHomePage(driver);
        home.openSearch();
        home.typeSearch("Selenium (software)");
        home.tapFirstResult();

        WikipediaMobileArticlePage article = new WikipediaMobileArticlePage(driver);
        String title = article.getTitle();
        Assert.assertTrue(title.toLowerCase().contains("selenium"), "Title should contain Selenium");
    }

    @Test(description = "Прокрутка статьи до контента")
    public void scrollArticleContent() {
        WikipediaMobileHomePage home = new WikipediaMobileHomePage(driver);
        home.openSearch();
        home.typeSearch("Software testing");
        home.tapFirstResult();

        WikipediaMobileArticlePage article = new WikipediaMobileArticlePage(driver);
        String before = article.getTitle();
        article.scrollDown();
        // Simple sanity check: title still present
        String after = article.getTitle();
        Assert.assertEquals(after, before, "Title should remain visible after scroll");
    }
}