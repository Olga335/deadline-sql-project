package ru.netology.deadline.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement loginInput = $("[name='login']");
    private final SelenideElement passwordInput = $("[name='password']");
    private final SelenideElement submitButton = $("button[type='submit']");
    private final SelenideElement codeInput = $("[name='code']");
    private final SelenideElement errorMessage = $(".error-message");

    public LoginPage enterLogin(String login) {
        loginInput.setValue(login);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    public LoginPage enterCode(String code) {
        codeInput.setValue(code);
        return this;
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.shouldBe(Condition.visible).getText();
    }
}