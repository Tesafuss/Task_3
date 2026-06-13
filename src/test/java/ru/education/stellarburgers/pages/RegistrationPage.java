package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class RegistrationPage {

    private final SelenideElement nameField = $x("//label[contains(text(),'Имя')]/following-sibling::input");
    private final SelenideElement emailField = $x("//label[contains(text(),'Email')]/following-sibling::input");
    private final SelenideElement passwordField = $x("//label[contains(text(),'Пароль')]/following-sibling::input");
    private final SelenideElement registrationButton = $x("//button[contains(text(),'Зарегистрироваться')]");
    private final SelenideElement passwordError = $(".input__error");
    private static final String INCORRECT_PASSWORD_ERROR = "Некорректный пароль";
    private final SelenideElement linkEntry = $x("//a[contains(text(),'Войти')]");

    @Step("Ввод имени: {name}")
    public void setName(String name) {
        nameField.setValue(name);
    }

    @Step("Ввод email: {email}")
    public void setEmail(String email) {
        emailField.setValue(email);
    }

    @Step("Ввод пароля {password}")
    public void setPassword(String password) {
        passwordField.setValue(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void clickRegistration() {
        registrationButton.click();
    }

    @Step("Клик по ссылке 'Войти' в форме регистрации")
    public void clickEntryLink() {
        linkEntry.click();
    }

    @Step("Регистрация пользователя с именем {name}, email {email} и {password}")
    public void quickRegistration(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegistration();
    }

    @Step("Проверка ошибки 'Некорректный пароль' под полем пароля")
    public void checkPasswordError() {
        passwordError.shouldHave(text(INCORRECT_PASSWORD_ERROR));
    }
}
