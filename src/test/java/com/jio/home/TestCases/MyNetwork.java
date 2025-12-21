package com.jio.home.TestCases;

import com.jio.home.ModuleWiseWorkingMethods.MyNetworkMethods;
import com.jio.home.Retry.RetryAnalyzer;
import com.jio.home.Setup.BaseClass;
import com.jio.home.iOSSpecificMethods.iOSFeatures;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Random;

public class MyNetwork extends BaseClass {

    MyNetworkMethods network;

    @BeforeClass
    public void configureApp(){
        iOSFunction.killAppWithoutLogs();
        iOSFunction.launchAppWithoutLogs();
        network=new MyNetworkMethods(driver);
    }

    @Test(priority = 1, enabled = true ,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether user is able to navigate to Network Settings from Dashboard header section")
    public void openNetworkDetails() {
        network.navigateToMyNetwork("from header");
        network.navigateToDashboard();
    }

    @Test(priority = 2, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether user is able to navigate to Network Settings from More options")
    public void navigateToNetworkFromMoreOptions() {
        network.navigateToMyNetwork("from more");
        network.navigateToDashboard();
    }

    @Test(priority = 3, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether user is able to navigate to Network Settings from Bottom menu of dashboard")
    public void navigateToNetworkFromMoreBottomMenu() {
        network.navigateToMyNetwork("from bottom");
        network.navigateToDashboard();
    }

    @Test(priority = 4, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify the Details of router such as Serial Number, MAC Address, Firmware version, Name of router")
    public void verifyRouterDetails() {
        network.navigateToMyNetwork("from header");
        network.getRouterDetails();
        network.verifyRouterDetails("RARHGLKS0039983","54:3D:60:D7:2F:C7","ARCNJIO_JIDU6101_R2.0.19.5");
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 5, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether the status of JioRouter on dashboard and in details screen are same")
    public void verifyRouterStatusConsistency() {
        network.getNetworkConnectionStatus();
        network.navigateToMyNetwork("from header");
        network.hardWait(5);
        network.getNetworkConnectionStatusOnDetailsScreen();
        network.tallyNetworkStatuses();
        network.navigateToDashboard();
    }

    @Test(priority = 6, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Network security option can be enabled and disabled")
    public void toggleNetworkSecurity() {
        network.navigateToMyNetwork("from header");
        network.toggleNetworkSecurity();
        network.toggleNetworkSecurity();
        network.navigateToDashboard();
    }

    @Test(priority = 7, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Network security events can be viewed and set the filter based on 24hrs, 7days and 30 days")
    public void verifyNetworkSecurityEventsAndFilters() {
        network.navigateToMyNetwork("from header");
        network.navigateToNetworkSecurityDetailsPage();
        network.networkSecurityApplyFilter();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 8, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify the icons of WiFi, SpeedTest, Devices, Guest WiFi, Reboot and Run Diagnostics are displayed as expected")
    public void verifySectionIconsDisplayed() {
        network.navigateToMyNetwork("from header");
        network.compareIcons();
        network.navigateToDashboard();
    }

    @Test(priority = 9, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether WiFi SSID change flow can be cancelled")
    public void cancelEditWifiName() {
        network.navigateToMyNetwork("from header");
        network.navigateToWiFiDetailsPage();
        network.changeSSID(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 10, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether WiFi SSID can be edited successfully")
    public void editWifiName() {
        network.navigateToMyNetwork("from header");
        network.navigateToWiFiDetailsPage();
        network.editSSIDto="NEW SSID-"+new Random().nextInt(10);
        network.changeSSID(false);
        network.editSSIDto="AirFiber-JP-Restricted";
        network.changeSSID(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 11, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether WiFi password change flow can be cancelled")
    public void editWifiPassword_cancel() {
        network.navigateToMyNetwork("from header");
        network.navigateToWiFiDetailsPage();
        network.changePassword(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 12, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether WiFi password could not be changed and app shows an error: \"Password does not match \" if we enter two different passwords while changing the password")
    public void editWifiPassword_doNotMatchCase() {
        network.navigateToMyNetwork("from header");
        network.navigateToWiFiDetailsPage();
        network.newPwd="adcd@12345";
        network.confirmPwd="abcd@1234567";
        network.changePassword(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 13, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether WiFi password can be changed successfully")
    public void editWifiPassword() {
        network.navigateToMyNetwork("from header");
        network.navigateToWiFiDetailsPage();
        network.newPwd="adcd@12345";
        network.confirmPwd="adcd@12345";
        network.changePassword(false);
        network.newPwd="Jio@12345";
        network.confirmPwd="Jio@12345";
        network.changePassword(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 14, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Guest password change flow can be cancelled")
    public void applyGuestPassword_cancel() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.changeGuestPassword(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 15, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Guest password can be changed successfully")
    public void applyGuestPassword() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.editGPwdTo="Guest@12345"+new Random().nextInt(100);
        network.changeGuestPassword(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 16, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether the setting Expiry Time flow can be cancelled")
    public void applyGuestExpiryTime_cancel() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.setExpiryTime(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 17, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Expiry time can be applied successfully for Guest access")
    public void applyGuestExpiryTime() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.setExpiryTime(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 18, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether QR code is displayed successfully")
    public void verifyQrCodeDisplayed() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.shareQRCode(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 19, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether QR code is shareable")
    public void verifyQrCodeShareable() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.shareQRCode(false);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 20, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether a device can be chosen among available devices to run the speedtest")
    public void chooseDeviceForSpeedTest() {
        network.navigateToMyNetwork("from header");
        network.navigateToSpeedTestDetailsPage();
        network.chooseDeviceToRunSpeedTest(2);
        network.chooseDeviceToRunSpeedTest(1);
    }

    @Test(priority = 21, enabled = true,retryAnalyzer = RetryAnalyzer.class, dependsOnMethods = "chooseDeviceForSpeedTest", description = "Verify whether Speed test can be initiated successfully on JIO ROUTER")
    public void initiateSpeedTestOnRouter() {
        network.startSpeedTest("Jio Router");
    }

    @Test(priority = 22, enabled = true,retryAnalyzer = RetryAnalyzer.class, dependsOnMethods = "initiateSpeedTestOnRouter", description = "Verify whether Speed test of JIO ROUTER has displayed the results as expected")
    public void verifySpeedTestResultsForRouter() {
        network.speedTestResult();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 23, enabled = true,retryAnalyzer = RetryAnalyzer.class, dependsOnMethods = "verifySpeedTestResultsForRouter", description = "Verify whether Past test results table is getting updated properly for JIO ROUTER speed test")
    public void verifyPastResultsUpdatedForRouter() {
        network.navigateToMyNetwork("from header");
        network.navigateToSpeedTestDetailsPage();
        network.verifySpeedTestPastResults();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 24, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Speed test can be initiated successfully on THIS DEVICE")
    public void initiateSpeedTestOnThisDevice() {
        network.navigateToMyNetwork("from header");
        network.navigateToSpeedTestDetailsPage();
        network.chooseDeviceToRunSpeedTest(4);
        network.startSpeedTest("This Device");
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 25, enabled = false, description = "Verify whether Speed test of THIS DEVICE has displayed the results as expected")
    public void verifySpeedTestResultsForThisDevice() {
        // TODO:
    }

    @Test(priority = 26, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Past test results table is getting updated properly for THIS DEVICE speed test")
    public void verifyPastResultsUpdatedForThisDevice() {
        network.navigateToMyNetwork("from header");
        network.navigateToSpeedTestDetailsPage();
        network.chooseDeviceToRunSpeedTest(2);
        network.verifySpeedTestPastResults();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 27, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Connected devices are displaying based on ALL/OFFLINE/ONLINE filters")
    public void verifyConnectedDevicesFilters() {
        network.navigateToMyNetwork("from header");
        network.navigateToDevicesDetailsPage();
        network.selectFilterForConnectedDevices("Online");
        network.areConnectedDevicesAvailable();
        network.selectFilterForConnectedDevices("Offline");
        network.areConnectedDevicesAvailable();
        network.selectFilterForConnectedDevices("All     ");
        network.areConnectedDevicesAvailable();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 28, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether Guest Wifi details are opened upon clicking Guest WiFi")
    public void openGuestWifiDetails() {
        network.navigateToMyNetwork("from header");
        network.navigateToGuestWiFiDetailsPage();
        network.shareQRCode(true);
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 29, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether REBOOT of Router flow cancellation is working properly")
    public void verifyRebootFunctionality_cancel() {
        network.navigateToMyNetwork("from header");
        network.navigateToRebootDetailsPage();
        network.rebootRouter(false);
        network.navigateToDashboard();
    }

    @Test(priority = 30, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether RUN DIAGNOSTICS functionality is launched properly on selecting it")
    public void verifyRunDiagnosticsLaunched() {
        network.navigateToMyNetwork("from header");
        network.navigateToRunDiagnosticsDetailsPage();
        network.isRunDiagnosticsPageOpened();
        network.clickBackBtn();
        network.navigateToDashboard();
    }

    @Test(priority = 31, enabled = true,retryAnalyzer = RetryAnalyzer.class, description = "Verify whether REBOOT functionality is working properly")
    public void verifyRebootFunctionality() {
        network.navigateToMyNetwork("from header");
        network.navigateToRebootDetailsPage();
        network.rebootRouter(true);
        network.navigateToDashboard();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if(result.getStatus()==ITestResult.FAILURE){
            iOSFeatures.killApp();
            iOSFeatures.launchApp();
        }
    }
}
