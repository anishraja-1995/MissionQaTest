package mission.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class BillPage {

    private WebDriver driver;

    public BillPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Checkout: Overview']")
    private WebElement checkoutOverviewLabel;

    @FindBy(xpath = "//div[@data-test='inventory-item-price']")
    private List<WebElement> allProductPrize;

    @FindBy(xpath = "//div[@data-test='subtotal-label']")
    private WebElement totalPrizeBeforeTax;

    @FindBy(xpath = "//div[@data-test='tax-label']")
    private WebElement tax;

    @FindBy(xpath = "//div[@data-test='total-label']")
    private WebElement totalPrizeAfterTax;


    public WebElement getCheckoutOverviewLabel() {
        return checkoutOverviewLabel;
    }

    public List<WebElement> getAllProductPrize() {
        return allProductPrize;
    }

    public WebElement getTotalPrizeBeforeTax() {
        return totalPrizeBeforeTax;
    }

    public WebElement getTax() {
        return tax;
    }

    public WebElement getTotalPrizeAfterTax() {
        return totalPrizeAfterTax;
    }
}