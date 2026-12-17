package mission.Pages;

import mission.Pages.LoginPage;

import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class PageObjectManager {

    private static final ThreadLocal<PageObjectManager> INSTANCE =
            new ThreadLocal<>();

    private PageObjectManager() {
    }

    public static PageObjectManager getInstance() {

        if (INSTANCE.get() == null) {
            INSTANCE.set(new PageObjectManager());
        }

        return INSTANCE.get();
    }

    private LoginPage loginPage;
    private HomePageObjects homePageObjects;
    private ShoppingCart shoppingCartPage;
    private CheckoutPage checkoutPage;
    private BillPage billPage;

    public LoginPage getLoginPage(){
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public HomePageObjects getHomePageObjects(){
        if (homePageObjects == null) {
            homePageObjects = new HomePageObjects();
        }
        return homePageObjects;
    }

    public ShoppingCart getShoppingCartPage(){
        if (shoppingCartPage == null) {
            shoppingCartPage = new ShoppingCart();
        }
        return shoppingCartPage;
    }

    public CheckoutPage getCheckoutPage(){
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage();
        }
        return checkoutPage;
    }

    public BillPage getBillPage(){
        if (billPage == null) {
            billPage = new BillPage();
        }
        return billPage;
    }


}