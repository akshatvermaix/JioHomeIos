package com.jio.home.ModuleWiseWorkingMethods;

import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.PageObjectClasses.NetworkSettingsPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.iOSSpecificMethods.LocatingStrategies;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Random;

public class AutomationMethods {

    IOSDriver driver;
    FluentWait<IOSDriver> wait;
    DashboardPOC dashboard;
    NetworkSettingsPOC network_poc;
    AppiumUtils utils;
    LocatingStrategies locate;

    public AutomationMethods(IOSDriver driver) {
        this.driver = driver;
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))        // Total wait time
                .pollingEvery(Duration.ofMillis(1));
        dashboard = new DashboardPOC(driver);
        network_poc = new NetworkSettingsPOC(driver);
        utils = new AppiumUtils(driver);
        locate = new LocatingStrategies(driver);
    }

    public void setImplicitWaits(int wait) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));
    }

    public WebDriverWait customWait(int timeout) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public void hardWait(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        AddLogsInReport.infoMessage("Waiting for " + seconds + "seconds until the screen gets loaded completely");
    }

    public void clickBackButton(int times){
        for(int i=1;i<=times;i++){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_connected_home"))).click();
            AddLogsInReport.infoMessage("Clicked BACK button to navigate to previous screen");
        }
    }

    public void navigateToDashboard() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Home"))).click();
        AddLogsInReport.infoMessage("Navigated to JioHome Dashboard page");
    }

    public void navigateToAutomationsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_tabbar_automation"))).click();
        AddLogsInReport.infoMessage("Navigated to \"Automations\" section");
    }

    public String createNewAutomation(String automationName, String mode, String[] time, String sunType, String deviceName, String sensor, String status, String sensor2, String status2) {
        clickOnAddButtonOfAddTriggers();
        enterAutomationName(automationName);
        clickOnAddButtonOfAddTriggers();
        selectMode(mode);
        clickOnAddButtonOfAddTriggers();
        selectSpecificTime(time);
        clickOnAddButtonOfAddTriggers();
        setSunriseOrSunset(sunType);
        clickOnAddButtonOfAddTriggers();
        String curDevice = setActionsOfAnotherDevice(deviceName);
//        deviceTriggers(curDevice);
        clickOnAddButtonOfAddTriggers();
        setSensorDetectsAnActivity(sensor, status);
        clickOnAddButtonOfAddTriggers();
        setSensorDetectsAnActivity(sensor2, status2);
        saveAutomation();
        return automationName;
    }

    public void saveAutomation(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
        AddLogsInReport.infoMessage("Clicked on 'SAVE' button");
        try{
            setImplicitWaits(1);
            driver.findElement(AppiumBy.iOSNsPredicateString("label=='No two automations can have same name. Please use another name.'")).isDisplayed();
            AddLogsInReport.infoMessage("App thrown an error:<br>No two automations can have same name. Please use another name.");
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).clear();
            AddLogsInReport.infoMessage("Cleared the existing text");
            String name="Auto"+new Random().nextInt(1000);
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).sendKeys(name);
            AddLogsInReport.infoMessage("Entered the new name: "+name);
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
            AddLogsInReport.infoMessage("Clicked on 'SAVE' button");
        }
        catch (Exception ignored){}
        setImplicitWaits(10);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void saveAutomationAlongWithShortcut(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
        AddLogsInReport.infoMessage("Clicked on 'SAVE' button");
        try{
            setImplicitWaits(1);
            driver.findElement(AppiumBy.iOSNsPredicateString("label=='No two automations can have same name. Please use another name.'")).isDisplayed();
            AddLogsInReport.infoMessage("App thrown an error:<br>No two automations can have same name. Please use another name.");
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).clear();
            AddLogsInReport.infoMessage("Cleared the existing text");
            String name="Auto"+new Random().nextInt(1000);
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).sendKeys(name);
            AddLogsInReport.infoMessage("Entered the new name: "+name);
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
            AddLogsInReport.infoMessage("Clicked on 'SAVE' button");
        }
        catch (Exception ignored){}
        setImplicitWaits(10);
        locate.clickElementBasedOnImage("triggerOFF");
        AddLogsInReport.infoMessage("Reversed the toggle button");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void isAutomationShortcutPresent(String name){
        WebElement parent=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Automation']//following-sibling::XCUIElementTypeScrollView")));
        String act=parent.findElement(AppiumBy.iOSNsPredicateString("label=='"+name+"'")).getAttribute("value");
        Assert.assertEquals(act,name);
        AddLogsInReport.infoMessage("Automation with name: "+name+" is present on the homepage of JioHome");
    }

    public void enterAutomationName(String automationName){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).sendKeys(automationName);
        AddLogsInReport.infoMessage("Entered name in the text field is: "+automationName);
    }

    public void blankNameErrorCheck(){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Name field can’t be left blank'")));
        AddLogsInReport.infoMessage("An error: 'Name field can’t be left blank' has appeared as expected");
    }
    public void clickOnAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Add\"`][1]"))).click();
        AddLogsInReport.infoMessage("Clicked on ADD button to create a new automation");
    }
    public void clickOnAddButtonOfAddTriggers() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Add\"`][1]"))).click();
        AddLogsInReport.infoMessage("Clicked on ADD button to ADD TRIGGERS");
    }
    public void clickOnAddButtonOfSelectActions() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Add\"`][2]"))).click();
        AddLogsInReport.infoMessage("Clicked on ADD button to SELECT ACTIONS");
    }

    public void createShortcutFromDetailsPage(String name){
        utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+name+"'");
        AddLogsInReport.infoMessage("Swiped down the list until "+name+" appears");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(name))).click();
        AddLogsInReport.infoMessage("Clicked on Automation: "+name);
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_notification"))).click();
        AddLogsInReport.infoMessage("Clicked on 3 dot menu present a top right corner");
        locate.clickElementBasedOnImage("triggerOFF");
        AddLogsInReport.infoMessage("Reversed the toggle to create a new shortcut");
        clickBackButton(1);
    }

    public void playAutomation(String name){
        utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+name+"'");
        AddLogsInReport.infoMessage("Swiped down the list until "+name+" appears");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+name+"']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on PLAY button of automation with name: "+name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Automation "+name+" played successfully.'")));
        AddLogsInReport.infoMessage("Toast has been observed: Automation "+name+" played successfully.");
    }

    public void deleteAutomation(String automationName) {
        utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+automationName+"'");
        AddLogsInReport.infoMessage("Swiped down the list until "+automationName+" appears");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(automationName))).click();
        AddLogsInReport.infoMessage("Clicked on Automation: "+automationName);
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_notification"))).click();
        AddLogsInReport.infoMessage("Clicked on 3 dot menu present a top right corner");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Delete"))).click();
        AddLogsInReport.infoMessage("Selected Delete option and automation has been deleted successfully");
    }
    public void deleteAutomation2() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[8]"))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_notification"))).click();
        AddLogsInReport.infoMessage("Clicked on 3 dot menu present a top right corner");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Delete"))).click();
        AddLogsInReport.infoMessage("Selected Delete option and automation has been deleted successfully");
    }

    public void selectMode(String mode) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Modes']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on MODES option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='" + mode + "']//following-sibling::XCUIElementTypeOther"))).click();
        AddLogsInReport.infoMessage("Selected mode is: "+mode);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void selectSpecificTime(String[] time) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='At a specific time']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on AT A SPECIFIC TIME option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Set"))).click();
        AddLogsInReport.infoMessage("Clicked on SET button to set the time");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypePickerWheel[1]"))).sendKeys(time[0]);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypePickerWheel[2]"))).sendKeys(time[1]);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypePickerWheel[3]"))).sendKeys(time[2]);
        AddLogsInReport.infoMessage("Time duration set is: "+time[0]+":"+time[1]+" "+time[2]);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"Set Time\"`][2]"))).click();
        AddLogsInReport.infoMessage("Clicked on 'Set Time' button");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void setSunriseOrSunset(String sunType) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='At sunrise or sunset']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on AT SUNRISE OR SUNSET option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='" + sunType + "']//following-sibling::XCUIElementTypeOther"))).click();
        AddLogsInReport.infoMessage("Selected type is: "+sunType);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public String setActionsOfAnotherDevice(String deviceName) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Actions of another device']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on ACTIONS OF ANOTHER DEVICE option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(deviceName))).click();
        AddLogsInReport.infoMessage("Clicked on "+deviceName);
        deviceTriggers(deviceName);
        return deviceName;
    }

    public void setSensorDetectsAnActivity(String sensor, String status) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Sensor detects an activity']//following-sibling::XCUIElementTypeImage"))).click();
        AddLogsInReport.infoMessage("Clicked on SENSOR DETECTS AN ACTIVITY option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='" + sensor + "'"))).click();
        AddLogsInReport.infoMessage("Clicked on "+sensor);
        sensorTriggers(sensor, status);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void deviceTriggers(String device) {
        if(device.toLowerCase().contains("simple alert")){
            locate.clickElementBasedOnImage("triggerOFF");
            AddLogsInReport.infoMessage("Reversed the toggle button");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Turn On"))).click();
            AddLogsInReport.infoMessage("Selected TURN ON Alert");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
            AddLogsInReport.infoMessage("Clicked on 'DONE' button");
        }
    }

    public void sensorTriggers(String sensor, String status) {
        if (sensor.toLowerCase().contains("door window sensor") || sensor.toLowerCase().contains("water leak sensor") || sensor.toLowerCase().contains("motion sensor"))
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='" + status + "']//following-sibling::XCUIElementTypeOther"))).click();
        AddLogsInReport.infoMessage("Selected the "+sensor+" sensor and status set is: "+status);
    }

    public void adjustHomeDevices() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Adjust home devices"))).click();
        AddLogsInReport.infoMessage("Clicked on ADJUST HOME DEVICES option");
        //IMPLEMENTATION IS PENDING
    }

    public void remindMe(String action, String message, Integer priority){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Remind me"))).click();
        AddLogsInReport.infoMessage("Clicked on REMIND ME option");
        switch (action)
        {
            case "Send notification":
                sendNotification(message);
                break;
            case "Send alert":
                sendAlert(message,priority);
                break;
        }
    }

    public void sendNotification(String message){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Send notification"))).click();
        AddLogsInReport.infoMessage("Clicked on SEND NOTIFICATIONS option");
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).sendKeys(message);
        AddLogsInReport.infoMessage("Notification message set is :"+message);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void sendAlert(String message, int priority){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Send alert"))).click();
        AddLogsInReport.infoMessage("Clicked on SEND ALERT option");
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("XCUIElementTypeTextField"))).sendKeys(message);
        AddLogsInReport.infoMessage("Alert message set is :"+message);
        if(driver.isKeyboardShown())
            driver.findElement(AppiumBy.accessibilityId("Return")).click();
        locate.clickElementBasedOnImage_identicalCase("alertpriority",priority-1);
        AddLogsInReport.infoMessage("Clicked on "+priority+"th Alert priority");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Done"))).click();
        AddLogsInReport.infoMessage("Clicked on 'DONE' button");
    }

    public void timeDelay(String[] time){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Time delay"))).click();
        AddLogsInReport.infoMessage("Clicked on TIME DELAY option");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("0 hr"))).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='hours']//child::XCUIElementTypePickerWheel"))).sendKeys(time[0]);
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='hours']//child::XCUIElementTypePickerWheel[@value='"+time[0]+"']")));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='Minutes']//child::XCUIElementTypePickerWheel"))).sendKeys(time[1]);
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='Minutes']//child::XCUIElementTypePickerWheel[@value='"+time[1]+"']")));
//        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='Seconds']//child::XCUIElementTypePickerWheel]"))).sendKeys(time[2]);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypePicker[@label='Seconds']//child::XCUIElementTypePickerWheel[@value='"+time[2]+"']")));
        AddLogsInReport.infoMessage("Time set is"+time[0]+"Hrs "+time[1]+"Mins "+ time[2]+"Secs");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Confirm"))).click();
        AddLogsInReport.infoMessage("Clicked on 'CONFIRM' button");
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Save"))).click();
        AddLogsInReport.infoMessage("Clicked on 'SAVE' button");
    }
}