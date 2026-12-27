package ru.netology.deadline.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.netology.deadline.data.DataHelper;
import ru.netology.deadline.db.DbUtilsHelper;
import ru.netology.deadline.pages.DashboardPage;
import ru.netology.deadline.pages.LoginPage;
import ru.netology.deadline.pages.VerificationPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTest {
    private static final DbUtilsHelper db = new DbUtilsHelper();

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "http://localhost:9999";
        Configuration.headless = true;
        Configuration.browser = "chrome";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--headless=new");
        options.addArguments("--remote-allow-origins=*");
        Configuration.browserCapabilities = options;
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

        String code = db.getLastVerificationCode(login);
        Assertions.assertNotNull(code, "Код подтверждения не был сгенерирован в БД");

        new VerificationPage().verify(code);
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
            verificationPage.verify("000000");
        }

        $(".notification_type_error").shouldBe(visible).shouldHave(text("заблокирован"));
    }
}
