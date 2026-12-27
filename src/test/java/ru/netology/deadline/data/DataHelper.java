package ru.netology.deadline.data;

import ru.netology.deadline.db.DbUtilsHelper;

public class DataHelper {
    private DataHelper() {}

    public static String getValidLogin() {
        return "vasya";
    }

    public static String getValidPassword() {
        return "qwerty123";
    }

    public static String getVerificationCode(String login) {
        return DbUtilsHelper.getLastVerificationCode(login);
    }

    public static String getInvalidCode() {
        return "000000";
    }
}
