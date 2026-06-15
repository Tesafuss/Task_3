package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class LKPage {
    private final SelenideElement nameField = $x("//label[contains(text(),'Имя')]/following-sibling::input");
    private final SelenideElement emailField = $x("//label[contains(text(),'Логин')]/following-sibling::input");
    private final SelenideElement linkProfile = $x("//a[contains(text(),'Профиль')]");
    private final SelenideElement exitButton = $x("//button[contains(text(),'Выход')]");
    private final SelenideElement constructorButton = $x("//p[text()='Конструктор']/parent::a");
    private final SelenideElement logo = $x("//div[starts-with(@class,'AppHeader_header__logo')]/a");

    @Step("Проверка, что текущий url страницы = /account/profile, видны 'Профиль' и 'Выход', Имя и email соответсвуют использованными при авторизации")
    public void checkLKPage(String name, String email) {
        nameField.shouldHave(value(name));
        emailField.shouldHave(value(email));
        linkProfile.shouldBe(visible);
        exitButton.shouldBe(visible);
        webdriver().shouldHave(urlContaining("/account/profile"));
    }

    @Step("Клик по кнопке 'Конструктор'")
    public void clickOnConstructor() {
        constructorButton.click();
    }

    @Step("Клик по кнопке лого")
    public void clickOnLogo() {
        logo.click();
    }

    @Step("Клик по кнопке Выход")
    public void clickOnExit() {
        exitButton.click();
    }
}
