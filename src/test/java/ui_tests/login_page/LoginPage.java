package ui_tests.login_page;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    private static final SelenideElement usernameInput = $("input#username");

    public static final SelenideElement passwordInput = $("input#password");

    public static final SelenideElement loginButton = $("button.radius");

    public static final SelenideElement logoutMessage = $("div#flash");

    public static LoginPage open(String url) {
        Selenide.open(url);
        return new LoginPage();
    }

    public LoginPage() {
    }

    public LoginPage enterUsername(String username) {
        usernameInput.setValue(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    public LogoutPage login() {
        loginButton.click();
        return new LogoutPage();
    }

    public LoginPage checkLogoutMessage(String message) {
        logoutMessage.shouldHave(text(message));
        return this;
    }

    public LoginPage checkUsernameFieldIsVisible() {
        usernameInput.shouldBe(visible);
        return this;
    }

    public LoginPage checkPasswordFieldIsVisible() {
        passwordInput.shouldBe(visible);
        return this;
    }
}
