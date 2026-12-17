package mission.tasks.ui;

import utilities.UIUtils;
import mission.pages.BillPage;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.testng.AssertJUnit.assertEquals;

public class VerifyTotalCalculationOfItemPrice extends UIUtils {

    private static final Logger logger =
            LogManager.getLogger(Log.class);

    static BillPage billPage = new BillPage(driver);

    public static void prizeCalculation() {


        UIUtils.waitForElementIsVisible(driver, billPage.getCheckoutOverviewLabel());


        List<WebElement> allPrizes = UIUtils.findMultipleElements(billPage.getAllProductPrize());

        double priceAfterAddition = 0.00;

        for(WebElement individualPrize : allPrizes){
            String prize = individualPrize.getText();

            priceAfterAddition = priceAfterAddition + Double.parseDouble(prize.replace("$", ""));

        }
        logger.info("Prize: " +  priceAfterAddition);



        String totalExpectedPrizeString = UIUtils.getText(billPage.getTotalPrizeBeforeTax());
        logger.info("totalExpectedPrizeString: " + totalExpectedPrizeString);
        double totalExpectedPrize = Double.parseDouble(totalExpectedPrizeString.replaceAll("[a-zA-Z:$ ]", ""));

        logger.info("totalExpectedPrize: " + totalExpectedPrize);

        assertEquals(priceAfterAddition, totalExpectedPrize);

        logger.info("Prize of all items: " +  priceAfterAddition + "Total Prize Before Tax : " + totalExpectedPrize);

    }

    public static void taxCalculation(double tax) {


        double priceDiffrence = 0.00;

        double totalBeforeTax = Double.parseDouble(UIUtils.getText(billPage.getTotalPrizeBeforeTax()).replaceAll("[a-zA-Z:$ ]", ""));
        double totalAfterTax = Double.parseDouble(UIUtils.getText(billPage.getTotalPrizeAfterTax()).replaceAll("[a-zA-Z:$ ]", ""));
        double actualTax = Double.parseDouble(UIUtils.getText(billPage.getTax()).replaceAll("[a-zA-Z:$ ]", ""));

        priceDiffrence = totalAfterTax - totalBeforeTax;

        double actualTaxPercent = priceDiffrence/totalBeforeTax * 100;


        BigDecimal subtotal = BigDecimal.valueOf(totalBeforeTax);
        BigDecimal rate = BigDecimal.valueOf(actualTaxPercent);

        BigDecimal expectedTax = subtotal.multiply(rate)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal actualTaxFromUI = BigDecimal.valueOf(actualTax)
                .setScale(2, RoundingMode.HALF_UP);

        Assert.assertEquals(actualTaxFromUI, expectedTax,
                "Tax calculation mismatch");

        logger.info("Calculated Tax percent is: " + actualTaxPercent + " %");
    }
}