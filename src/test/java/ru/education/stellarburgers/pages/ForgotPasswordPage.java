package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class ForgotPasswordPage {
    private final SelenideElement linkEntry = $x("//a[contains(text(),'Войти')]");

    public void clickEntryLink(){
        linkEntry.click();
    }
}
