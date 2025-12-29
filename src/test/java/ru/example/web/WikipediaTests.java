package ru.example.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.example.pages.WikipediaPage;
import ru.example.utils.WebDriverFactory;

public class WikipediaTests {

    private WebDriver driver;
    private WikipediaPage wikipediaPage;
    private static final String BASE_URL = "https://ru.wikipedia.org/";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = WebDriverFactory.createWebDriver();
        driver.manage().window().maximize();
        driver.get(BASE_URL);
        wikipediaPage = new WikipediaPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testMainPageLoaded() {
        Assert.assertTrue(wikipediaPage.isMainPageContentAvailable());
    }

    @Test
    public void testSearch() {
        final String searchQuery = "Java";
        final String expectedArticleTitle = "Java";

        wikipediaPage.searchFor(searchQuery);

        final String heading = wikipediaPage.getArticleHeadingText();

        Assert.assertEquals(heading, expectedArticleTitle, "Expected heading: " + expectedArticleTitle + ", but got: " + heading);
    }

    @Test
    public void testRandomPageNavigation() {
        wikipediaPage.isMainPageContentAvailable();
        final String originalUrl = driver.getCurrentUrl();

        wikipediaPage.goToRandomPage();

        Assert.assertNotEquals(driver.getCurrentUrl(), originalUrl);
    }

    @Test
    public void testSearchAvailable() {
        wikipediaPage.isMainPageContentAvailable();

        Assert.assertTrue(wikipediaPage.isSearchInputDisplayedAndEnabled());
    }
}