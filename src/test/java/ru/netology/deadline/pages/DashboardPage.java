package ru.netology.deadline.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class DashboardPage {
    private final SelenideElement welcomeText = $(".welcome-message");

    public void shouldBeVisible() {
        welcomeText.shouldBe(visible).shouldHave(text("Добро пожаловать"));
    }
}
