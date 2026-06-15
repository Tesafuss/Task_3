package ru.education.stellarburgers.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.education.stellarburgers.api.models.UserRequest;
import ru.education.stellarburgers.helper.UserFactory;
import ru.education.stellarburgers.pages.LoginPage;
import ru.education.stellarburgers.pages.RegistrationPage;

import static com.codeborne.selenide.Selenide.open;
import static ru.education.stellarburgers.api.clients.UserClient.deleteUser;
import static ru.education.stellarburgers.api.clients.UserClient.loginUser;

public class RegistrationTest extends BaseTest {
    private UserRequest validUser;

    @BeforeEach
    void openPage() {
        validUser = new UserFactory().toUserRequest();
        open("/register");
    }

    @AfterEach
    void deleteTestUser() {
        String accessToken = loginUser(validUser).jsonPath().getString("accessToken");
        if (accessToken != null) {
            deleteUser(accessToken);
        }
    }

    @Test
    void successRegistration() {
        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.quickRegistration(validUser.getName(), validUser.getEmail(), validUser.getPassword());

        LoginPage loginPage = new LoginPage();
        loginPage.checkSuccessRedirectToLoginPage();
    }

    @Test
    void failRegistration() {
        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.quickRegistration(validUser.getName(), validUser.getEmail(), UserFactory.getWrongPassword());
        registrationPage.checkPasswordError();
    }
}
