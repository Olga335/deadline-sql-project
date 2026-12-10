package ru.netology.deadline.data;

public class DataHelper {
    private static final String VALID_LOGIN = "vasya";
    private static final String VALID_PASSWORD = "qwerty123";

    public static String getValidLogin() {
        return VALID_LOGIN;
    }

    public static String getValidPassword() {
        return VALID_PASSWORD;
    }

    public static String getInvalidPassword() {
        return "wrong_password";
    }
}