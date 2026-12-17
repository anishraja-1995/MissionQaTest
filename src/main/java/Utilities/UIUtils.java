package Utilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sun.tools.jxc.ConfigReader;
import mission.BasePage;
import mission.LoadProp;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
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



    public static void clickTheElement(By locator) {
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.click();

    }

    public static void enterText(By locator, String value) {
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);
    }

    public static String getText(By locator) {
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );

        return element.getText();

    }

    public static List<WebElement> findMultipleElements(By locator) {
        wait=new WebDriverWait(driver, Duration.ofSeconds(30));
        List<WebElement> elements = driver.findElements(locator);
        return elements;
    }

    public static String getPageTitle(WebDriver driver) {
        return driver.getTitle();
    }


    public static WebElement waitForElementIsVisible(
            WebDriver driver, By locator) {

        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT))
                .pollingEvery(Duration.ofSeconds(POLLING_INTERVAL))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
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