
package mission.pages;

import org.openqa.selenium.By;

public class ShoppingCart {

    private final By cartLabel =
            By.xpath("//span[text() = 'Your Cart']");

    private final By allProductsQty=
            By.xpath("//div[@data-test = 'item-quantity']");

    private final By cartProducts=
            By.xpath("//div[@class = 'inventory_item_name']");

    private final By checkout=
            By.xpath("//button[@id= 'checkout']");


    public By getRemoveProduct(String productName) {
        return By.xpath(" //div[text() = '" + productName +"']/parent::a/following-sibling::div//button");
    }

    public By getAllProductsInCart(String productName) {
        return By.xpath("//div[@class = '"+ productName +"']");
    }



    public By getCartLabel() {
        return cartLabel;
    }
    public By getAllProductsQty() {
        return allProductsQty;
    }
    public By getCartProducts() {
        return cartProducts;
    }
    public By getCheckout() {
        return checkout;
    }

    public ShoppingCart() {
        super();
    }

}
