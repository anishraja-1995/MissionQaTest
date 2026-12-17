package mission.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ShoppingCart {

    private WebDriver driver;

    public ShoppingCart(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Your Cart']")
    private WebElement cartLabel;

    @FindBy(xpath = "//div[@data-test='item-quantity']")
    private List<WebElement> allProductsQty;

    @FindBy(xpath = "//div[@class='inventory_item_name']")
    private List<WebElement> cartProducts;

    @FindBy(id = "checkout")
    private WebElement checkout;


    private By getRemoveProduct(String productName) {
        return By.xpath(
                "//div[text()='" + productName +
                        "']/parent::a/following-sibling::div//button"
        );
    }


    private By getAllProductsInCart(String productName) {
        return By.xpath(
                "//div[@class='inventory_item_name' and text()='" +
                        productName + "']"
        );
    }


    public WebElement getCartLabel() {
        return cartLabel;
    }

    public List<WebElement> getAllProductsQty() {
        return allProductsQty;
    }

    public List<WebElement> getCartProducts() {
        return cartProducts;
    }

    public WebElement getCheckout() {
        return checkout;
    }

    public void removeProduct(WebDriver driver, String productName) {
        driver.findElement(getRemoveProduct(productName)).click();
    }



}