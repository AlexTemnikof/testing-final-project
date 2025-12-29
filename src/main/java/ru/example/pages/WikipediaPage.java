package ru.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaPage {

    private final WebDriver webDriver;
    private final WebDriverWait waitDriver;
    private static final String BASE_URL = "https://ru.wikipedia.org/wiki/Заглавная_страница";

    private final By WIKI_LOGO = By.id("p-logo");
    private final By SEARCH_INPUT = By.id("searchInput");
    private final By ARTICLE_HEADING = By.id("firstHeading");
    private final By RANDOM_PAGE_LINK = By.id("n-randompage");
    private final By BODY_CONTENT = By.id("bodyContent");

    public WikipediaPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.waitDriver = new WebDriverWait(webDriver, Duration.ofSeconds(15));
    }

    /**
     * Проверяет доступность основного контента на главной странице.
     * Выполняет переход на базовый URL и проверяет отображение ключевых элементов:
     * логотипа Wikipedia и основного контентного блока.
     *
     * @return {@code true} если логотип и контентный блок успешно отображаются,
     *         {@code false} в случае возникновения исключения или недоступности элементов
     */
    public boolean isMainPageContentAvailable() {
        webDriver.get(BASE_URL);
        try {
            waitDriver.until(ExpectedConditions.visibilityOfElementLocated(WIKI_LOGO));
            return waitDriver.until(ExpectedConditions.visibilityOfElementLocated(BODY_CONTENT)).isDisplayed();
        } catch (RuntimeException e) {
            return false;
        }
    }

    /**
     * Выполняет поиск по указанному запросу на сайте.
     * Ожидает появление поля ввода, очищает его, вводит текст запроса
     * и отправляет форму поиска.
     *
     * @param query текст для поиска, не должен быть {@code null} или пустым
     * @throws RuntimeException если поле поиска не становится видимым
     *                          в течение времени ожидания
     */
    public void searchFor(final String query) {
        final WebElement searchInput = waitDriver.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        searchInput.clear();
        searchInput.sendKeys(query);
        searchInput.submit();
    }

    /**
     * Извлекает и возвращает текст заголовка текущей статьи.
     * Ожидает появление элемента заголовка статьи и возвращает его текст,
     * обрезая лишние пробельные символы по краям.
     *
     * @return текст заголовка статьи без начальных и конечных пробелов
     * @throws RuntimeException если элемент заголовка не становится видимым
     *                          в течение времени ожидания
     */
    public String getArticleHeadingText() {
        return waitDriver.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING)).getText().trim();
    }

    /**
     * Переходит на случайную страницу Wikipedia.
     * Находит и кликает по ссылке "Случайная статья", затем ожидает
     * загрузки основного контента новой страницы.
     *
     * @throws RuntimeException если ссылка на случайную страницу не становится кликабельной
     *                          или основной контент не загружается в течение времени ожидания
     */
    public void goToRandomPage() {
        final WebElement randomLink = waitDriver.until(ExpectedConditions.elementToBeClickable(RANDOM_PAGE_LINK));
        randomLink.click();
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(BODY_CONTENT));
    }

    /**
     * Проверяет состояние поля поиска на доступность для взаимодействия.
     * Ожидает появление поля ввода и проверяет, что оно одновременно:
     * - отображается на странице (видимо для пользователя)
     * - активно для взаимодействия (не заблокировано)
     *
     * @return {@code true} если поле поиска видимо и доступно для редактирования,
     *         {@code false} в противном случае
     * @throws RuntimeException если поле поиска не становится видимым
     *                          в течение времени ожидания
     */
    public boolean isSearchInputDisplayedAndEnabled() {
        final WebElement searchInput = waitDriver.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return searchInput.isDisplayed() && searchInput.isEnabled();
    }
}