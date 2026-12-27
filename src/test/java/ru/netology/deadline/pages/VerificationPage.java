package ru.netology.deadline.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("input[name='code']");
    private final SelenideElement verifyButton = $("button[type='submit']");

    public void verify(String code) {
        codeField.setValue(code);
        verifyButton.click();
    }
}
