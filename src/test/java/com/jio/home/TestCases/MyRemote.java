package com.jio.home.TestCases;

import com.aventstack.extentreports.Status;
import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.ModuleWiseWorkingMethods.MyRemoteMethods;
import com.jio.home.Retry.RetryAnalyzer;
import com.jio.home.Setup.BaseClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;

public class MyRemote extends BaseClass {

    @Test(invocationCount = 3,description = "remote1")
    public void r1(){
        AddLogsInReport.infoMessage("This is MyRemote class-tc1");
    }
    @Test(invocationCount = 3,description = "remote2")
    public void r2(){
        AddLogsInReport.infoMessage("This is MyRemote class-tc2");
    }
    @Test(invocationCount = 3,description = "remote3")
    public void r3(){
        AddLogsInReport.infoMessage("This is MyRemote class-tc3");
    }
/*
    MyRemoteMethods remote;

    @BeforeClass
    public void configureApp() {
        iOSFunction.killAppWithoutLogs();
        iOSFunction.launchAppWithoutLogs();
        remote = new MyRemoteMethods(driver);
    }

    @Test(priority = 1, enabled = true)
    public void Launch_JioHome_App() {
        remote.setstb();
        remote.closeAndLaunchApp();
        AddLogsInReport.infoMessage("JioHome app launched successfully");
    }

    @Test(priority = 2, enabled = true)
    public void Verify_whether_all_the_STBs_within_the_range_are_being_advertised_on_ADD_REMOTE_screen() throws InterruptedException {
        remote.setBluetooth("ON");
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
        remote.navigateToSTBScanPage();
        AddLogsInReport.infoMessage("At least one STB which is available within the proximity has been displayed successfully");
        remote.navigateToDashboardFromScanDevicesScreen();
    }

    @Test(priority = 3, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void To_verify_the_STB_Pairing_flow() {
        remote.navigateToSTBScanPage();
        AddLogsInReport.infoMessage("Navigated to STB devices screen");
        remote.pairSTB();
        AddLogsInReport.infoMessage("Paired to an STB successfully");
        AddLogsInReport.infoMessage("Remote page opened successfully");
    }

    @Test(priority = 4, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, enabled = true)
    public void To_verify_whether_STB_can_be_Renamed_while_Pairing() {
        if (remote.isRenamed && MyRemoteMethods.edit_stb_name != null) {
            AddLogsInReport.infoMessage("STB has been renamed to '" + MyRemoteMethods.edit_stb_name + "'");
            AddLogsInReport.infoMessage("STB has been renamed successfully while pairing");
        } else if (remote.isRenamed && MyRemoteMethods.edit_stb_name == null)
            AddLogsInReport.infoMessage("STB has not been renamed as it was already found in paired state ");
        else {
            AddLogsInReport.failMessage("STB has not been renamed since pairing process could not finish");
        }
    }

    @Test(priority = 5, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = false)
    public void Verify_whether_OK_button_and_LRDU_buttons_are_properly_working_on_STB_Dashboard() {
        remote.lrdu_buttons();
        AddLogsInReport.infoMessage("LRDU buttons functionality has been verified successfully");
    }

    @Test(priority = 6, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_Numpad_keys_are_properly_working_on_text_field_of_any_app_in_STB() {
        remote.setAndGetHotstarSearchBoxText();
        AddLogsInReport.infoMessage("NUMPAD keys functionality has been verified successfully");
    }

    @Test(priority = 7, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = false)
    public void Verify_whether_soft_remote_Keypad_is_working_properly_on_text_field_of_any_app_in_STB() {
//		keypad_verificaion();
        remote.jioSphere();
        AddLogsInReport.infoMessage("KEYPAD is working properly on STB");
    }

    @Test(priority = 8, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_JioGames_app_is_launchable_on_STB_from_soft_remote_Gamepad() {
        remote.gamepad_verify();
        AddLogsInReport.infoMessage("GAMEPAD connection with JioGames app has been verified");
    }

    @Test(priority = 9, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_volume_of_STB_can_be_controlled_from_soft_remote_volume_keys() throws InterruptedException, IOException {
        remote.pressVolumeKeyandVerifyVolume("DECREASE");
        remote.pressVolumeKeyandVerifyVolume("INCREASE");
        remote.pressVolumeKeyandVerifyVolume("MUTE");
        remote.pressVolumeKeyandVerifyVolume("UNMUTE");
        AddLogsInReport.infoMessage("Volume UP,Volume DOWN,Mute,Unmute are working properly");
    }

    @Test(priority = 10, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_Apps_selected_from_APPS_section_of_soft_remote_are_rendering_on_STB_properly_or_not() {
        remote.Apps();
        AddLogsInReport.infoMessage("APPS rendering functionality has been verified");
    }

    @Test(priority = 11, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = false)
    public void To_verify_the_functionality_of_Power_button() {
        remote.powerButn();
        AddLogsInReport.infoMessage("Power Button functionality has been verified");
    }

    @Test(priority = 12, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Connect_and_Disconnect_to_a_Paired_STB() {
        remote.navigateToDashboardFromRemoteScreen();
    }

    @Test(priority = 13, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_a_Paired_STB_can_be_Renamed() {
        remote.navigateToSTBScanPage();
        remote.rename();
        AddLogsInReport.infoMessage("A paired STB has been renamed successfully");
    }

    @Test(priority = 14, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, enabled = true)
    public void To_verify_the_STB_Unpair_flow() {
//		navigateToSTBScanPage();
        remote.unpairSTB();
        AddLogsInReport.infoMessage("STB has been unpaired successfully");
    }

    @Test(priority = 15, invocationCount = 1, dependsOnMethods = {"To_verify_the_STB_Pairing_flow"}, retryAnalyzer = RetryAnalyzer.class, enabled = false)
    public void Verify_whether_STB_can_be_Renamed_while_Pairing() {
        remote.closeAndLaunchApp();
        remote.navigateToSTBScanPage();
        remote.pairSTB();
        remote.navigateToDashboardFromRemoteScreen();
    }

    @Test(description = "Rajeev testcase", priority = 0, enabled = true)
    public void Launch_JioHome_App2() throws InterruptedException {
        remote.setstb();
        remote.closeAndLaunchApp();
        AddLogsInReport.infoMessage("JioHome app launched successfully");
    }

    @Test(priority = 1, enabled = true)
    public void Verify_whether_STB_remote_tile_is_displaying_as_per_UI_when_Bluetooth_of_Mobile_is_OFF() {
        remote.setBluetooth("OFF");
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
        remote.compareTwoElements(remote.captureSTBRemoteTile(), "BTOFFcase", "STBTile_BTOff");
        AddLogsInReport.infoMessage("Verified the STB Remote tile successfully in Bluetooth OFF case");
    }

    @Test(priority = 2, enabled = true)
    public void Verify_whether_STB_remote_tile_is_displaying_as_per_UI_when_Bluetooth_of_Mobile_is_ON_and_STB_not_paired() {
        remote.setBluetooth("ON");
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
        remote.compareTwoElements(remote.captureSTBRemoteTile(), "BTONcase", "STBTile_BTOnSTBNotPaired");
        AddLogsInReport.infoMessage("Verified the STB Remote tile successfully in Bluetooth ON and STB not paired case");
    }

    @Test(priority = 3, enabled = true)
    public void Verify_whether_app_displays_prompt_screen_to_turn_ON_bluetooth_if_Bluetooth_of_Device_is_set_in_OFF_state() {
        remote.setBluetooth("OFF");
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
        remote.verifyBTOFFwarning();
        AddLogsInReport.infoMessage("App has displayed the prompt screen properly when BT Remote is clicked while Bluetooth of mobile is OFF");
        remote.setBluetooth("ON");
        remote.navigateToDashboardFromScanDevicesScreen();
    }

    @Test(priority = 4, enabled = true)
    public void Verify_whether_all_the_STBs_within_the_range_are_being_advertised_on_ADD_REMOTE_screen_and_screen_is_properly_displayed() {
        remote.setBluetooth("ON");
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
        remote.navigateToSTBScanPage();
        AddLogsInReport.infoMessage("At least one STB which is available within the proximity has been displayed successfully");
        remote.navigateToDashboardFromScanDevicesScreen();
    }

    @Test(priority = 5, invocationCount = 1, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Connect_to_STB_and_check_Soft_Remote_Dashboard_UI() {
        remote.navigateToSTBScanPage();
        remote.pairSTB();
        AddLogsInReport.infoMessage("Remote page opened successfully");
        remote.HomeUIElementsUITest();
        remote.navigateToDashboardFromRemoteScreen();
        AddLogsInReport.infoMessage("Landed on JioHome dashboard");
    }

    @Test(priority = 6, enabled = true, dependsOnMethods = {"Connect_to_STB_and_check_Soft_Remote_Dashboard_UI"}, retryAnalyzer = RetryAnalyzer.class)
    public void Verify_whether_STB_remote_tile_is_displaying_as_per_UI_when_Bluetooth_of_Mobile_is_ON_and_STB_is_paired() {
        remote.setBluetooth("ON");
        remote.compareTwoElements(remote.captureSTBRemoteTile(), "BTONSTBPairedcase", "STBTile_BTOnSTBPaired");
        AddLogsInReport.infoMessage("Verified the STB Remote tile successfully in Bluetooth ON and STB Paired case");
//        navigateToSTBScanPage();
//        unpairSTB();
//        AddLogsInReport.infoMessage( "STB has been unpaired successfully");
    }

    @Test(priority = 1, enabled = true)
    public void Launch_JioHome_App3() {
        remote.setstb();
        remote.closeAndLaunchApp();
        AddLogsInReport.infoMessage("JioHome app launched successfully");
    }

    @Test(priority = 2, invocationCount = 20, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_soft_remote_Keypad_is_working_properly_on_text_field_of_any_app_in_STB2() {
        remote.navigateToSTBScanPage();
        remote.pairSTB();
        remote.jioSphere();
        AddLogsInReport.infoMessage("KEYPAD is working properly on STB");
        remote.navigateToDashboardFromRemoteScreen();
    }

    @Test(priority = 3, invocationCount = 20, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void Verify_whether_OK_button_and_LRDU_buttons_are_properly_working_on_STB_Dashboard2() {
        remote.setstb();
        remote.navigateToSTBScanPage();
        remote.pairSTB();
        remote.lrdu_buttons();
        AddLogsInReport.infoMessage("LRDU buttons functionality has been verified successfully");
        remote.navigateToDashboardFromRemoteScreen();
    }

    @Test(priority = 4, invocationCount = 100, retryAnalyzer = RetryAnalyzer.class, enabled = true)
    public void To_verify_the_functionality_of_Power_button2() {
        remote.navigateToSTBScanPage();
        remote.pairSTB();
        remote.powerButn();
        AddLogsInReport.infoMessage("Power Button functionality has been verified");
        remote.navigateToDashboardFromRemoteScreen();
    }

 */
}