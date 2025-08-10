package ui_tests.login_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class LogoutPage {

    public static final SelenideElement loginMessage = $("div#flash");

    public static final SelenideElement logoutButton = $("div#content a");

    public LoginPage clickLogoutButton() {
        logoutButton.click();
        return new LoginPage();
    }

    public LogoutPage checkLoginMessage(String message) {
        loginMessage.shouldHave(text(message));
        return this;
    }

    public LogoutPage checkLogoutButtonIsInvisible() {
        logoutButton.shouldBe(not(visible));
        return this;
    }

    public LogoutPage checkLogoutButtonIsVisible() {
        logoutButton.shouldBe(visible);
        return this;
    }
}
