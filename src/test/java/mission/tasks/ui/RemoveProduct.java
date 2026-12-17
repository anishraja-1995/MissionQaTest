package mission.tasks.ui;

import utilities.UIUtils;
import mission.pages.ShoppingCart;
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
   static ShoppingCart shoppingCartPage;


    public static void remove(List<String> productNames) {

        shoppingCartPage  = new ShoppingCart(driver);


        for(String productName: productNames) {
            shoppingCartPage.removeProduct(driver, productName);

            List<WebElement> cartProducts = UIUtils.findMultipleElements(shoppingCartPage.getCartProducts());
            //Verify Product is Removed or not

            for (WebElement product : cartProducts) {
                String actualProduct = product.getText();
                if (actualProduct.equals(productName)) {
                    logger.info(actualProduct + "Product is Not Removed from Cart");
                    Assert.fail();
                } else {
                    logger.info(actualProduct + "Product is Removed Successfully");
                }
            }
        }

    }
}