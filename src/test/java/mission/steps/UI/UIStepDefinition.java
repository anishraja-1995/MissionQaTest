package mission.steps.UI;


import Utilities.UIUtils;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import mission.HomePage;
import mission.LoadProp;
import mission.pages.HomePageObjects;
import mission.pages.PageObjectManager;
import mission.pages.ShoppingCart;
import mission.tasks.UI.*;
import org.apache.commons.logging.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static Utilities.UIUtils.getPageTitle;
import static mission.BasePage.driver;
import static org.testng.AssertJUnit.assertEquals;


public class UIStepDefinition {

    private static final Logger logger =
            LogManager.getLogger(Log.class);

    @Given("User am on the home page")
    public void iAmOnTheHomePage() {
        HomePage.homePage();
    }

    @Given("User login in with the following details")
    public void i_login_in_with_the_following_details(DataTable dataTable) {

        String expectedTitle = LoadProp.getProperty("Home.Page.Title");
        String actualTitle = getPageTitle(driver);

        Assert.assertEquals(actualTitle, expectedTitle, "Expecting a different title");

        logger.info("Browser Launched Successfully");

        List<Map<String, String>> credentialsMap =
                dataTable.asMaps(String.class, String.class);

        String username = credentialsMap.get(0).get("userName");
        String password =  credentialsMap.get(0).get("Password");

        Login.loginToApplicationWith(username, password);
    }

    @Given("User add the following items to the basket")
    public void i_add_the_following_items_to_the_basket(DataTable dataTable) {
        List<String> itemsList = dataTable.asList();
        List<String> originalProductList = new ArrayList<>(itemsList);
        UIUtils.remember("OriginalProductList" , originalProductList);
        AddItemsToCart.addItems(itemsList);
    }

    @Given("User should see {int} items added to the shopping cart")
    public void i_should_see_items_added_to_the_shopping_cart(int noOfItems) {
        UIUtils.staticWaitFor(3);
        List<String> productList =  (List<String>) UIUtils.recall("OriginalProductList");
        List<String> removedProducts = (List<String>) UIUtils.recall("RemovedProductList");
        UIUtils.waitForElementIsVisible(driver, PageObjectManager.getInstance().getHomePageObjects().getCartIcon());
        int noOfCartItems = Integer.parseInt(UIUtils.getText(PageObjectManager.getInstance().getHomePageObjects().getCartIcon()));

         Assert.assertEquals(noOfCartItems, noOfItems, "Items quantity is mismatching");
        productList.removeAll(removedProducts);

        List<WebElement> products = UIUtils.findMultipleElements(PageObjectManager.getInstance().getShoppingCartPage().getCartProducts());

        List<String> actualProductList = new ArrayList<>();

        for (WebElement product : products) {
            actualProductList.add(product.getText().trim());
        }
        Assert.assertEquals(actualProductList, productList,
                "Actual product list does not match expected product list");
        }

    @Given("User verify that {int} items added in the shopping cart and each QTY should be {int}")
    public void i_verify_that_the_items_added_in_the_shopping_cart_and_each_QTY_should_be(int noOfItems, int qty) {
        VerifyCartAndQty.verify(noOfItems, qty);
    }



    @Given("User remove the following item:")
    public void i_remove_the_following_item(DataTable dataTable) {
        List<String> productName = dataTable.asList();
        UIUtils.remember("RemovedProductList", productName);
        RemoveProduct.remove(productName);
    }

    @Given("User click on the CHECKOUT button")
    public void i_click_on_the_checkout_button() {

        UIUtils.waitForElementIsVisible(driver, PageObjectManager.getInstance().getShoppingCartPage().getCheckout());
        UIUtils.clickTheElement(PageObjectManager.getInstance().getShoppingCartPage().getCheckout());
        UIUtils.staticWaitFor(2);
    }

    @Given("User type Checkout information as")
    public void i_type_Checkout_information_as(DataTable dataTable) {

        List<Map<String, String>> checkoutInformation =
                dataTable.asMaps(String.class, String.class);

        String firstName = checkoutInformation.get(0).get("FirstName");
        String lastName =  checkoutInformation.get(0).get("LastName");
        String zipCode =  checkoutInformation.get(0).get("ZipCode");

        CheckoutInformation.as(firstName, lastName, zipCode);

    }

    @When("User click on the CONTINUE button")
    public void i_click_on_the_continue_button() {
        UIUtils.staticWaitFor(2);
        UIUtils.clickTheElement(PageObjectManager.getInstance().getCheckoutPage().getContinueButton());
    }

    @Then("Item total will be equal to the total of items on the list")
    public void item_total_will_be_equal_to_the_total_of_items_on_the_list() {
       VerifyTotalCalculationOfItemPrize.prizeCalculation();
    }

    @Then("a Tax rate of {double} % is applied to the total")
    public void a_tax_rate_of_is_applied_to_the_total(double tax) {
        VerifyTotalCalculationOfItemPrize.taxCalculation(tax);
    }

    @And("I verify that the QTY count for each item should be {int}")
    public void iVerifyThatTheQTYCountForEachItemShouldBe(int expectedQty) {

        ShoppingCart shoppingCartPage = PageObjectManager.getInstance()
                .getShoppingCartPage();

        UIUtils.waitForElementIsVisible(driver, shoppingCartPage.getCartLabel());

        List<WebElement> allProductsQty = UIUtils.findMultipleElements(shoppingCartPage.getAllProductsQty());

        for(WebElement productQty : allProductsQty){
            int actualQty =  Integer.parseInt(productQty.getText());

            assertEquals(actualQty, expectedQty);
            logger.info("All Products Quantity are " +actualQty+ " Nos");

        }

    }

    @And("I should see {int} items added to the shopping cart")
    public void iShouldSeeItemsAddedToTheShoppingCart(int expectedItemCount) {
        HomePageObjects homePage = PageObjectManager.getInstance()
                .getHomePageObjects();

        UIUtils.staticWaitFor(3);
        UIUtils.waitForElementIsVisible(driver, homePage.getCartIcon());

        int noOfCartItems = Integer.parseInt(UIUtils.getText(homePage.getCartIcon()));

        assertEquals(noOfCartItems, expectedItemCount);
        logger.info(noOfCartItems + " Items Added To the Cart");
    }

    @And("I click on the shopping cart")
    public void iClickOnTheShoppingCart() {
        HomePageObjects homePage = PageObjectManager.getInstance()
                .getHomePageObjects();
        UIUtils.clickTheElement(homePage.getCartIcon());
    }
}
