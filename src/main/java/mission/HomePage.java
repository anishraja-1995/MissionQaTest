package mission;

import Utilities.UIUtils;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.util.Assert;

import static Utilities.UIUtils.getPageTitle;
import static com.thoughtworks.selenium.SeleneseTestBase.assertEquals;


public class HomePage extends BasePage {

    public static void homePage() {

        final Logger logger =
                LogManager.getLogger(Log.class);


        driver.get(LoadProp.getProperty("url"));




    }
}
