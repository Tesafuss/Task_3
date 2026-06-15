package ru.education.stellarburgers.tests;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.education.stellarburgers.api.models.UserRequest;
import ru.education.stellarburgers.helper.UserFactory;
import ru.education.stellarburgers.pages.LKPage;
import ru.education.stellarburgers.pages.MainPage;

import static com.codeborne.selenide.Selenide.open;
import static ru.education.stellarburgers.api.clients.UserClient.createUser;
import static ru.education.stellarburgers.api.clients.UserClient.deleteUser;

public class RedirectTest extends BaseTest {
    private UserRequest validUser;
    private String accessToken;

    @BeforeEach
    void createTestUser() {
        validUser = new UserFactory().toUserRequest();
        accessToken = createUser(validUser).jsonPath().getString("accessToken");
        open("/");
        Selenide.localStorage().setItem("accessToken", accessToken);
        Selenide.refresh();
    }

    @AfterEach
    void deleteTestUser() {
        if (accessToken != null) {
            deleteUser(accessToken);
        }
    }

    @Test
    void redirectByClickOnLK() {
        open("/");

        MainPage mainPage = new MainPage();
        mainPage.clickButtonLK();

        LKPage lkPage = new LKPage();
        lkPage.checkLKPage(validUser.getName(), validUser.getEmail());
    }

    @Test
    void redirectByClickOnConstructorFromLK() {
        MainPage mainPage = new MainPage();
        mainPage.clickButtonLK();

        LKPage lkPage = new LKPage();
        lkPage.clickOnConstructor();

        mainPage.checkSuccessRedirectToMain();
    }

    @Test
    void redirectByClickOnLogoFromLK() {
        MainPage mainPage = new MainPage();
        mainPage.clickButtonLK();

        LKPage lkPage = new LKPage();
        lkPage.clickOnLogo();

        mainPage.checkSuccessRedirectToMain();
    }

}
