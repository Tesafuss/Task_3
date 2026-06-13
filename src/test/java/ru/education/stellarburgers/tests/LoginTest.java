package ru.education.stellarburgers.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.education.stellarburgers.api.models.UserRequest;
import ru.education.stellarburgers.helper.UserFactory;
import ru.education.stellarburgers.pages.ForgotPasswordPage;
import ru.education.stellarburgers.pages.LoginPage;
import ru.education.stellarburgers.pages.MainPage;
import ru.education.stellarburgers.pages.RegistrationPage;

import static com.codeborne.selenide.Selenide.open;
import static ru.education.stellarburgers.api.clients.UserClient.createUser;
import static ru.education.stellarburgers.api.clients.UserClient.deleteUser;

public class LoginTest extends BaseTest {
    private UserRequest validUser;
    private String accessToken;

    @BeforeEach
    void createTestUser() {
        validUser = new UserFactory().toUserRequest();
        accessToken = createUser(validUser).jsonPath().getString("accessToken");
    }

    @AfterEach
    void deleteTestUser() {
        if (accessToken != null) {
            deleteUser(accessToken);
        }
    }

    @Test
    void authFromEntryButtonOnMain() {
        open("/");
        MainPage mainPage = new MainPage();
        mainPage.clickButtonEntry();

        LoginPage loginPage = new LoginPage();
        loginPage.quickEntry(validUser.getEmail(), validUser.getPassword());

        mainPage.checkSuccessRedirectToMain();
    }

    @Test
    void authFromLKButtonOnMain() {
        open("/");
        MainPage mainPage = new MainPage();
        mainPage.clickButtonLK();

        LoginPage loginPage = new LoginPage();
        loginPage.quickEntry(validUser.getEmail(), validUser.getPassword());

        mainPage.checkSuccessRedirectToMain();
    }

    @Test
    void authFromRegistrationForm() {
        open("/register");
        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.clickEntryLink();

        LoginPage loginPage = new LoginPage();
        loginPage.quickEntry(validUser.getEmail(), validUser.getPassword());

        MainPage mainPage = new MainPage();
        mainPage.checkSuccessRedirectToMain();
    }

    @Test
    void authFromForgotPasswordForm() {
        open("/forgot-password");
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
        forgotPasswordPage.clickEntryLink();

        LoginPage loginPage = new LoginPage();
        loginPage.quickEntry(validUser.getEmail(), validUser.getPassword());

        MainPage mainPage = new MainPage();
        mainPage.checkSuccessRedirectToMain();
    }

}
