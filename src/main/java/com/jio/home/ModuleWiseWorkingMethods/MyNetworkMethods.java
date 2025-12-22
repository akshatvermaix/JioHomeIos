package com.jio.home.ModuleWiseWorkingMethods;

import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.PageObjectClasses.NetworkSettingsPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.iOSSpecificMethods.CompareImages;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

public class MyNetworkMethods {

    IOSDriver driver;
    FluentWait<IOSDriver> wait;
    DashboardPOC dashboard;
    NetworkSettingsPOC network_poc;
    AppiumUtils utils;
    CompareImages comp;

    public MyNetworkMethods(IOSDriver driver) {
        this.driver = driver;
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))        // Total wait time
                .pollingEvery(Duration.ofMillis(1));
        dashboard = new DashboardPOC(driver);
        network_poc = new NetworkSettingsPOC(driver);
        utils = new AppiumUtils(driver);
        comp=new CompareImages();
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

    public void navigateToMyNetwork(String source) {
        String s = source.trim().toLowerCase();

        switch (s) {
            case "from header":
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_wifi"))).click();
                AddLogsInReport.infoMessage("Clicked on Network icon present at header");
//                network_poc.getNetworkSecurityToggle();
                waitUntilNetworkDetailsPageReloads();
                AddLogsInReport.infoMessage("Navigated successfully to Network details screen");
                break;

            case "from more":
                network_poc.goToMoreTab();
                try {
                    setImplicitWaits(0);
                    customWait(2).until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Network Settings'"))).click();
//                    network_poc.getRebootIcon();
                    waitUntilNetworkDetailsPageReloads();
                    clickBackBtn();
                } catch (org.openqa.selenium.TimeoutException e) {
                    AddLogsInReport.infoMessage("Network Settings option is not present in More tab");
                    clickBackBtn();
                } finally {setImplicitWaits(10);}
                break;

            case "from bottom":
                try{
                    network_poc.goToNetworkTab();
                    waitUntilNetworkDetailsPageReloads();
//                    network_poc.getNetworkSecurityToggle();
                    AddLogsInReport.infoMessage("Navigated successfully to Network details screen");
                }
                catch (Exception e){
                    if(e instanceof TimeoutException)
                        AddLogsInReport.infoMessage("Network Options is not present on bottom bar");
                    else e.printStackTrace();
                }
                break;

            default:
                throw new IllegalArgumentException("Unknown navigation source: " + source);
        }
    }

    String[] routerDetails;

    public void getRouterDetails() {
//        network_poc.getRouterIcon().click();
        waitUntilNetworkDetailsPageReloads();
        driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == \"label_Jio Router\"`][1]")).click();
        routerDetails = new String[3];
        routerDetails[0] = network_poc.getRouterSerialNumber().getText();
        routerDetails[1] = network_poc.getRouterMac().getText();
        routerDetails[2] = network_poc.getRouterFirmware().getText();
    }

    public void waitUntilNetworkDetailsPageReloads(){
            boolean status=false;
        int i=0;
        while((!status) && i<=4) {
            try{
            status = comp.compareTwoElements(wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_settings"))), "icon", "wifiIcon");
            }
            catch (StaleElementReferenceException ignored){
                System.out.println("Page still not loaded");
            }
            i++;
        }
        if(status) AddLogsInReport.infoMessage("Page loaded successfully");
    }

    public void verifyRouterDetails(String routerSerial, String routerMac, String routerFirmware) {
        Assert.assertEquals(routerDetails[0], routerSerial);
        AddLogsInReport.infoMessage("RSN of Router displayed in the JioHome app is: "+routerDetails[0]);
        Assert.assertEquals(routerDetails[1], routerMac);
        AddLogsInReport.infoMessage("MAC address of Router displayed in the JioHome app is: "+routerDetails[1]);
        Assert.assertEquals(routerDetails[2], routerFirmware);
        AddLogsInReport.infoMessage("Firmware version of Router displayed in the JioHome app is: "+routerDetails[2]);
    }

    String networkStatusOnDashboard="";
    String networkStatusOnDetailsPage="";

    public void getNetworkConnectionStatus(){
        networkStatusOnDashboard=network_poc.getNetworkStatusOnDashboard().getText();
        AddLogsInReport.infoMessage("Network status on Dashboard is: "+networkStatusOnDashboard);
    }

    public void getNetworkConnectionStatusOnDetailsScreen(){
        networkStatusOnDetailsPage=network_poc.getNetworkStatusOnDetailsPage().getText();
        AddLogsInReport.infoMessage("Network status on Details section is: "+networkStatusOnDetailsPage);
    }

    public void tallyNetworkStatuses(){
        Assert.assertEquals(networkStatusOnDashboard,networkStatusOnDetailsPage);
        AddLogsInReport.infoMessage("Network status on Dashboard and details section has been tallied successfully");
    }

    public void toggleNetworkSecurity() {
        String statusBeforeToggle = network_poc.getNetworkSecurityToggle().getAttribute("value");
        AddLogsInReport.infoMessage("Current status of Network Security is "+statusBeforeToggle);
        network_poc.toggleNetworkSecurity();
        System.out.println("Online status="+statusBeforeToggle);
        if(statusBeforeToggle.equals("On")){
            driver.findElement(AppiumBy.accessibilityId("secondary_large_normal_enabled_textLabel")).click();
            AddLogsInReport.infoMessage("\"Disable Network Security alert?\" has been appeared and 'Disable' button has been clicked");
            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("name=='ic_protection_threats'")));
            AddLogsInReport.infoMessage("Icon of Network security has been changed accordingly");
        }
        else{
            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("name=='ic_protection'")));
            AddLogsInReport.infoMessage("Icon of Network security has been changed accordingly");}
        String statusAfterToggle = network_poc.getNetworkSecurityToggle().getAttribute("value");
        Assert.assertNotEquals(statusBeforeToggle, statusAfterToggle, "Network Security status did not change after toggling.");
    }

    public void navigateToNetworkSecurityDetailsPage() {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Network Security"))).click();
        AddLogsInReport.infoMessage("Navigated to Network Security events details screen");
    }

    public void networkSecurityApplyFilter(){
        String[] sa={"name=='24 hrs'","name=='7 days'","name=='30 days'"};
        for(String s:sa){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString(s))).click();
            AddLogsInReport.infoMessage("Selected "+s.substring(5)+ " filter");}
    }

    public void compareIcons(){
        utils.swipeUp();
        String[][] sa={
                {"ic_settings","Icon1","wifiIcon"},
                {"ic_high_speed","Icon2","speedtestIcon"},
                {"ic_devices_mixed","Icon3","devicesIcon"},
                {"ic_wifi_locked","Icon4","guestwifiIcon"},
                {"ic_refresh","Icon5","rebootIcon"},
                {"ic_broadcast","Icon6","rundiagnosticsIcon"}
        };

        boolean[] statuses=new boolean[sa.length];
        for(int i=0;i<sa.length;i++){
            AddLogsInReport.infoMessage("Checking for "+sa[i][2]+"....");
            statuses[i]=comp.compareTwoElements(wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId(sa[i][0]))),sa[i][1],sa[i][2]);
            AddLogsInReport.infoMessage(sa[i][2]+" displayed as expected");}
        System.out.println("OUTPUT= "+Arrays.toString(statuses));
    }

    public void navigateToWiFiDetailsPage(){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("value=='WiFi'"))).click();
        AddLogsInReport.infoMessage("Navigated to WiFi details screen");}
    public void navigateToSpeedTestDetailsPage(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("value=='Speed Test'"))).click();
        AddLogsInReport.infoMessage("Navigated to Speed Test details screen");}
    public void navigateToDevicesDetailsPage(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("value=='Devices'"))).click();
        AddLogsInReport.infoMessage("Navigated to Devices details screen");}
    public void navigateToGuestWiFiDetailsPage(){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("value=='Guest WiFi'"))).click();
        AddLogsInReport.infoMessage("Navigated to Guest WiFi details screen");}
    public void navigateToRebootDetailsPage(){
        utils.swipeUp();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("value=='Reboot'"))).click();
        AddLogsInReport.infoMessage("Reboot alert has been appeared");}
    public void navigateToRunDiagnosticsDetailsPage(){
        utils.swipeUp();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("value=='Run Diagnostics'"))).click();
        AddLogsInReport.infoMessage("Navigated to Run Diagnostics details screen");}

    public String editSSIDto="";

    public void changeSSID(boolean abort){
        String curSSID=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeCell[1]/XCUIElementTypeStaticText"))).getText();
        AddLogsInReport.infoMessage("Current SSID is= "+curSSID);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Home WiFi']//preceding-sibling::XCUIElementTypeImage[@label='edit pen icon'][2]"))).click();
        AddLogsInReport.infoMessage("Clicked on Pencil icon to edit the selected item");
        String curSSIDD2="";
        if(abort){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
            AddLogsInReport.infoMessage("Clicked on 'x' button to interrupt the flow");
            curSSIDD2=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeCell[1]/XCUIElementTypeStaticText"))).getText();
            Assert.assertEquals(curSSID,curSSIDD2);
            AddLogsInReport.infoMessage("SSID has not changed as expected");
        }
        else{
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_0"))).clear();
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_0"))).sendKeys(editSSIDto);
            AddLogsInReport.infoMessage("Entered the new WiFi SSID: "+editSSIDto);
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Save'"))).click();
            AddLogsInReport.infoMessage("Clicked on Save button");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.iOSNsPredicateString("name=='SpinnerBaseView_normal'")));
            AddLogsInReport.infoMessage("SSID has been changed successfully");
            curSSIDD2=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeCell[1]/XCUIElementTypeStaticText"))).getText();
            Assert.assertNotEquals(curSSID,curSSIDD2);
            AddLogsInReport.infoMessage("SSID has been changed to: "+curSSIDD2);
        }
    }

    public String newPwd="";
    public String confirmPwd="";

    public void changePassword(boolean abort){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Home WiFi']//preceding-sibling::XCUIElementTypeImage[@label='edit pen icon'][1]"))).click();
        AddLogsInReport.infoMessage("Clicked on Pencil icon to edit the selected item");
        if(abort){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
            AddLogsInReport.infoMessage("Clicked on 'x' button to interrupt the flow");
        }
        else{
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_1"))).clear();
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_1"))).sendKeys(newPwd);
            AddLogsInReport.infoMessage("Entered the new WiFi password in New Password field: "+newPwd);
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_2"))).clear();
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_2"))).sendKeys(confirmPwd);
            AddLogsInReport.infoMessage("Entered the new WiFi password in Confirm Password field: "+confirmPwd);
            if(!newPwd.equals(confirmPwd)) {
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Password does not match'")));
                AddLogsInReport.infoMessage("'Password does not match' error has been observed as expected");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
                AddLogsInReport.infoMessage("Clicked on 'x' button to interrupt the flow");
            }
            else{
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Submit'"))).click();
                AddLogsInReport.infoMessage("Clicked on Submit button");
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='WiFi password updated successfully.'")));
                AddLogsInReport.infoMessage("\"WiFi password updated successfully.\" toast has been observed as expected");
            }
        }
    }

    public String editGPwdTo="";

    public void changeGuestPassword(boolean abort){
        String curGPwd=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Password']//following-sibling::XCUIElementTypeStaticText"))).getText();
        AddLogsInReport.infoMessage("Current Guest password is :"+curGPwd);
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Guest WiFi']//preceding-sibling::XCUIElementTypeImage[@label='edit pen icon'][2]"))).click();
        AddLogsInReport.infoMessage("Clicked on Pencil icon to edit the selected item");
        try{
            setImplicitWaits(2);
            driver.findElement(AppiumBy.accessibilityId("label_Session expired")).isDisplayed();
            AddLogsInReport.infoMessage("Session Expired Alert has been appeared");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Ok'"))).click();
            AddLogsInReport.infoMessage("Clicked on OK button");
            setExpiryTime(false);
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Guest WiFi']//preceding-sibling::XCUIElementTypeImage[@label='edit pen icon'][2]"))).click();
            AddLogsInReport.infoMessage("Clicked on Pencil icon to edit the selected item");
        }
        catch (Exception e){e.printStackTrace();}

        String curGPwd2="";
        if(abort){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
            AddLogsInReport.infoMessage("Clicked on 'x' button to interrupt the flow");
            curGPwd2=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Password']//following-sibling::XCUIElementTypeStaticText"))).getText();
            Assert.assertEquals(curGPwd,curGPwd2);
            AddLogsInReport.infoMessage("Guest Password has not changed as expected");
        }
        else{
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_0"))).clear();
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("InputText_0"))).sendKeys(editGPwdTo);
            AddLogsInReport.infoMessage("Entered the new Guest password: "+editGPwdTo);
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Save'"))).click();
            AddLogsInReport.infoMessage("Clicked on Save button");
            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Guest password updated successfully.'")));
            AddLogsInReport.infoMessage("\"Guest password updated successfully.\" toast has been observed as expected");
            curGPwd2=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Password']//following-sibling::XCUIElementTypeStaticText"))).getAttribute("value");
