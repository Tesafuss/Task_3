package ru.education.stellarburgers.tests;

import com.codeborne.selenide.Selenide;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.education.stellarburgers.api.models.UserRequest;
import ru.education.stellarburgers.helper.UserFactory;
import ru.education.stellarburgers.pages.LKPage;
import ru.education.stellarburgers.pages.LoginPage;
import ru.education.stellarburgers.pages.MainPage;

import static com.codeborne.selenide.Selenide.open;
import static ru.education.stellarburgers.api.clients.UserClient.createUser;
import static ru.education.stellarburgers.api.clients.UserClient.deleteUser;

public class ExitTest extends BaseTest {
    private UserRequest validUser;
    private String accessToken;
    private String refreshToken;

    @BeforeEach
    void createTestUser() {
        validUser = new UserFactory().toUserRequest();
        Response response = createUser(validUser);
        accessToken = response.jsonPath().getString("accessToken");
        refreshToken = response.jsonPath().getString("refreshToken");
        open("/");
        Selenide.localStorage().setItem("accessToken", accessToken);
        Selenide.localStorage().setItem("refreshToken", refreshToken);
        Selenide.refresh();
    }

    @AfterEach
    void deleteTestUser() {
        if (accessToken != null) {
            deleteUser(accessToken);
        }
    }

    @Test
    void checkExit() {
        open("/");

        MainPage mainPage = new MainPage();
        mainPage.clickButtonLK();

        LKPage lkPage = new LKPage();
        lkPage.clickOnExit();

        LoginPage loginPage = new LoginPage();
        loginPage.checkSuccessRedirectToLoginPage();
    }
}
