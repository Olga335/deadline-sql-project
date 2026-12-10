package ru.netology.deadline.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import ru.netology.deadline.data.DataHelper;
import ru.netology.deadline.pages.LoginPage;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BlockingTest {

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "http://localhost:8080";
    }

    @Test
    @DisplayName("Блокировка системы после 3 неверных попыток ввода пароля")
    void shouldBlockAfterThreeFailedAttempts() {
        String login = DataHelper.getValidLogin();
        String invalidPassword = DataHelper.getInvalidPassword();

        open("/login");
        LoginPage loginPage = new LoginPage();

        for (int i = 0; i < 3; i++) {
            loginPage.enterLogin(login)
                    .enterPassword(invalidPassword)
                    .clickSubmit();
        }

        String error = loginPage.getErrorMessage();

        assertTrue(error.toLowerCase().contains("блок") || error.toLowerCase().contains("block"),
                "Система должна заблокироваться. Фактический текст: " + error);
    }
}