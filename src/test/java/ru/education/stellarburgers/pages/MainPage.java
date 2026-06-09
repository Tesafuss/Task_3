package ru.education.stellarburgers.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private final SelenideElement buttonCreateOrder = $x("//button[contains(text(),'Оформить заказ')]");
    private final SelenideElement buttonLK = $x("//a[@href='/account']");
    private final SelenideElement buttonEntry = $x("//button[contains(text(),'Войти в аккаунт')]");

    public void checkOrderButtonVisible(){
        buttonCreateOrder.shouldBe(visible);
    }

    public void clickButtonEntry(){
        buttonEntry.click();
    }

    public void clickButtonLK(){
        buttonLK.click();
    }


}
