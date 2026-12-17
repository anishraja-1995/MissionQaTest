package mission.tasks.UI;

import Utilities.UIUtils;
import mission.pages.HomePageObjects;
import mission.pages.PageObjectManager;
import mission.pages.ShoppingCart;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class VerifyCartAndQty extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);


    public static void verify(int noOfItems, int expectedQty) {

        HomePageObjects homePage = PageObjectManager.getInstance()
                .getHomePageObjects();

        ShoppingCart shoppingCartPage = PageObjectManager.getInstance()
                .getShoppingCartPage();

        UIUtils.staticWaitFor(3);
        UIUtils.waitForElementIsVisible(driver, homePage.getCartIcon());

        int noOfCartItems = Integer.parseInt(UIUtils.getText(homePage.getCartIcon()));

        assertEquals(noOfCartItems, noOfItems);
        logger.info(noOfCartItems + " Items Added To the Cart");

        UIUtils.clickTheElement(homePage.getCartIcon());

        UIUtils.staticWaitFor(3);

        UIUtils.waitForElementIsVisible(driver, shoppingCartPage.getCartLabel());

        List<WebElement> allProductsQty = UIUtils.findMultipleElements(shoppingCartPage.getAllProductsQty());

        for(WebElement productQty : allProductsQty){
           int actualQty =  Integer.parseInt(productQty.getText());

            assertEquals(actualQty, expectedQty);
            logger.info("All Products Quantity are " +actualQty+ " Nos");

        }

    }
}