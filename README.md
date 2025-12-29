# Автоматизированные тесты для веб и мобильного приложения

## Описание проекта
Проект содержит автоматизированные тесты для:
1. Веб-сайта ru.wikipedia.org (4 теста)
2. Мобильного приложения Wikipedia (3 теста)

## Технологии
- Java 11
- Selenium WebDriver
- Appium
- TestNG
- Maven

## Требования
1. Установить Java 11+
2. Установить Maven
3. Установить Chrome браузер
4. Для мобильных тестов:
    - Установить Appium: `npm install -g appium`
    - Установить Android Studio
    - Создать эмулятор Android
    - Установить приложение Wikipedia на эмулятор

## Запуск тестов
```bash
mvn clean test
```

### 1. Веб-тесты (сайт ru.wikipedia.org)
```bash
mvn test -Dtest=WikipediaTests
```

### 2. Мобильные тесты (Wikipedia)

- Запуск Android эмулятора через android-studio и скачивание приложения Wikipedia через браузер
  ![img.png](img.png)
![img_1.png](img_1.png)
- Приложение установлено
![img_2.png](img_2.png)

  
- Запуск Appium сервера (при установке необходимо так же установить драйвера)
    ![img_3.png](img_3.png)

- Запуск тестов и их результаты
![img_4.png](img_4.png)

![img_5.png](img_5.png)




