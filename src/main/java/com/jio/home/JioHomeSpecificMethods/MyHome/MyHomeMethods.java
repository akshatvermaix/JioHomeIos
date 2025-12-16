package com.jio.home.JioHomeSpecificMethods.MyHome;

import com.jio.home.iOSSpecificMethods.iOSFeatures;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.ExtentReports.AddLogsInReport;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;


public class MyHomeMethods {

    public IOSDriver driver;
    public Properties prop;
    public FluentWait<IOSDriver> wait;
    public FluentWait<IOSDriver> moderateWait;
    public FluentWait<IOSDriver> longWait;
    AppiumUtils utils;
    iOSFeatures feature;

    public MyHomeMethods(IOSDriver driver, Properties prop) {
        this.driver=driver;
        this.prop=prop;
        utils=new AppiumUtils(driver);
        feature=new iOSFeatures(driver);
        wait=new FluentWait<>(driver).pollingEvery(Duration.ofMillis(5)).withTimeout(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class);
        moderateWait=new FluentWait<>(driver).pollingEvery(Duration.ofMillis(5)).withTimeout(Duration.ofSeconds(60));
        longWait=new FluentWait<>(driver).pollingEvery(Duration.ofMillis(5)).withTimeout(Duration.ofSeconds(200));
    }

    public void isIOTDeviceScanned(String macId){
        feature.killApp();
        feature.launchApp();
        WebElement parent = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc=\"Notification Icon\"]//following-sibling::android.view.View")));
        parent.findElement(AppiumBy.xpath("//android.view.View[2]")).click();
        AddLogsInReport.infoMessage("navigated to DEVICES section");
        longWait.until(ExpectedConditions.or(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Add")),
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Add device"))));
        utils.setImplicitWait(2);
        try{driver.findElement(AppiumBy.accessibilityId("Add")).click();utils.setImplicitWait(10);}
        catch (Exception e){driver.findElement(AppiumBy.accessibilityId("Add device")).click();utils.setImplicitWait(10);}
        AddLogsInReport.infoMessage("Clicked on ADD buton at bottom left corner of the screen");
        moderateWait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\""+macId+"\"]")));
        AddLogsInReport.infoMessage("Device has been scanned successfully with MAC ID :"+macId);
    }

    public void onboardDevice(String macId,String ssid,String pwd,String roomName,String setDeviceName) {
        moderateWait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\""+macId+"\"]//following-sibling::android.view.View"))).click();
        AddLogsInReport.infoMessage("Selected the device with "+macId+" for further onboarding process and Clicked on NEXT button");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Next"))).click();
        AddLogsInReport.infoMessage("Device validation is in progress...");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Device validation in progress\"]")));
        AddLogsInReport.infoMessage("Device has been validated successfully");
        if (!driver.findElements(AppiumBy.xpath("//android.widget.TextView[@text=\"Device validation failed\"]")).isEmpty()) {
            AddLogsInReport.infoMessage("Device validation is failed. So trying again...");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Try Again"))).click();
            AddLogsInReport.infoMessage("Clicked on Try Again button");
            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\""+macId+"\"]//following-sibling::android.view.View"))).click();
            AddLogsInReport.infoMessage("Selected the device with "+macId+" for further onboarding process");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Next"))).click();
            AddLogsInReport.infoMessage("Clicked on NEXT button");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Device validation in progress\"]")));
            AddLogsInReport.infoMessage("Device validation is in progress...");
        }
        AddLogsInReport.infoMessage("Device has been validated successfully");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Add to WiFi network\"]")));
        utils.scroll(ssid);
        AddLogsInReport.infoMessage("Scrolled until the "+ssid+" is found");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.TextView[@text=\""+ssid+"\"]//following-sibling::android.widget.RadioButton"))).click();
        AddLogsInReport.infoMessage("Clicked on "+ssid);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Next"))).click();
        AddLogsInReport.infoMessage("Clicked on NEXT button");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Enter WiFi password\"]")));
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("android.widget.EditText"))).clear();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("android.widget.EditText"))).sendKeys(pwd);
        AddLogsInReport.infoMessage("Entered the Password of the selected SSID and Clicked on Connect button");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Connect"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Connecting to WiFi network\"]")));
        AddLogsInReport.infoMessage("Device addition is going on...");
        longWait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Device information\"]")));
        AddLogsInReport.infoMessage("Device addition is successful and Room assign page has been displayed");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.TextView[@text=\""+roomName+"\"]"))).click();
        AddLogsInReport.infoMessage("Selected the room :"+roomName);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("android.widget.EditText"))).clear();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("android.widget.EditText"))).sendKeys(setDeviceName);
        AddLogsInReport.infoMessage("Renamed the device to "+setDeviceName);
        String deviceName = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("android.widget.EditText"))).getText();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
        AddLogsInReport.infoMessage("Clicked on SAVE button");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"Device added successfully\"]")));
        AddLogsInReport.infoMessage("Device has been onboarded successfully");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("View Device Controls"))).click();
        AddLogsInReport.infoMessage("Clicked on View Device Controls option");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(deviceName)));
        AddLogsInReport.infoMessage("Device details page has been displayed with name as "+deviceName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Back"))).click();
        AddLogsInReport.infoMessage("Navigated back to devices list page");
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text='" + deviceName + "']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text='" + deviceName + "']//parent::android.view.View")));
        AddLogsInReport.infoMessage("Device is displaying in devices list also");
    }

    public void deleteDevice(String deviceName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text='"+deviceName+"']"))).click();
        AddLogsInReport.infoMessage("Selected the device with name "+deviceName);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("More details"))).click();
        AddLogsInReport.infoMessage("Clicked on MORE DETAILS option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.view.View[@content-desc='"+deviceName+"']//following-sibling::android.widget.Button"))).click();
        AddLogsInReport.infoMessage("Clicked on Settings button");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Map<String, Object> params = new HashMap<>();
        params.put("direction", "down"); // up, down, left, right
        params.put("strategy", "-android uiautomator"); // The only supported strategies are: [accessibility id, class name, -android uiautomator].
        params.put("selector", "new UiSelector().description(\"Delete Device\")");
        js.executeScript("mobile: scroll", params);
        AddLogsInReport.infoMessage("Scrolled until the target item is found");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Delete Device"))).click();
        AddLogsInReport.infoMessage("Clicked on Delete Device");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Yes"))).click();
        AddLogsInReport.infoMessage("Popup Appeared and Clicked on YES button");
        wait.until(ExpectedConditions.or(
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Add")),
                ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Add device"))));
        AddLogsInReport.infoMessage("Device deletion is successful");
    }
}
