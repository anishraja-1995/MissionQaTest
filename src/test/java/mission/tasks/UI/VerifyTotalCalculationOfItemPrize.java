package mission.Tasks.UI;

import Utilities.UIUtils;
import mission.Pages.BillPage;
import mission.Pages.CheckoutPage;
import mission.Pages.PageObjectManager;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class VerifyTotalCalculationOfItemPrize extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);


    public static void prizeCalculation() {

        BillPage billPage = PageObjectManager.getInstance()
                .getBillPage();


        UIUtils.waitForElementIsVisible(driver, billPage.getCheckoutOverviewLabel());
        UIUtils.staticWaitFor(3);

        List<WebElement> allPrizes = UIUtils.findMultipleElements(billPage.getAllProductPrize());

        double prizeAfterAddition = 0.00;

        for(WebElement individualPrize : allPrizes){
            String prize = individualPrize.getText();

            prizeAfterAddition = prizeAfterAddition + Double.parseDouble(prize.replace("$", ""));

        }
        logger.info("Prize: " +  prizeAfterAddition);

        UIUtils.staticWaitFor(3);

        String totalExpectedPrizeString = UIUtils.getText(billPage.getTotalPrizeBeforeTax());
        logger.info("totalExpectedPrizeString: " + totalExpectedPrizeString);
        double totalExpectedPrize = Double.parseDouble(totalExpectedPrizeString.replaceAll("[a-zA-Z:$ ]", ""));

        logger.info("totalExpectedPrize: " + totalExpectedPrize);

        assertEquals(prizeAfterAddition, totalExpectedPrize);

        logger.info("Prize of all items: " +  prizeAfterAddition + "Total Prize Before Tax : " + totalExpectedPrize);

    }

    public static void taxCalculation(double tax) {


        BillPage billPage = PageObjectManager.getInstance()
                .getBillPage();

        double prizeDiffrence = 0.00;

        double totalBeforeTax = Double.parseDouble(UIUtils.getText(billPage.getTotalPrizeBeforeTax()).replaceAll("[a-zA-Z:$ ]", ""));
        double totalAfterTax = Double.parseDouble(UIUtils.getText(billPage.getTotalPrizeAfterTax()).replaceAll("[a-zA-Z:$ ]", ""));
        double ExpectedTotalTax = Double.parseDouble(UIUtils.getText(billPage.getTax()).replaceAll("[a-zA-Z:$ ]", ""));

        prizeDiffrence = totalAfterTax - totalBeforeTax;

        double actualTaxPercentBeforeRoundOff = prizeDiffrence/totalBeforeTax * 100;

        double actualTaxPercent = BigDecimal.valueOf(actualTaxPercentBeforeRoundOff)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
        assertEquals(actualTaxPercent, tax);
        logger.info("Calculated Tax percent is: " + actualTaxPercent + " %");

        //Tax Percent in UI is Incorrect Leads to failure (potential defect)
        assertEquals(actualTaxPercent, ExpectedTotalTax);
        logger.info("Total Value matches after adding : "+ actualTaxPercent + " %");
    }
}