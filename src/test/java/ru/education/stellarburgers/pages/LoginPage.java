package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class LoginPage {
    private final SelenideElement buttonEntry = $x("//button[contains(text(),'Войти')]");
    private final SelenideElement emailField = $x("//label[contains(text(),'Email')]/following-sibling::input");
    private final SelenideElement passwordField = $x("//label[contains(text(),'Пароль')]/following-sibling::input");

    @Step("Проверка, что текущий url страницы = /login и видна кнопка 'Войти'")
    public void checkSuccessRedirectToLoginPage() {
        buttonEntry.shouldBe(visible);
        webdriver().shouldHave(urlContaining("/login"));
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        emailField.setValue(email);
    }

    @Step("Ввод пароля {password}")
    public void setPassword(String password) {
        passwordField.setValue(password);
    }

    @Step("Клик по кнопке 'Войти'")
    public void clickEntry() {
        buttonEntry.click();
    }

    @Step("Вход в аккаунт с email {email}")
    public void quickEntry(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickEntry();
    }


}
