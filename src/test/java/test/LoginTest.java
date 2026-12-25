package test;

import data.DataHelper;
import db.DbUtilsHelper;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import page.DashboardPage;
import page.LoginPage;
import page.VerificationPage;

import static com.codeborne.selenide.Selenide.open;

public class LoginTest {
    private static final DbUtilsHelper db = new DbUtilsHelper();

    @AfterAll
    static void cleanUp() {
        db.cleanDatabase();
    }

    @Test
    void shouldLoginWithValidCode() {
        open("http://localhost:9999");
        String login = DataHelper.generateLogin();
        String password = DataHelper.generatePassword();

        db.cleanDatabase();

        new LoginPage().login(login, password);
        new VerificationPage().verify(db.getLatestAuthCode(login));
        new DashboardPage().shouldBeVisible();
    }
}
