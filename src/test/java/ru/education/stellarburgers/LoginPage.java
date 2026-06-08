package ru.education.stellarburgers;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {
    private final SelenideElement buttonEntry = $x("//button[contains(text(),'Войти')]");

    public void checkEntryButton(){
        buttonEntry.shouldBe(visible);
    }

}
