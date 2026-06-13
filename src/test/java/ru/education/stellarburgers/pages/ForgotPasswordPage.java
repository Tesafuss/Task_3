package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class ForgotPasswordPage {
    private final SelenideElement linkEntry = $x("//a[contains(text(),'Войти')]");

    @Step("Клик по ссылке 'Войти' в форме восстановления пароля")
    public void clickEntryLink() {
        linkEntry.click();
    }
}
