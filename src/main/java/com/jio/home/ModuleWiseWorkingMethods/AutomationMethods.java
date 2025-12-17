package com.jio.home.ModuleWiseWorkingMethods;

import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.PageObjectClasses.NetworkSettingsPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AutomationMethods {

    IOSDriver driver;
    FluentWait<IOSDriver> wait;
    DashboardPOC dashboard;
    NetworkSettingsPOC network_poc;
    AppiumUtils utils;

    public AutomationMethods(IOSDriver driver) {
        this.driver = driver;
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))        // Total wait time
                .pollingEvery(Duration.ofMillis(1));
        dashboard = new DashboardPOC(driver);
        network_poc = new NetworkSettingsPOC(driver);
        utils = new AppiumUtils(driver);
    }

    public void setImplicitWaits(int wait) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));
    }

    public WebDriverWait customWait(int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public void hardWait(int seconds) {
        try {Thread.sleep(seconds* 1000L);} catch (InterruptedException e) {throw new RuntimeException(e);}
        AddLogsInReport.infoMessage("Waiting for "+seconds+"seconds until the screen gets loaded completely");
    }


}
