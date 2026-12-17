package mission.tasks.ui;

import utilities.UIUtils;
import mission.pages.LoginPage;

public class Login extends UIUtils {

    private static LoginPage loginPage;

    public static void loginToApplicationWith(String userName, String password) {

        loginPage  = new LoginPage(driver);


        UIUtils.waitForElementIsVisible( driver, loginPage.getUsername());
        UIUtils.enterText(loginPage.getUsername(), userName);
        UIUtils.enterText(loginPage.getPassword(), password);
        UIUtils.clickTheElement(loginPage.getLoginButton());

    }
}