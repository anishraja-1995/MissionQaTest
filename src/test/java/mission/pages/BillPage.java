
package mission.Pages;

import org.openqa.selenium.By;

public class BillPage {



    private final By CheckoutOverviewLabel =
            By.xpath("//span[text() = 'Checkout: Overview']");

    private final By allProductPrize =
            By.xpath("//div[@data-test = 'inventory-item-price']");

    private final By totalPrizeBeforeTax=
            By.xpath("//div[@data-test = 'subtotal-label']");

    private final By tax=
            By.xpath("//div[@data-test = 'tax-label']");

    private final By totalPrizeAfterTax=
            By.xpath("//div[@data-test = 'total-label']");



    public By getAllProductPrize() {
        return allProductPrize;
    }
    public By getTotalPrizeBeforeTax() {
        return totalPrizeBeforeTax;
    }
    public By getTax() {
        return tax;
    }
    public By getTotalPrizeAfterTax() {
        return totalPrizeAfterTax;
    }
    public By getCheckoutOverviewLabel() {
        return CheckoutOverviewLabel;
    }


    public BillPage() {
        super();
    }

}
