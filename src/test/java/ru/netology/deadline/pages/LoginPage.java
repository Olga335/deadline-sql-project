package ru.netology.deadline.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement loginField = $("input[name='login']");
    private final SelenideElement passwordField = $("input[name='password']");
    private final SelenideElement submitButton = $("button[type='submit']");

    public void login(String login, String password) {
        loginField.setValue(login);
        passwordField.setValue(password);
        submitButton.click();
    }
}
