package com.jio.home.TestCases;

import com.jio.home.ModuleWiseWorkingMethods.ParentalControlMethods;
import com.jio.home.Retry.RetryAnalyzer;
import com.jio.home.Setup.BaseClass;
import com.jio.home.iOSSpecificMethods.iOSFeatures;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ParentalControl extends BaseClass {

    ParentalControlMethods Parental;

    @BeforeClass
    public void configureApp(){
        iOSFunction.killAppWithoutLogs();
        iOSFunction.launchAppWithoutLogs();
        Parental=new ParentalControlMethods(driver);
    }

    String newMemberName="Group 1";
    String newMemberName_withDevicesAssigned_firstTime="Group 2";
    String newMemberName_withDevicesAssigned="EditedName";
    String newProfileType="kid";
    String device_toBlockInternet1="Linux";
    String device_toBlockInternet2="OPPO-A92";
    String device_toRename="OpenWrt";
    String device_toAssign=device_toBlockInternet2;
    String editedNameofDevice="Edited Name of Device";
    String editedNameofDevice2="Edited name again";

    @Test(priority=1,enabled = true, retryAnalyzer = RetryAnalyzer.class, description="Create user profile without Assigning the devices")
    public void testcase_01() {
        Parental.launch_parental_controls_from_dashboard();
        Parental.firstTimeSetup();
        newMemberName=Parental.create_a_new_member_group(newMemberName,false);
        Parental.clickBackButton(1);
    }

    @Test(priority=2,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Create user profile by selecting a profile type and Assigning the devices to the group")
    public void testcase_02(){
        Parental.launch_parental_controls_from_dashboard();
        newMemberName_withDevicesAssigned_firstTime=Parental.create_a_new_member_group(newMemberName_withDevicesAssigned_firstTime,true);
        Parental.clickBackButton(1);
    }

    @Test(priority=3,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether editing member name process can be cancelled")
    public void testcase_03(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details(newMemberName_withDevicesAssigned_firstTime);
        Parental.edit_member_name(true);
        Parental.clickBackButton(2);
    }

    @Test(priority=4,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether name of the member group can be edited successfully")
    public void testcase_04(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details(newMemberName_withDevicesAssigned_firstTime);
        newMemberName_withDevicesAssigned=Parental.edit_member_name(false);
        Parental.clickBackButton(2);
    }

    @Test(priority=5,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether changing profile type process can be cancelled")
    public void testcase_05(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details(newMemberName_withDevicesAssigned);
        Parental.change_profile_type_from_members_details_page(newProfileType,true);
        Parental.clickBackButton(2);
    }

    @Test(priority=6,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether profile type of any member group can be changed successfully")
    public void testcase_06(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details(newMemberName_withDevicesAssigned);
        Parental.change_profile_type_from_members_details_page(newProfileType,false);
        Parental.clickBackButton(2);
    }

    @Test(priority=7,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether Restricted categories are displayed in the app as per the profile type")
    public void testcase_07(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details(newMemberName_withDevicesAssigned);
        Parental.view_restricted_categories();
        Parental.clickBackButton(1);
    }

    @Test(priority=8,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether BLOCK INTERNET is working properly at device level from device specific options present in All devices section")
    public void testcase_08(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.clickMoreDeviceOptions(device_toBlockInternet1);
        Parental.blockOrUnblockInternetFromMoreOptions();
        Parental.verifyBlockInternetToast();
        Parental.clickBackButton(1);
    }

    @Test(priority=9,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether UNBLOCK INTERNET is working properly at device level from device specific options present in All devices section")
    public void testcase_09(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.clickMoreDeviceOptions(device_toBlockInternet1);
        Parental.blockOrUnblockInternetFromMoreOptions();
        Parental.verifyUnblockInternetToast();
        Parental.clickBackButton(1);
    }

    @Test(priority=10,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether BLOCK INTERNET is working properly at device level from device's details screen")
    public void testcase_10(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.swipeUntilConnectedDeviceIsVisibleOnTheScreen(device_toBlockInternet2);
        Parental.openDeviceDetails(device_toBlockInternet2);
        Parental.blockOrUnblockInternetFromMoreOptions();
        Parental.clickBackButton(2);
    }

    @Test(priority=11,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether UNBLOCK INTERNET is working properly at device level from device's details screen")
    public void testcase_11(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.swipeUntilConnectedDeviceIsVisibleOnTheScreen(device_toBlockInternet2);
        Parental.openDeviceDetails(device_toBlockInternet2);
        Parental.blockOrUnblockInternetFromMoreOptions();
        Parental.clickBackButton(2);
    }

    @Test(priority=12,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether RENAME DEVICE is working properly at device level from device specific options present in All devices section")
    public void testcase_12(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.clickMoreDeviceOptions(device_toRename);
        Parental.renameFromMoreOptions(editedNameofDevice);
        Parental.clickBackButton(1);
    }

    @Test(priority=13,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether RENAME DEVICE is working properly at device level from device's details screen")
    public void testcase_13(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.swipeUntilConnectedDeviceIsVisibleOnTheScreen(editedNameofDevice);
        editedNameofDevice2=Parental.renameClientFromDetailsScreen(editedNameofDevice,editedNameofDevice2);
        Parental.clickBackButton(2);
    }

    @Test(priority=14,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether ASSIGN DEVICE is working properly at device level from device specific options present in All devices section")
    public void testcase_14(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.clickMoreDeviceOptions(editedNameofDevice2);
        Parental.assignDeviceFromMoreOptions(newMemberName);
        Parental.clickBackButton(1);
    }

    @Test(priority=15,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether UNASSIGN DEVICE is working properly at device level from device specific options present in All devices section")
    public void testcase_15(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.clickMoreDeviceOptions(editedNameofDevice2);
        Parental.unassignDeviceFromMoreOptions(editedNameofDevice2);
        Parental.clickBackButton(1);
    }

    @Test(priority=16,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether ASSIGN DEVICE is working properly at device level from device's details screen")
    public void testcase_16(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.swipeUntilConnectedDeviceIsVisibleOnTheScreen(device_toAssign);
        Parental.openDeviceDetails(device_toAssign);
        Parental.assignDeviceFromDeviceDetailsPage(newMemberName);
    }

    @Test(priority=17,enabled = true,retryAnalyzer = RetryAnalyzer.class,dependsOnMethods = "testcase_16",description="Verify whether UNASSIGN DEVICE is working properly at device level from device's details screen")
    public void testcase_17(){
        Parental.unassignDeviceFromDeviceDetailsPage(device_toAssign);
        Parental.clickBackButton(2);
    }

    @Test(priority=18,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether PAUSE INTERNET process can be closed")
    public void testcase_20(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.pauseInternetFromMemberDetailsPage(true);
    }

    @Test(priority=19,enabled = true,description="Verify whether PAUSE INTERNET is working properly if enabled from Member details screen")
    public void testcase_19(){
        Parental.pauseInternetFromMemberDetailsPage(false);
    }

    @Test(priority=20,enabled = true,dependsOnMethods = "testcase_19",description="Verify whether UNPAUSE INTERNET is working properly if done from Member details screen")
    public void testcase_21(){
        Parental.unpauseInternetFromMemberDetailsPage();
        Parental.clickBackButton(2);
    }

    @Test(priority=21,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether a new Schedule can be created from BLOCK INTERNET section")
    public void testcase_22(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.blockInternet_createSchedule_FromDetailsScreen();
    }

    @Test(priority=22,enabled = true,dependsOnMethods = "testcase_22", description="Verify whether schedule can be edited by changing the name/duration/start time/end time/days")
    public void testcase_23(){
         Parental.editSchedule();
    }

    @Test(priority=23,enabled = true,dependsOnMethods = "testcase_23", description="Verify whether BLOCK INTERNET can be disabled")
    public void testcase_24(){
        Parental.deleteSchedule();
    }

    @Test(priority=24,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether APPS can be blocked from BLOCK CONTENT")
    public void testcase_25(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.blockOrUnblockApps("block",10);
        Parental.clickBackButton(3);
    }

    @Test(priority=25,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether WEBSITES can be blocked from BLOCK CONTENT")
    public void testcase_26(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.blockWebsites(new String[]{"https://jio.com", "https://instagram.com", "https://facebook.com"});
        Parental.clickBackButton(3);
    }

    @Test(priority=26,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether APPS can be unblocked from BLOCK CONTENT section")
    public void testcase_27(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.blockOrUnblockApps("unblock",10);
        Parental.clickBackButton(3);
    }

    @Test(priority=27,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether WEBSITES can be unblocked from BLOCK CONTENT section")
    public void testcase_28(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.open_member_details("EditedName");
        Parental.unblockWebsites(new String[]{"https://jio.com", "https://instagram.com", "https://facebook.com"});
        Parental.clickBackButton(3);
    }

    @Test(priority=28,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether all the details of a connected device are properly displayed")
    public void testcase_29(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.swipeUntilConnectedDeviceIsVisibleOnTheScreen(editedNameofDevice);
        Parental.openDeviceDetails(editedNameofDevice);
        Parental.tallyDeviceDetails(editedNameofDevice);
        Parental.clickBackButton(2);
    }

    @Test(priority=29,enabled = false,retryAnalyzer = RetryAnalyzer.class,description="Verify whether app allows not more than 20 user groups")
    public void testcase_30(){
        //TODO:
        // Parental.createGroupMultipleTimes(20);
    }

    @Test(priority=30,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify that member name should be saved only if more than 2 characters are present")
    public void testcase_31(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.checkForMemberNameLimit();
        Parental.clickBackButton(1);
    }

    @Test(priority=31,enabled = true,retryAnalyzer = RetryAnalyzer.class,dependsOnMethods = "testcase_01", description="Verify whether app does not allow if a member with duplicate names")
    public void testcase_32(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.checkForDuplicateNamePopup(newMemberName);
        Parental.clickBackButton(1);
    }

    @Test(priority=32,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether special characters are restricted in member name")
    public void testcase_34(){
        Parental.launch_parental_controls_from_dashboard();
        Parental.checkForSpecialChar();
        Parental.clickBackButton(1);
    }

    @Test(priority=33,enabled = true,retryAnalyzer = RetryAnalyzer.class,description="Verify whether Profile can be deleted from the Member Details page")
    public void testcase_18(){
        Parental.launch_parental_controls_from_dashboard();
        String[] members={"EditedName"};
        for(String s:members) {
            Parental.open_member_details(s);
            Parental.deleteProfile();
        }
        Parental.clickBackButton(1);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if(result.getStatus()==ITestResult.FAILURE){
            iOSFeatures.killApp();
            iOSFeatures.launchApp();
        }
    }
}