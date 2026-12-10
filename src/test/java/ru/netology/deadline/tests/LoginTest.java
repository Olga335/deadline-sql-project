package ru.netology.deadline.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import ru.netology.deadline.data.DataHelper;
import ru.netology.deadline.db.DbUtilsHelper;
import ru.netology.deadline.pages.LoginPage;
import static com.codeborne.selenide.Selenide.open;

public class LoginTest {

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "http://localhost:8080";
    }

    @Test
    @DisplayName("Успешный вход с использованием кода из БД")
    void shouldLoginWithCodeFromDb() {
        DbUtilsHelper.clearCodes(); // Очищаем старые коды перед тестом

        String login = DataHelper.getValidLogin();
        String password = DataHelper.getValidPassword();

        open("/login");
        LoginPage loginPage = new LoginPage();

        loginPage.enterLogin(login)
                .enterPassword(password)
                .clickSubmit();

        String code = DbUtilsHelper.getLastVerificationCode(login);
        Assertions.assertNotNull(code, "Код подтверждения не был сгенерирован в БД");

        loginPage.enterCode(code)
                .clickSubmit();

    }
}