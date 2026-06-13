package ru.education.stellarburgers.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.education.stellarburgers.pages.MainPage;

import static com.codeborne.selenide.Selenide.open;

public class TransitionConstructorTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"Булки", "Соусы", "Начинки"})
    void switchToSection(String tabName) {
        open("/");
        MainPage mainPage = new MainPage();
        if ("Булки".equals(tabName)) {          // «Булки» активен при загрузке — сначала уходим с него
            mainPage.clickTab("Начинки");
            mainPage.checkTabIsCurrent("Начинки");
        }
        mainPage.clickTab(tabName);
        mainPage.checkTabIsCurrent(tabName);
    }
}
