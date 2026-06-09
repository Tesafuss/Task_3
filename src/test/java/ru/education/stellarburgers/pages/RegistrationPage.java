package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;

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
    private final SelenideElement linkEntry =$x("//a[contains(text(),'Войти')]");

    public void setName(String name) {
        nameField.setValue(name);
    }

    public void setEmail(String email) {
        emailField.setValue(email);
    }

    public void setPassword(String password) {
        passwordField.setValue(password);
    }

    public void clickRegistration() {
        registrationButton.click();
    }

    public void clickEntryLink(){
        linkEntry.click();
    }

    public void quickRegistration(String name, String email, String password) {
        setName(name);
        setEmail(email);
        setPassword(password);
        clickRegistration();
    }

    public void checkPasswordError() {
        passwordError.shouldHave(text(INCORRECT_PASSWORD_ERROR));
    }
}
