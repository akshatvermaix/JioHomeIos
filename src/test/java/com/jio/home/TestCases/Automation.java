package com.jio.home.TestCases;

import com.jio.home.ModuleWiseWorkingMethods.AutomationMethods;
import com.jio.home.Retry.RetryAnalyzer;
import com.jio.home.Setup.BaseClass;
import com.jio.home.iOSSpecificMethods.iOSFeatures;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class Automation extends BaseClass {

    AutomationMethods automationPart;
    String automationName="";
    String[] doorWindowSensorTriggers={"Door open","Door closed","Battery critical"};

    @BeforeClass
    public void configureApp() {
        iOSFunction.killAppWithoutLogs();
        iOSFunction.launchAppWithoutLogs();
        automationPart = new AutomationMethods(driver);
    }

    @Test(priority = 1,enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether a new Automation can be created successfully by applying MODES only")
    public void modesOnly() {
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto1");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.selectMode("Armed");
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 2,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully by applying AT A SPECIFIC TIME only")
    public void timeOnly() {
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto2");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.selectSpecificTime(new String[]{"9","50","PM"});
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 3,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully by applying AT SUNRISE OR SUNSET only")
    public void sunOnly() {
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto3");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.setSunriseOrSunset("Sunrise");
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 4,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully by applying ACTIONS OF ANOTHER DEVICE only")
    public void actionsOfDeviceOnly() {
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto4");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.setActionsOfAnotherDevice("Simple alert");
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 5,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully by applying SENSOR DETECTS AN ACTIVITY only")
    public void sensorsOnly() {
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto5");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.setSensorDetectsAnActivity("Door window sensor_53","Battery critical");
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 6,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully with SEND NOTIFICATIONS only")
    public void notificationsOnly(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto6");
        automationPart.clickOnAddButtonOfSelectActions();
        automationPart.remindMe("Send notification","Hi Hello 123",null);
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 7,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully with SEND ALERT only")
    public void alertsOnly(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto7");
        automationPart.clickOnAddButtonOfSelectActions();
        automationPart.remindMe("Send alert","Hi Hello 123456",8);
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 8,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully with TIME DELAY only")
    public void timeDelay(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto8");
        automationPart.clickOnAddButtonOfSelectActions();
        automationPart.timeDelay(new String[]{"10","10","00"});
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 9,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether app does not accepts the duplicates in automation names")
    public void duplicateNameCheck(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto1");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.setSunriseOrSunset("Sunset");
        automationPart.saveAutomation();
        automationPart.navigateToDashboard();
    }

    @Test(priority = 10,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether name field cannot be left blank while creating a new automation")
    public void blankName(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName(" ");
        automationPart.clickOnAddButtonOfSelectActions();
        automationPart.blankNameErrorCheck();
        automationPart.clickBackButton(1);
        automationPart.navigateToDashboard();
    }

    @Test(priority = 11,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new shortcut of the automation can be added on the Homepage of JioHome while creating a new automation ")
    public void shortcut(){
        automationPart.navigateToAutomationsTab();
        automationPart.clickOnAddButton();
        automationPart.enterAutomationName("Auto9");
        automationPart.clickOnAddButtonOfAddTriggers();
        automationPart.selectMode("Disarmed");
        automationPart.saveAutomationAlongWithShortcut();
        automationPart.navigateToDashboard();
        automationPart.isAutomationShortcutPresent("Auto9");
    }

    @Test(priority = 12,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new shortcut of the automation can be added on the Homepage of JioHome from the individual automation details page ")
    public void shortcut2(){
        automationPart.navigateToAutomationsTab();
        automationPart.createShortcutFromDetailsPage("Auto1");
        automationPart.navigateToDashboard();
        automationPart.isAutomationShortcutPresent("Auto1");
    }

    @Test(priority = 13,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be created successfully with all the combinations")
    public void fullTriggers() {
        automationPart.navigateToAutomationsTab();
        automationName=automationPart.createNewAutomation("Auto"+new Random().nextInt(1000),
                "Armed",
                new String[]{"9","20","PM"},
                "Sunrise",
                "Simple alert",
                "Door window sensor_53",
                "Door closed",
                "Water leak sensor_140",
                "Battery Critical"
        );
        automationPart.navigateToDashboard();
    }

    @Test(priority = 14,enabled = true,retryAnalyzer = RetryAnalyzer.class,description = "Verify whether any Automation can be Played successfully")
    public void playAutomation() {
        automationPart.navigateToAutomationsTab();
        automationPart.playAutomation("Auto6");
        automationPart.navigateToDashboard();
    }

    @Test(priority = 15,enabled = true,dependsOnMethods = "fullTriggers", retryAnalyzer = RetryAnalyzer.class,description = "Verify whether a new Automation can be Deleted successfully")
    public void deleteAutomation() {
        automationPart.navigateToAutomationsTab();
        automationPart.deleteAutomation(automationName);
        automationPart.navigateToDashboard();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if(result.getStatus()==ITestResult.FAILURE){
            iOSFeatures.killApp();
            iOSFeatures.launchApp();
        }
    }

    @AfterClass
    public void deleteAll() {
        iOSFeatures.killApp();
        iOSFeatures.launchApp();
        automationPart.navigateToAutomationsTab();
        boolean b = true;
        LocalTime start = LocalTime.now();
        LocalTime end = LocalTime.now();
        while (b || ChronoUnit.SECONDS.between(start ,end) < 50) {
            try {
                automationPart.deleteAutomation2();
                end = LocalTime.now();
            } catch (Exception e) {
                if (e instanceof org.openqa.selenium.NoSuchElementException || e instanceof org.openqa.selenium.TimeoutException)
                    b = false;
                else e.printStackTrace();
                end = LocalTime.now();
            }
        }
    }
}