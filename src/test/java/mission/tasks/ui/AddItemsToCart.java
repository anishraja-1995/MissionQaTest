package mission.tasks.ui;

import org.testng.Assert;
import utilities.UIUtils;
import mission.pages.HomePageObjects;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class AddItemsToCart extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);

    static HomePageObjects homePage;

    public static void addItems(List<String> products) {

       homePage = new HomePageObjects(driver);

       UIUtils.staticWaitFor(2);
        UIUtils.waitForElementIsVisible(driver, homePage.getProductsLabel());

        for(String product : products){
            homePage.addToCart(product);
            String productNameAddedToCart = driver.findElement(homePage.getAddToCartUsingProductName(product)).getText();

            Assert.assertEquals(productNameAddedToCart,"Remove" , "Product not Removed");
            logger.info("Items Added To the Cart");

        }

    }
}