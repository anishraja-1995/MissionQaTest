package mission.pages;

import utilities.UIUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageObjects {

    private WebDriver driver;

    public HomePageObjects(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Products']")
    private WebElement productsLabel;

    @FindBy(xpath = "//span[@class='shopping_cart_badge']")
    private WebElement cartIcon;


    public By getAddToCartUsingProductName(String productName) {
        return By.xpath(
                "//div[text()='" + productName +
                        "']/ancestor::div[@class='inventory_item_label']" +
                        "/following-sibling::div//button"
        );
    }


    public HomePageObjects addToCart(String productName) {

        UIUtils.clickTheElement(
                driver.findElement(getAddToCartUsingProductName(productName))
        );

        return this;
    }


    public WebElement getProductsLabel() {
        return productsLabel;
    }

    public WebElement getCartIcon() {
        return cartIcon;
    }

}