package utilities;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mission.BasePage;
import mission.LoadProp;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;


public class UIUtils extends BasePage {


//    public static WebDriver driver;
//    public static WebDriverWait wait;

//    public UIUtils(WebDriver driver) {
//
//        this.driver = driver;
//
//        this.wait = new WebDriverWait(
//                driver,
//                Duration.ofSeconds(30)
//        );
//    }

    private static Map<String, Object> memory = new HashMap<>();

    public static void remember(String key, Object value) {
        memory.put(key, value);
    }

    public static Object recall(String key) {
        return memory.get(key);
    }

    private static final int TIMEOUT = Integer.parseInt(LoadProp.getProperty("polling.timeout"));

    private static final int POLLING_INTERVAL = Integer.parseInt(LoadProp.getProperty("polling.interval"));



    public static void clickTheElement(WebElement element) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement clickableElement = wait.until(
                ExpectedConditions.elementToBeClickable(element)
        );

        clickableElement.click();

    }

    public static void enterText(WebElement element, String value) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement TargetElement = wait.until(
                ExpectedConditions.visibilityOf(element)
        );

        TargetElement.clear();
        TargetElement.sendKeys(value);
    }

    public static String getText(WebElement element) {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement targetElement = wait.until(
                ExpectedConditions.visibilityOf(element)
        );

        return targetElement.getText();

    }

    public static List<WebElement> findMultipleElements(List<WebElement> elements) {

            return elements;
    }

    public static String getPageTitle(WebDriver driver) {
        return driver.getTitle();
    }


    public static WebElement waitForElementIsVisible(
            WebDriver driver, WebElement element) {

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT))
                .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    public static WebElement waitForElementIsClickable(
            WebDriver driver, By locator) {

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT))
                .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    public static void staticWaitFor(int seconds) {

        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Wait interrupted", e);
        }
    }


}