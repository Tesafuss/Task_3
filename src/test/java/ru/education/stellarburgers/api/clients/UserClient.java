package ru.education.stellarburgers.api.clients;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.education.stellarburgers.api.models.UserRequest;

import static io.restassured.RestAssured.given;
import static ru.education.stellarburgers.api.config.ApiConfig.*;


public class UserClient {
    @Step("Создание пользователя через API")
    public static Response createUser(UserRequest user) {
        Response response = given()
                .body(user)
                .post(REGISTER);
        return response;
    }

    @Step("Удаление пользователя через API")
    public static Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .delete(USER);
    }

    @Step("Логин пользователя через API")
    public static Response loginUser(UserRequest user) {
        Response response = given()
                .body(user)
                .post(LOGIN);
        return response;
    }
}
