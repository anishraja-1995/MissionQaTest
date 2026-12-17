package mission;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Hook extends BasePage {

    BrowserSetup browsersetup = new BrowserSetup();
    private static final int WAIT_SEC = 20;


    @Before("@UI")
    public void initializeTest() {
        browsersetup.selectBrowser();
        driver.manage().deleteAllCookies();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        driver.manage().timeouts().pageLoadTimeout(WAIT_SEC, TimeUnit.SECONDS);
//        driver.manage().timeouts().implicitlyWait(WAIT_SEC, TimeUnit.SECONDS);
//        driver.manage().timeouts().setScriptTimeout(WAIT_SEC, TimeUnit.SECONDS);
        new iniClass();
    }

    /**
     * Executed after each UI tagged scenario
     */
    @After("@UI")
    public void screenshot(Scenario scenario) {

        if (scenario.isFailed()) {

            String screenShotFilename = scenario.getName().replace(" ", "")
                    + new Timestamp(new Date().getTime()).toString()
                    .replaceAll("[^a-zA-Z0-9]", "")
                    + "_" + LoadProp.getProperty("Browser") + ".jpg";

            try {

                byte[] screenshotBytes = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshotBytes,
                        "image/png",
                        scenario.getName()
                );

                FileUtils.copyFile(
                        new File(LoadProp.getProperty("ScreenshotLocation")
                                + screenShotFilename),
                        new File(LoadProp.getProperty("ScreenshotLocation")
                                + screenShotFilename)
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (driver != null) {
            driver.quit();
        }
    }
}

