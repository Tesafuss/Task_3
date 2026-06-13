package ru.education.stellarburgers.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class BaseTest {

    @BeforeAll
    static void setUp() {

        // Настройка для api базовый url и header
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .addHeader("Content-type", "application/json")
                .build();
        //Базовый url и размер окна для selenide
        Configuration.baseUrl = "https://qa-stellarburgers.education-services.ru";
        Configuration.browserSize = "1920x1080";

        //Устанавливаем браузер по умолчанию хром, или выбираем запуск с яндекс
        String browser = System.getProperty("browser", "chrome").trim().toLowerCase();

        if ("yandex".equals(browser)) {
            Configuration.browser = "chrome"; // тот же драйвер
            Configuration.browserBinary = findYandexBinary();
        } else {
            Configuration.browser = "chrome";
        }
        // Подключаем allure, чтобы записывать все действия Selenide
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    //ищем яндекс браузер в стандартных местах установки, если нет просим указать путь при запуске и подхватываем его
    private static String findYandexBinary() {

        String pathToYandex = System.getProperty("yandex.binary");
        if (pathToYandex != null && Files.exists(Path.of(pathToYandex))) {
            return pathToYandex;
        }

        List<String> paths = List.of(
                System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
                System.getenv("ProgramFiles") + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
                System.getenv("ProgramFiles(x86)") + "\\Yandex\\YandexBrowser\\Application\\browser.exe"
        );
        return paths.stream()
                .filter(p -> p != null && Files.exists(Path.of(p)))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Яндекс браузер не найден. Установите его или укажите путь через -Dyandex.binary=path"));
    }

    @AfterEach
    void tearDown() {
        // После каждого теста закрываем браузер
        Selenide.closeWebDriver();
    }
}