package com.jio.home.ModuleWiseWorkingMethods;

import com.aventstack.extentreports.App;
import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.iOSSpecificMethods.CompareImages;
import com.jio.home.iOSSpecificMethods.LocatingStrategies;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DevicesMethods {

    IOSDriver driver;
    FluentWait<IOSDriver> wait;
    DashboardPOC dashboard;
    AppiumUtils utils;
    LocatingStrategies locate;
    CompareImages compareImages;

    public DevicesMethods(IOSDriver driver) {
        this.driver = driver;
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))        // Total wait time
                .pollingEvery(Duration.ofMillis(1));
        dashboard = new DashboardPOC(driver);
        utils = new AppiumUtils(driver);
        locate=new LocatingStrategies(driver);
        compareImages=new CompareImages();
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

    public void navigateToDevices(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeTabBar[@label='Tab Bar']//XCUIElementTypeButton[@label='Devices']"))).click();
    }

    public void switchGateway(String gateway){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Devices']//following-sibling::XCUIElementTypeImage[2]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Switch smart hub")));
        utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+gateway+"'");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+gateway+"']//following-sibling::XCUIElementTypeOther"))).click();
        setImplicitWaits(2);
        try{
            driver.findElement(AppiumBy.accessibilityId("Switch")).click();
        }
        catch (Exception e){
            driver.findElement(AppiumBy.accessibilityId("Close")).click();
        }
        setImplicitWaits(10);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+gateway+"']//following-sibling::XCUIElementTypeOther")));
    }

    public String connectedGatewayIs(){
        return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Devices']//following-sibling::XCUIElementTypeStaticText"))).getText();
    }

    public void compareTwoItems(String s1,String s2){
        Assert.assertEquals(s1,s2);
    }

    public void openDeviceDetails(String deviceName){
        utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+deviceName+"'");
        try{
            String status1=driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+deviceName+"']//following-sibling::XCUIElementTypeStaticText[1]")).getText();
            String status2=driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+deviceName+"']//following-sibling::XCUIElementTypeStaticText[2]")).getText();
            if(status1.contains("Offline") || status2.contains("Offline"))
            {
                System.out.println("Device Is Offline.So could not be operated");
                AddLogsInReport.attachScreenshot();
            }
            else
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+deviceName+"']"))).click();
        }
        catch (Exception e){}
    }

    public void verifySimpleAlertFunctionalities(String alertType){
        locate.clickElementBasedOnImage("triggerOFF");
        setImplicitWaits(1);
        Assert.assertFalse(locate.isImageDisplayed("triggerOFF"));
        setImplicitWaits(10);
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Alert sound type']//following-sibling::XCUIElementTypeImage"))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+alertType+"']//following-sibling::XCUIElementTypeOther"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Close"))).click();
        String alertTypeSet=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Alert sound type']//following-sibling::XCUIElementTypeStaticText"))).getText();
        Assert.assertEquals(alertTypeSet,alertType);
    }

    public void verifyMotionSensorFunctionalities(){
        setImplicitWaits(2);
        try{
            driver.findElement(AppiumBy.iOSNsPredicateString("label=='Device is offline'")).isDisplayed();
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Close"))).click();
            AddLogsInReport.infoMessage("Device is offline.So could not perform operation");
        }
        catch (Exception e){
            String status=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Status']//following-sibling::XCUIElementTypeStaticText"))).getText();
            Assert.assertTrue(status.contains("Motion"));
        }
        setImplicitWaits(10);
    }

    public void verifyTempSensorFunctionalities(){
        setImplicitWaits(2);
        try{
            driver.findElement(AppiumBy.iOSNsPredicateString("label=='Device is offline'")).isDisplayed();
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Close"))).click();
            AddLogsInReport.infoMessage("Device is offline.So could not perform operation");
        }
        catch (Exception e){
            String status=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Status']//following-sibling::XCUIElementTypeStaticText"))).getText();
            Assert.assertTrue(status.contains("Temperature"));
        }
        setImplicitWaits(10);
    }

    public void verifyWaterSensorFunctionalities(){
        String status=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Status']//following-sibling::XCUIElementTypeStaticText"))).getText();
        Assert.assertTrue(status.contains("Safe"));
    }

    public void verifyTemperatureSensorFunctionalities(){
        String temp=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Temperature']//following-sibling::XCUIElementTypeStaticText"))).getText();
        String humidity=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Humidity']//following-sibling::XCUIElementTypeStaticText"))).getText();
        String battery=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Battery Health']//following-sibling::XCUIElementTypeStaticText"))).getText();
        Assert.assertTrue(temp.contains("C"));
        Assert.assertTrue(humidity.contains("%"));
        Assert.assertTrue(battery.contains("Critical"));
    }

    public void clickBackFromDevicesPage(String deviceName){
        try{
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+deviceName+"']//preceding-sibling::XCUIElementTypeImage"))).click();}
        catch (Exception ignored){}
    }

    public void clickSettingsOfDevice(String deviceName){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+deviceName+"']//following-sibling::XCUIElementTypeImage"))).click();
    }

}
