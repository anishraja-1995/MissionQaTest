package mission.tasks.UI;

import Utilities.UIUtils;
import mission.pages.HomePageObjects;
import mission.pages.PageObjectManager;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class AddItemsToCart extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);


    public static void addItems(List<String> products) {

        HomePageObjects homePage = PageObjectManager.getInstance()
                .getHomePageObjects();


        UIUtils.waitForElementIsVisible(driver, homePage.getProductsLabel());
        UIUtils.staticWaitFor(3);

        for(String product : products){
            UIUtils.staticWaitFor(3);
            UIUtils.clickTheElement(homePage.getAddToCartUsingProductName(product));
            UIUtils.staticWaitFor(1);
            String productNameAddedToCart = UIUtils.getText(homePage.getAddToCartUsingProductName(product));

            assertEquals(productNameAddedToCart, "Remove");
            logger.info("Items Added To the Cart");

        }

    }
}