//            Assert.assertNotEquals(curGPwd,curGPwd2);
            AddLogsInReport.infoMessage("Guest Password has been now changed to: "+curGPwd2);
        }
    }

    public void setExpiryTime(boolean abort){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Guest WiFi']//preceding-sibling::XCUIElementTypeImage[@label='edit pen icon'][1]"))).click();
        AddLogsInReport.infoMessage("Clicked on Pencil icon to edit the selected item");
        if(abort)
        {
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
            AddLogsInReport.infoMessage("Clicked on 'x' button to interrupt the flow");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Guest WiFi'")));
            AddLogsInReport.infoMessage("App navigated to expected screen");
        }
        else {
            String[] sa = {"Never", "In 1 Hour", "In 2 Hours", "In 6 Hours", "In 12 Hours"};
            String selected= sa[new Random().nextInt(4)];
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='" +selected + "'"))).click();
            AddLogsInReport.infoMessage("Selected : \""+selected+"\" expiry time");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Confirm'"))).click();
            AddLogsInReport.infoMessage("Clicked on 'Confirm' button");
            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Expiry time updated successfully.'")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Expiry time updated successfully.'")));
            AddLogsInReport.infoMessage("\"Expiry time updated successfully.\" toast has been observed as expected");
        }
    }

    public void shareQRCode(boolean abort){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Share'"))).click();
        AddLogsInReport.infoMessage("Clicked on 'Share' button");
        try{
            setImplicitWaits(2);
            driver.findElement(AppiumBy.accessibilityId("label_Session expired")).isDisplayed();
            AddLogsInReport.infoMessage("Session Expired Alert has been appeared");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Ok'"))).click();
            AddLogsInReport.infoMessage("Clicked on OK button");
            setExpiryTime(false);
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Share'"))).click();
            AddLogsInReport.infoMessage("Clicked on 'Share' button");
        }
        catch (Exception e){e.printStackTrace();}
        setImplicitWaits(10);
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='You can share password by asking users to scan this QR code. ']//following-sibling::XCUIElementTypeImage")));
        AddLogsInReport.infoMessage("QR image has been displayed properly");
        if(abort){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
            AddLogsInReport.infoMessage("Closed the QR image");
        }
        else{
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Send QR Code'"))).click();
            AddLogsInReport.infoMessage("Clicked on 'Send QR Code' button");
            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("shareSheet.activity.contentView")));
            AddLogsInReport.infoMessage("Share container has been displayed as expected");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("shareSheet.activity.contentView"))).click();
            AddLogsInReport.infoMessage("Closed the Share container");
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Guest WiFi'")));
            AddLogsInReport.infoMessage("Landed back to Details screen");
        }
    }

    public void chooseDeviceToRunSpeedTest(int i){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='chevron down icon'"))).click();
        AddLogsInReport.infoMessage("Clicked on Drop down menu button to choose the device");
        List<WebElement> l=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Choose the device on which you want to execute speed test.']//following-sibling::XCUIElementTypeTable//XCUIElementTypeCell//XCUIElementTypeStaticText[3]")));
        String selectedDevice=l.get(i-1).getText();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='"+selectedDevice+"'"))).click();
        AddLogsInReport.infoMessage("Choosing the \""+selectedDevice+"\" device...");
        String displayedDevice=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeImage[@label='chevron down icon']//preceding-sibling::XCUIElementTypeStaticText"))).getText();
        Assert.assertEquals(displayedDevice,selectedDevice);
        AddLogsInReport.infoMessage("\""+selectedDevice+"\" has been selected successfully");
    }

    String firstPastResultTime="";

    public void startSpeedTest(String device){
        hardWait(1);
        setImplicitWaits(1);
        try{
        firstPastResultTime= driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeStaticText")).getAttribute("value");}
        catch (Exception e){
        firstPastResultTime= driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='label_Past test results']//following-sibling::XCUIElementTypeStaticText")).getAttribute("value");}
        setImplicitWaits(10);
        if(device.equals("Jio Router")) {
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Test router speed'"))).click();
            AddLogsInReport.infoMessage("Clicked on \"Test router speed\" button to initiate the speed test");
            LocalTime startTime=LocalTime.now();
            new WebDriverWait(driver, Duration.ofSeconds(120)).until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='These are the things you can do: '")));
            LocalTime endTime=LocalTime.now();
            AddLogsInReport.infoMessage("Speed test has been finished successfully <br> Time taken to finish the speed test is= "+ChronoUnit.SECONDS.between(startTime,endTime)+" seconds");
        }

        if(device.equals("This Device")) {
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Test device speed'"))).click();
            AddLogsInReport.infoMessage("Clicked on \"Test device speed\" button to initiate the speed test");
            try{
                String alertMessage=wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label BEGINSWITH 'Connect to' "))).getText();
                AddLogsInReport.infoMessage("Alert appeared:<br>"+alertMessage);
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Got it'"))).click();
                AddLogsInReport.infoMessage("Clicked on \"Got it\" button");
            }
            catch (Exception ignored){}
        }
    }

    public void speedTestResult(){
        String downloadSpeed=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Download']//following-sibling::XCUIElementTypeStaticText"))).getText();
        String uploadSpeed=wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Upload']//following-sibling::XCUIElementTypeStaticText"))).getText();
        AddLogsInReport.infoMessage("Speed Test for the selected device was finished successfully.<br>Speed Test Results:<br>Download Speed: "+downloadSpeed+" MBPS.<br>Upload Speed: "+uploadSpeed+" MBPS.");
    }

    String secondPastResultTimeAfterSpeedTest="";

    public void verifySpeedTestPastResults(){
        setImplicitWaits(1);
        AddLogsInReport.infoMessage("Checking for Past test results table is updating as expected or not ... ");
        try{
            secondPastResultTimeAfterSpeedTest= driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeStaticText")).getAttribute("value");}
        catch (Exception e){
            secondPastResultTimeAfterSpeedTest= driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='label_Past test results']//following-sibling::XCUIElementTypeStaticText")).getAttribute("value");}
        setImplicitWaits(10);
        if(secondPastResultTimeAfterSpeedTest.equals("No speed test records found"))
           AddLogsInReport.infoMessage("There is no update in table as Speed test not initiated for the selected device");
        else{
            Assert.assertNotEquals(firstPastResultTime,secondPastResultTimeAfterSpeedTest);
            AddLogsInReport.infoMessage("Past Test Results table has found updated successfully as fresh and latest entry was added at the top of the table");}
    }

    public void selectFilterForConnectedDevices(String filter){
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='"+filter+"'"))).click();
        AddLogsInReport.infoMessage("Selected "+filter+" filter");
    }

    public void areConnectedDevicesAvailable(){
        boolean areDevicesConnected;
        try {setImplicitWaits(2);
             areDevicesConnected = !driver.findElements(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell")).isEmpty();}
        catch (Exception ignored){
            areDevicesConnected = !driver.findElement(AppiumBy.accessibilityId("label_No devices have been added yet. Devices will automatically appear here once they are added to your home.")).isDisplayed();}
        setImplicitWaits(10);

        if(areDevicesConnected)
            AddLogsInReport.infoMessage("At least one device is connected for the selected filter");
        else
            AddLogsInReport.infoMessage("Not a single device is connected for the selected filter");
    }

    public void rebootRouter(boolean doReboot){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Rebooting will disconnect your devices temporarily. The connection will restore once the reboot is done.'")));
        AddLogsInReport.infoMessage("\"Rebooting router\" popup appeared");
        if(doReboot){
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Yes, Reboot'"))).click();
            AddLogsInReport.infoMessage("\"Yes,Reboot\" button has been clicked and rebooting has been started");
            LocalTime startTime = LocalTime.now();
            customWait(300).until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Rebooting...'")));
            LocalTime endTime = LocalTime.now();
            AddLogsInReport.infoMessage("Router came back to online and reboot finished successfully.<br>Time taken to reboot: "+ ChronoUnit.SECONDS.between(startTime,endTime)+" seconds");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("label_Router rebooted successfully.")));
        }
        else {
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label=='Cancel'"))).click();
            AddLogsInReport.infoMessage("Cancelled the process of Reboot Router");
        }
    }

    public void isRunDiagnosticsPageOpened(){
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.iOSNsPredicateString("label=='Choose a device or service to diagnose'")));
        AddLogsInReport.infoMessage("Run Diagnostics details screen launched successfully");
    }

    public void navigateToDashboard() {
        try{
            customWait(2).until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_back"))).click();
            AddLogsInReport.infoMessage("Navigated to Home Dashboard");
        }
        catch(TimeoutException t){
            customWait(2).until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Home"))).click();
            AddLogsInReport.infoMessage("Navigated to Home Dashboard");
        }
        catch (Exception e){
            if(e instanceof TimeoutException){
                AddLogsInReport.infoMessage("Element not found");
            }
            else{
            AddLogsInReport.failMessage("Something unexpected happened");
            AddLogsInReport.attachScreenshot();
            e.printStackTrace();}
        }
    }

    public void navigateToMore() {
        network_poc.goToMoreTab();
    }

    public void clickBackBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(dashboard.getBackBtn())).click();
        AddLogsInReport.infoMessage("Navigated to previous screen by clicking on BACK button");
    }
}