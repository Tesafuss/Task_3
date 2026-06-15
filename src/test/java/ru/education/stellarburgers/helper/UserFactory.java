package ru.education.stellarburgers.helper;

import net.datafaker.Faker;
import ru.education.stellarburgers.api.models.UserRequest;

import java.util.Locale;

public class UserFactory {
    private static final Faker FAKER = new Faker(new Locale("en"));

    private final String email = FAKER.internet().emailAddress();
    private final String name = FAKER.name().username();
    private final String correctPassword = FAKER.internet().password(6, 12);
    private static final String wrongPassword = FAKER.internet().password(1, 5);

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getCorrectPassword() {
        return correctPassword;
    }

    public static String getWrongPassword() {
        return wrongPassword;
    }

    public UserRequest toUserRequest() {
        return new UserRequest(email, correctPassword, name);
    }
}
