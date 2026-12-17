
package mission.pages;

import org.openqa.selenium.By;

public class LoginPage {

    private final By username =
            By.id("user-name");

    private final By password =
            By.id("password");

    private final By loginButton =
            By.id("login-button");


    public By getUsername() {
        return username;
    }

    public By getPassword() {
        return password;
    }

    public By getLoginButton() {
        return loginButton;
    }

    public LoginPage() {
        super();
    }

}
