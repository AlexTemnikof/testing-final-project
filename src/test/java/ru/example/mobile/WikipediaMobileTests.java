package ru.example.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.example.pages.WikipediaAppPage;
import ru.example.utils.WaitUtil;
import ru.example.utils.WebDriverFactory;

public class WikipediaMobileTests {

    private AndroidDriver driver;
    private WikipediaAppPage appPage;

    @BeforeMethod
    public void setup() throws Exception {
        driver = WebDriverFactory.createAndroidDriver();
        appPage = new WikipediaAppPage(driver);
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testSearchIsAvailable() {
        final boolean isDisplayed = appPage.isSearchContainerDisplayed();
        Assert.assertTrue(isDisplayed);
    }

    @Test
    public void testOpenArticleThroughSearch() {
        WaitUtil.executeWithPostWait(() -> {
            appPage.searchForArticle("Java");
        }, 3000);

        final String title = appPage.getArticleTitle();
        System.out.println("The header of the article is: " + title);

        Assert.assertTrue(title != null && !title.isEmpty());
        Assert.assertTrue(title.toLowerCase().contains("java"),
                "Header must contain Java. The header is " + title);
    }

    @Test
    public void testGoBackAfterSearch() {
            appPage.searchForArticle("java");
            WaitUtil.executeWithPostWait(() -> {
                appPage.searchForArticle("java");
            }, 3000);

            final String title = appPage.getArticleTitle();
            System.out.println("Article opened: " + title);

            WaitUtil.executeWithPostWait(() -> {
                appPage.goBack();
            }, 3000);

            final boolean isDisplayed = appPage.isSearchContainerDisplayed();
            Assert.assertTrue(isDisplayed);
    }
}