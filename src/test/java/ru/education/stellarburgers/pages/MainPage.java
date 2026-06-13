package ru.education.stellarburgers.pages;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

public class MainPage {
    private final SelenideElement buttonCreateOrder = $x("//button[contains(text(),'Оформить заказ')]");
    private final SelenideElement buttonLK = $x("//a[@href='/account']");
    private final SelenideElement buttonEntry = $x("//button[contains(text(),'Войти в аккаунт')]");

    private SelenideElement tab(String tabName) {
        return $x(String.format("//div[contains(@class,'tab_tab')][.//span[text()='%s']]", tabName));
    }

    @Step("Проверка видимости кнопки 'Оформить заказ' и текущий url страницы = /")
    public void checkSuccessRedirectToMain() {
        buttonCreateOrder.shouldBe(visible);
        webdriver().shouldHave(url(Configuration.baseUrl + "/"));
    }

    @Step("Клик по кнопке 'Войти в аккаунт' на главной")
    public void clickButtonEntry() {
        buttonEntry.click();
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    public void clickButtonLK() {
        buttonLK.click();
    }

    @Step("Клик по разделу '{tabName}'")
    public void clickTab(String tabName) {
        tab(tabName).click();
    }

    @Step("Проверка, что раздел '{tabName}' активен")
    public void checkTabIsCurrent(String tabName) {
        tab(tabName).shouldHave(attributeMatching("class", ".*tab_type_current.*"));
    }
}
