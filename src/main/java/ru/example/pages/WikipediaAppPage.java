package ru.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.example.utils.WaitUtil;

import java.time.Duration;

public class WikipediaAppPage {

    private final AndroidDriver androidDriver;
    private final WebDriverWait waitDriver;

    private final long SLEEP_TIME = 2000L;

    private final By SEARCH_CONTAINER = By.id("org.wikipedia.alpha:id/search_container");
    private final By SEARCH_INPUT_FIELD = By.id("org.wikipedia.alpha:id/search_src_text");
    private final By FIRST_RESULT_TITLE = By.id("org.wikipedia.alpha:id/page_list_item_title");
    private final By NAVIGATE_UP_BUTTON = AppiumBy.accessibilityId("Navigate up");
    private final By SKIP_BUTTON = By.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");
    private final By CLOSE_POPUP_BUTTON = By.id("org.wikipedia.alpha:id/closeButton");

    public WikipediaAppPage(final AndroidDriver androidDriver) {
        this.androidDriver = androidDriver;
        this.waitDriver = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
    }
    /**
     * Метод для обработки начального экрана приветствия
     * Выполняет клик по кнопке пропуска, если она присутствует на экране
     * Обрамляет действие ожиданием с обеих сторон для стабилизации отображения
     */
    public void passThroughHelloPage() {
        WaitUtil.executeWithSurroundWait(() -> {
            if (isElementPresent(SKIP_BUTTON)) {
                androidDriver.findElement(SKIP_BUTTON).click();
            }
        }, SLEEP_TIME);
    }

    /**
     * Метод для закрытия всплывающего окна, если оно отображается
     * Проверяет наличие кнопки закрытия и кликает по ней при обнаружении
     * Использует стратегию ожидания с обеих сторон действия
     */
    public void skipPopupWindowIfNeeded() {
        WaitUtil.executeWithSurroundWait(() -> {
            if (isElementPresent(CLOSE_POPUP_BUTTON)) {
                androidDriver.findElement(CLOSE_POPUP_BUTTON).click();
            }
        }, SLEEP_TIME);
    }

    /**
     * Проверяет наличие элемента на странице без выброса исключения
     *
     * @param locator локатор для поиска элемента
     * @return true если элемент присутствует в DOM, false в противном случае
     */
    private boolean isElementPresent(final By locator) {
        try {
            androidDriver.findElement(locator);
            return true;
        } catch (RuntimeException e) {
            return false;
        }
    }

    /**
     * Проверяет отображение контейнера поиска на экране
     * Предварительно обрабатывает экран приветствия для устранения помех
     *
     * @return true если контейнер поиска отображается, false в противном случае
     */
    public boolean isSearchContainerDisplayed() {
        passThroughHelloPage();
        return androidDriver.findElement(SEARCH_CONTAINER).isDisplayed();
    }

    /**
     * Выполняет поиск статьи по заданному запросу
     * Последовательность действий:
     * 1. Обработка начального экрана
     * 2. Клик по контейнеру поиска
     * 3. Ввод поискового запроса
     * 4. Выбор первого результата
     * 5. Закрытие всплывающих окон
     *
     * @param query текст поискового запроса
     */
    public void searchForArticle(final String query) {
        passThroughHelloPage();

        WaitUtil.executeWithPostWait(() -> {
            androidDriver.findElement(SEARCH_CONTAINER).click();
        }, SLEEP_TIME);

        final WebElement searchInput = waitDriver.until(
                ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT_FIELD)
        );
        searchInput.sendKeys(query);

        WaitUtil.executeWithSurroundWait(() -> {
            androidDriver.findElement(FIRST_RESULT_TITLE).click();
        }, SLEEP_TIME);

        skipPopupWindowIfNeeded();
    }

    /**
     * Извлекает заголовок текущей статьи
     * Использует несколько стратегий поиска:
     * 1. Основной локатор по XPath
     * 2. Резервный локатор через UiAutomator
     *
     * @return текст заголовка статьи или пустую строку при неудаче
     */
    public String getArticleTitle() {
        try {
            skipPopupWindowIfNeeded();

            WebElement titleElement = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[1]")
            );
            return titleElement.getText();

        } catch (RuntimeException e) {
            System.out.println("Нет заголовка по текущему пути, ищем дальше");

            try {
                WebElement titleElement = androidDriver.findElement(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.TextView\").instance(0)"
                        )
                );
                return titleElement.getText();
            } catch (RuntimeException ex) {
                return "";
            }
        }
    }

    /**
     * Выполняет переход назад в навигации
     * Использует основной элемент навигации с резервным вариантом через API драйвера
     * Дополнительно закрывает всплывающие окна после навигации
     */
    public void goBack() {
        try {
            WaitUtil.executeWithSurroundWait(() -> {
                androidDriver.findElement(NAVIGATE_UP_BUTTON).click();
            }, SLEEP_TIME);

            skipPopupWindowIfNeeded();
        } catch (RuntimeException e) {
            androidDriver.navigate().back();
        }
    }
}