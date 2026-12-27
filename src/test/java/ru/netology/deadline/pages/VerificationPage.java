package ru.netology.deadline.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("input[name='code']");
    private final SelenideElement verifyButton = $("button[type='submit']");
    private final SelenideElement errorNotification = $(".notification_type_error");

    public void verify(String code) {
        codeField.clear();          // очистка перед вводом нового значения
        codeField.setValue(code);
        verifyButton.click();
    }

    public void shouldShowError(String expectedText) {
        errorNotification.shouldBe(visible).shouldHave(text(expectedText));
    }

    public void shouldBeVisible() {
        codeField.shouldBe(visible);
    }
}
