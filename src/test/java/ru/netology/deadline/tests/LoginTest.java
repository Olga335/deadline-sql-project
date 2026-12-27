package ru.netology.deadline.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import ru.netology.deadline.data.DataHelper;
import ru.netology.deadline.db.DbUtilsHelper;
import ru.netology.deadline.pages.DashboardPage;
import ru.netology.deadline.pages.LoginPage;
import ru.netology.deadline.pages.VerificationPage;

import static com.codeborne.selenide.Selenide.open;

public class LoginTest {
    private static final DbUtilsHelper db = new DbUtilsHelper();

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "http://localhost:9999";
    }

    @AfterAll
    static void cleanUp() {
        db.cleanDatabase();
    }

    @Test
    @DisplayName("Успешный вход с использованием кода из БД")
    void shouldLoginWithCodeFromDb() {
        db.clearCodes();

        String login = DataHelper.getValidLogin();
        String password = DataHelper.getValidPassword();

        open("/");
        new LoginPage().login(login, password);

        VerificationPage verificationPage = new VerificationPage();
        verificationPage.shouldBeVisible();

        String code = DataHelper.getVerificationCode(login);
        Assertions.assertNotNull(code, "Код подтверждения не был сгенерирован в БД");

        verificationPage.verify(code);
        new DashboardPage().shouldBeVisible();
    }

    @Test
    @DisplayName("Блокировка после 3 неверных попыток ввода кода")
    void shouldBlockAfterThreeInvalidAttempts() {
        String login = DataHelper.getValidLogin();
        String password = DataHelper.getValidPassword();

        open("/");
        new LoginPage().login(login, password);

        VerificationPage verificationPage = new VerificationPage();
        for (int i = 0; i < 3; i++) {
            verificationPage.verify(DataHelper.getInvalidCode());
        }

        verificationPage.shouldShowError("заблокирован");
    }
}
