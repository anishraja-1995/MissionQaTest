package mission;

import Utilities.UIUtils;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static Utilities.UIUtils.getPageTitle;


public class HomePage extends BasePage {

    public static void homePage() {

        final Logger logger =
                LogManager.getLogger(Log.class);


        driver.get(LoadProp.getProperty("url"));

        String expectedTitle = LoadProp.getProperty("Home.Page.Title");
        String actualTitle = getPageTitle(driver);

        logger.info("Browser Launched Successfully");

        if(expectedTitle.equals(actualTitle)){
            logger.info("Browser Launched Successfully");
        }

    }
}
