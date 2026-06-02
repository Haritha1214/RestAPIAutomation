package Automation.Utilities;

import Automation.Payloads.UserPayload;
import com.github.javafaker.Faker;

/**
 * Utility for generating random test data.
 */
public class TestDataGenerator {

    private static final Faker faker = new Faker();

    public static UserPayload createRandomUserPayload() {
        return UserPayload.builder()
                .id(System.currentTimeMillis())
                .username(faker.name().username() + "_" + System.currentTimeMillis())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .password(faker.internet().password(8, 16, true, true, true))
                .phone(faker.phoneNumber().phoneNumber())
                .userStatus(1)
                .build();
    }
}
