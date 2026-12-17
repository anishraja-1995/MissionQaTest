package mission.Tasks.UI;

import Utilities.UIUtils;
import mission.Pages.CheckoutPage;
import mission.Pages.HomePageObjects;
import mission.Pages.PageObjectManager;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class CheckoutInformation extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);


    public static void as(String firstName, String lastName, String zipCode) {

        CheckoutPage checkoutPage = PageObjectManager.getInstance()
                .getCheckoutPage();


        UIUtils.waitForElementIsVisible(driver, checkoutPage.getCheckoutInfoLabel());
        UIUtils.staticWaitFor(3);

        UIUtils.enterText(checkoutPage.getFirstName(), firstName);
        UIUtils.enterText(checkoutPage.getLastName(), lastName);
        UIUtils.enterText(checkoutPage.getZipCode(), zipCode);

        UIUtils.staticWaitFor(3);

    }
}