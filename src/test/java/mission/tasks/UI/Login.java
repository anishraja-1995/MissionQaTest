package mission.tasks.UI;

import Utilities.UIUtils;
import mission.pages.LoginPage;
import mission.pages.PageObjectManager;

public class Login extends UIUtils {

    public static void loginToApplicationWith(String userName, String password) {

        LoginPage loginPage = PageObjectManager.getInstance()
                .getLoginPage();

        UIUtils.waitForElementIsVisible( driver, loginPage.getUsername());
        UIUtils.staticWaitFor(2);
        UIUtils.enterText(loginPage.getUsername(), userName);
        UIUtils.enterText(loginPage.getPassword(), password);
        UIUtils.staticWaitFor(2);
        UIUtils.clickTheElement(loginPage.getLoginButton());

    }
}