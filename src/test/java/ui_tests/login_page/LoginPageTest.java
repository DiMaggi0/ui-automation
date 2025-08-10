package ui_tests.login_page;

import org.junit.jupiter.api.Test;

public class LoginPageTest {
    public static final String BASE_URI = "https://the-internet.herokuapp.com/login";

    public static final String CORRECT_USERNAME = "tomsmith";

    public static final String CORRECT_PASSWORD = "SuperSecretPassword!";

    public static final String INCORRECT_USERNAME = "tomsmith1";

    public static final String INCORRECT_PASSWORD = "SuperSecretPassword1";

    @Test
    void checkSuccessfulLogin() {
         LoginPage.open(BASE_URI)
                .enterUsername(CORRECT_USERNAME)
                .enterPassword(CORRECT_PASSWORD)
                .login()
                .checkLoginMessage("You logged into a secure area!")
                .checkLogoutButtonIsVisible();
    }

    @Test
    void checkIncorrectUsernameLogin() {
        LoginPage.open(BASE_URI)
                .enterUsername(INCORRECT_USERNAME)
                .enterPassword(CORRECT_PASSWORD)
                .login()
                .checkLoginMessage("Your username is invalid!")
                .checkLogoutButtonIsInvisible();
    }

    @Test
    void checkIncorrectPasswordLogin() {
        LoginPage.open(BASE_URI)
                .enterUsername(CORRECT_USERNAME)
                .enterPassword(INCORRECT_PASSWORD)
                .login()
                .checkLoginMessage("Your password is invalid!")
                .checkLogoutButtonIsInvisible();
    }

    @Test
    void checkLogout() {
        LoginPage.open(BASE_URI)
                .enterUsername(CORRECT_USERNAME)
                .enterPassword(CORRECT_PASSWORD)
                .login()
                .clickLogoutButton()
                .checkLogoutMessage("You logged out of the secure area!")
                .checkUsernameFieldIsVisible()
                .checkPasswordFieldIsVisible();
    }
}
