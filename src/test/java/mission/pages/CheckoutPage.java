
package mission.Pages;

import org.openqa.selenium.By;

public class CheckoutPage {



    private final By CheckoutInfoLabel =
            By.xpath("//span[text() = 'Checkout: Your Information']");

    private final By firstName =
            By.id("first-name");

    private final By lastName=
            By.id("last-name");

    private final By zipCode=
            By.id("postal-code");

    private final By continueButton=
            By.id("continue");



    public By getFirstName() {
        return firstName;
    }
    public By getLastName() {
        return lastName;
    }
    public By getZipCode() {
        return zipCode;
    }
    public By getContinueButton() {
        return continueButton;
    }
    public By getCheckoutInfoLabel() {
        return CheckoutInfoLabel;
    }


    public CheckoutPage() {
        super();
    }

}
