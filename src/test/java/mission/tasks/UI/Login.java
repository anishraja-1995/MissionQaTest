package mission.Tasks.UI;

import Utilities.UIUtils;
import mission.Pages.HomePageObjects;
import mission.Pages.LoginPage;
import mission.Pages.PageObjectManager;
import org.openqa.selenium.WebDriver;

import java.util.Map;

import static mission.BasePage.driver;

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