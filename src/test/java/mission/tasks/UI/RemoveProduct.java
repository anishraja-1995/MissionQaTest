package mission.Tasks.UI;

import Utilities.UIUtils;
import mission.Pages.HomePageObjects;
import mission.Pages.PageObjectManager;
import mission.Pages.ShoppingCart;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class RemoveProduct extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);


    public static void remove(List<String> productNames) {


        ShoppingCart shoppingCartPage = PageObjectManager.getInstance()
                .getShoppingCartPage();

        for(String productName: productNames) {
            UIUtils.staticWaitFor(3);
            UIUtils.waitForElementIsVisible(driver, shoppingCartPage.getRemoveProduct(productName));
            UIUtils.clickTheElement(shoppingCartPage.getRemoveProduct(productName));
            UIUtils.staticWaitFor(1);

            List<WebElement> cartProducts = UIUtils.findMultipleElements(shoppingCartPage.getCartProducts());
            //Verify Product is Removed or not

            for (WebElement product : cartProducts) {
                String actualProduct = product.getText();
                if (actualProduct.equals(productName)) {
                    logger.info(actualProduct + "Product is Not Removed from Cart");
                    Assert.fail();
                } else {
                    logger.info(actualProduct + "Product is Removed Successfuly");
                }
            }
        }

    }
}