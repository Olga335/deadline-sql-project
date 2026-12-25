package data;

import java.util.Random;

public class DataHelper {
    private DataHelper() {}

    public static String generateLogin() {
        return "user_" + System.currentTimeMillis() + "_" + new Random().nextInt(1000);
    }

    public static String generatePassword() {
        return "pass_" + new Random().nextInt(100000);
    }

    public static String generateCode() {
        return String.format("%06d", new Random().nextInt(1_000_000));
    }
}
