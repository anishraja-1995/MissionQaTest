
package mission.Pages;

import org.openqa.selenium.By;

public class HomePageObjects {

    private final By productsLabel =
            By.xpath("//span[text() = 'Products']");

    private final By cartIcon=
            By.xpath("//span[@class = 'shopping_cart_badge']");



    public By getAddToCartUsingProductName(String productName) {
        return By.xpath("//div[text() = '" + productName + "']/ancestor::div[@class='inventory_item_label']/following-sibling::div//button");
    }


    public By getProductsLabel() {
        return productsLabel;
    }
    public By getCartIcon() {
        return cartIcon;
    }
    public HomePageObjects() {
        super();
    }

}
