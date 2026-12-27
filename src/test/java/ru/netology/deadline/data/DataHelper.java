package ru.netology.deadline.data;

import java.util.Random;

public class DataHelper {
    private DataHelper() {}

    public static String getValidLogin() {
        return "vasya";
    }

    public static String getValidPassword() {
        return "qwerty123";
    }

    public static String getVerificationCode() {
        // если код должен быть случайным/валидным — можно брать из БД через DbUtilsHelper,
        // но по замечанию генерация кода должна быть в DataHelper
        return String.format("%06d", new Random().nextInt(1_000_000));
    }

    public static String getInvalidCode() {
        return "000000";
    }
}
