package com.jio.home.ModuleWiseWorkingMethods;

import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.PageObjectClasses.ParentalControlsPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.iOSSpecificMethods.LocatingStrategies;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Random;

public class ParentalControlMethods {

    IOSDriver driver;
    FluentWait<IOSDriver> wait;
    LocatingStrategies locate;
    DashboardPOC dashboard;
    ParentalControlsPOC pc_poc;
    AppiumUtils utils;

    public ParentalControlMethods(IOSDriver driver) {
        this.driver = driver;
        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))        // Total wait time
                .pollingEvery(Duration.ofMillis(1));
        locate = new LocatingStrategies(driver);
        dashboard = new DashboardPOC(driver);
        pc_poc = new ParentalControlsPOC(driver);
        utils = new AppiumUtils(driver);
    }

    String[] dob = {"10", "August", "2020"};
    String[] avatars = {"male", "female"};
    String[] profileTypes = {"kid", "teen", "adult"};
    String[] connectedDevices = {"MacBookPro", "MacBookAir", "realme-X7-Max"};
    String editedMemberName = "EditedName";
    String[] pauseInternetDuration = {"20", "30"};
    String newScheduleName = "TestSchedule1";
    String editedScheduleName = "TestSchedule1_renamed";
    String[] startTimeDuration = {"9", "40", "AM"};
    String[] endTimeDuration = {"10", "50", "PM"};
    String[] weekdays = {"S", "M", "T", "W", "T", "F", "S"};


    public void launch_parental_controls_from_dashboard() {
        locate.click_on_element_using_accessibility_Id(dashboard.getParentalControl());
    }

    public void selectProfileType(String profileType) {
        switch (profileType.toLowerCase()) {
            case "kid":
                locate.click_on_element_using_accessibility_Id(pc_poc.getKidRadioBtn());
                break;
            case "teen":
                locate.click_on_element_using_accessibility_Id(pc_poc.getTeenRadioBtn());
                break;
            case "adult":
                locate.click_on_element_using_accessibility_Id(pc_poc.getAdultRadioBtn());
                break;
            default:
                System.out.println("Invalid profile type specified.");
        }
    }

    public void selectAvatar(String gender) {
        if (gender.equalsIgnoreCase("male"))
            locate.click_on_element_using_predicateString(pc_poc.getMaleAvatar());
        else if (gender.equalsIgnoreCase("female"))
            locate.click_on_element_using_predicateString(pc_poc.getFemaleAvatar());
        else
            System.out.println("Invalid gender specified");
    }

    public void select_devices_to_assign(String name) {
        utils.setImplicitWait(0);
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeButton")).click();
        System.out.println("Selected "+locate.get_text_of_element_using_xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeStaticText"));
        utils.setImplicitWait(10);
//        locate.click_on_element_using_XPATH(pc_poc.getDeviceCheckboxXpath(name));
    }

    public String isMemberVisible(String name) {
        try {
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getParentalControlTitle());
            //scroll until the member name is visible
            return locate.get_text_of_element_using_predicate_String(pc_poc.getMemberName(name));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String create_a_new_member_group(String memberName, boolean assignDevices) {
        try {
            locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
            utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
            locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
            locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), memberName);
            locate.click_on_element_using_predicateString(pc_poc.getDayPlaceholder());
            locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), dob[1]);
            locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), dob[2]);
            locate.sendkeys_to_element_using_xpath(pc_poc.getDayPicker(), dob[0]);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            locate.click_on_element_using_accessibility_Id(pc_poc.getAccessProfileExpand());
            selectProfileType(profileTypes[1]);
            selectAvatar(avatars[0]);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            try{
                if(driver.findElement(AppiumBy.accessibilityId("label_Unable to proceed")).isDisplayed()){
                    locate.click_on_element_using_accessibility_Id("label_Ok");
                    memberName=memberName+new Random().nextInt(10);
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).clear();
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).sendKeys(memberName);
                    driver.findElement(AppiumBy.iOSNsPredicateString("label BEGINSWITH 'Enter family member details'")).click();
                    locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
                }
            }catch (Exception ignored){}
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getAssign_label());
            locate.wait_for_element_to_become_invisible_using_accessibility_id(pc_poc.getToast_memberAddedSuccessfully());
            if (assignDevices) {
                select_devices_to_assign(connectedDevices[2]);
                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label == 'Add more members'")));
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label == 'Done'"))).click();
//                locate.wait_for_element_to_be_clickable_using_accessibility_id(pc_poc.getSaveBtnPrimaryMedium());
//                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecMedium());
            } else
                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecLarge());
            Assert.assertEquals(isMemberVisible(memberName).toString(), memberName);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return memberName;
    }

    public void checkForDuplicateNamePopup(String memberName){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), memberName);
        locate.click_on_element_using_predicateString(pc_poc.getDayPlaceholder());
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), dob[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), dob[2]);
        locate.sendkeys_to_element_using_xpath(pc_poc.getDayPicker(), dob[0]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.click_on_element_using_accessibility_Id(pc_poc.getAccessProfileExpand());
        selectProfileType(profileTypes[1]);
        selectAvatar(avatars[0]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='This username already exists. Please enter a different one.'")).getAttribute("label");
        System.out.println(s);
        driver.findElement(AppiumBy.iOSNsPredicateString("label=='Ok'")).click();
        clickBackButton(1);
    }

    public void checkForMemberNameLimit(){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), "ab");
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='Username must be greater than 2 characters'")).getAttribute("label");
        System.out.println(s);
        clickBackButton(1);
    }

    public void checkForSpecialChar(){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), "☺️✌️🙈❤️🤣");
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='Enter Value, Name'")).getAttribute("value");
        System.out.println(s);
        Assert.assertNotEquals(s,"☺️✌️🙈❤️🤣");
        clickBackButton(1);
    }

    public void createGroupMultipleTimes(int times){
        for(int i=1;i<=times;i++) {
            launch_parental_controls_from_dashboard();
            create_a_new_member_group("GroupName"+new Random().nextInt(1000),false);
            clickBackButton(1);}
    }

    public void open_member_details(String name) {
        try {
            //scroll until the member name is visible
            locate.click_on_element_using_predicateString(pc_poc.getMemberName(name));
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getMemberDetails_label());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String edit_member_name(boolean cancel) {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getEditMemberName_label());
        if (cancel)
            locate.click_on_element_using_accessibility_Id(pc_poc.getBtnTerMedium());
        else {
            locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
            locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedMemberName);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            try{
                if(driver.findElement(AppiumBy.accessibilityId("label_Unable to proceed")).isDisplayed())
                {
                    locate.click_on_element_using_accessibility_Id("label_Ok");
                    locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
                    locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
                    editedMemberName=editedMemberName+new Random().nextInt(100);
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).clear();
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).sendKeys(editedMemberName);
                    locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
                }
            }catch (Exception ignored){}
            String editedName = locate.get_text_of_element_using_xpath(pc_poc.getMemberName());
            Assert.assertEquals(editedName, editedMemberName);
        }
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getMemberDetails_label());
        return editedMemberName;
    }

    public void change_profile_type_from_members_details_page(String profile, boolean cancelProcess) {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        locate.click_on_element_using_accessibility_Id(pc_poc.getProfileOption());
        if (cancelProcess)
            locate.click_on_element_using_accessibility_Id(pc_poc.getCloseBtn());
        else {
            switch (profile.toLowerCase()) {
                case "kid":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getKidProfileType());
                    break;
                case "teen":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getTeenProfileType());
                    break;
                case "adult":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getAdultProfileType());
                    break;
                default:
                    System.out.println("Invalid profile type specified.");
            }
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getProfileChangeToast());
            String type = locate.get_text_of_element_using_xpath(pc_poc.getProfileTypeOnMemberPage());
            Assert.assertTrue(type.toLowerCase().contains(profile.toLowerCase()));
        }
    }

    public void view_restricted_categories() {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        locate.click_on_element_using_accessibility_Id(pc_poc.getRestrictedCategoriesOption());
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.click_on_element_using_accessibility_Id(pc_poc.getBackBtn());
    }

    public void deleteProfile() {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        locate.click_on_element_using_accessibility_Id(pc_poc.getRemoveMemberOption());
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getToast_memberDeleteSuccessfully());
    }

    public void renameClient() {
        locate.click_on_element_using_XPATH(pc_poc.getClientOptionsXpath("Apple iPhone"));
        locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
        locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
        locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), "New Device name");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        utils.swipeUpUntilElementFound(driver.findElement(AppiumBy.accessibilityId("label_New Device name")));
    }

    public String renameClientFromDetailsScreen(String curDeviceName, String editedDeviceName) {
        locate.click_on_element_using_XPATH(pc_poc.getClientName(curDeviceName));
        String lastSeen=locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@label=\""+curDeviceName+"\"]//following-sibling::XCUIElementTypeStaticText");
        if(lastSeen.contains("ago")){
            System.out.println("Device is offline.So it cannot be renamed");
            return curDeviceName;
        }
        else{
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
        locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedDeviceName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        String deviceName = locate.get_text_of_element_using_xpath(pc_poc.getClientName(editedDeviceName));
        Assert.assertEquals(deviceName, editedDeviceName);
        return editedDeviceName;
        }
    }

    public void clickMoreDeviceOptions(String deviceName) {
        utils.swipeUpUntilElementFoundUsingPredicateString("value=='All devices'");
        utils.swipeUp();
        swipeUntilConnectedDeviceIsVisibleOnTheScreen(deviceName);
        locate.click_on_element_using_XPATH(pc_poc.getMoreOptions(deviceName));
    }

    public void swipeUntilConnectedDeviceIsVisibleOnTheScreen(String deviceName) {
        utils.swipeUpUntilElementFoundUsingPredicateString("value == '" + deviceName + "'");
    }

    public void openDeviceDetails(String deviceName) {
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@label='" + deviceName + "']");
    }

    public void tallyDeviceDetails(String curDeviceName){
        String[] sa={"Connected to","Connectivity","Band","MAC Address","IPv4 Address","IPv6 Address"};
        String lastSeen=locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@label=\""+curDeviceName+"\"]//following-sibling::XCUIElementTypeStaticText");
        System.out.println("LAST SEEN="+lastSeen);
        String ell;
        utils.setImplicitWait(0);
        for(String s:sa) {
            try{
            ell = driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='" + s + "']//preceding-sibling::XCUIElementTypeStaticText")).getAttribute("value");
            System.out.println(s+"-->"+ell);}
            catch (Exception ignored){}
        }
        utils.setImplicitWait(10);
    }

    public void renameFromMoreOptions(String editedName) {
        //Rename Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
        locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
        locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
    }

    public void blockOrUnblockInternetFromMoreOptions() {
        //Block or Unblock Internet
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
    }

    public void verifyBlockInternetToast() {
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value BEGINSWITH 'Internet access has been blocked'")).isDisplayed())
            System.out.println("INTERNET BLOCKED SUCCESSFULLY");
        else
            System.out.println("NOT EXPECTED");
    }

    public void verifyUnblockInternetToast() {
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value BEGINSWITH 'Internet access has been restored'")).isDisplayed())
            System.out.println("INTERNET UNBLOCKED SUCCESSFULLY");
        else
            System.out.println("NOT EXPECTED");
    }

    public void assignDeviceFromDeviceDetailsPage(String grpName) {
        //Assign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value=\"" + grpName + "\"]//following-sibling::XCUIElementTypeOther");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'The device has been assigned successfully.'")).isDisplayed()) {
            locate.wait_for_element_to_become_invisible_using_ios_predicateString("value == 'The device has been assigned successfully.'");
            System.out.println("DEVICE ASSIGNED SUCCESSFULLY");
        } else
            System.out.println("NOT EXPECTED");
    }

    public void unassignDeviceFromDeviceDetailsPage(String deviceName) {
        //Unassign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecMedium());
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationPopup(deviceName));
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'The device has been unassigned.'")).isDisplayed())
            System.out.println("DEVICE UNASSIGNED SUCCESSFULLY");
        else
            System.out.println("NOT EXPECTED");
    }

    public void assignDeviceFromMoreOptions(String grpName) {
        //Assign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getAssign_option());
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value=\"" + grpName + "\"]//following-sibling::XCUIElementTypeOther");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
    }

    public void unassignDeviceFromMoreOptions(String deviceName) {
        //Unassign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getUnassign_option());
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationPopup(deviceName));
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationToast());
        locate.wait_for_element_to_become_invisible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationToast());
    }

    public void clickBackButton(int times) {
        for(int i=1;i<=times;i++)
            locate.click_on_element_using_accessibility_Id(pc_poc.getBackBtn());
    }

    public void pauseInternetFromMemberDetailsPage(boolean quitProcess) {
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
        if (quitProcess)
            locate.click_on_element_using_accessibility_Id(pc_poc.getBtnTerMedium());
        else {
            locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), pauseInternetDuration[0]);
            locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), pauseInternetDuration[1]);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'Internet access has been paused.'")).isDisplayed())
                System.out.println("INTERNET PAUSED SUCCESSFULLY");
            else
                System.out.println("NOT EXPECTED");
        }
    }

    public void unpauseInternetFromMemberDetailsPage() {
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'Internet access has been resumed.'")).isDisplayed())
            System.out.println("INTERNET UNPAUSED SUCCESSFULLY");
        else
            System.out.println("NOT EXPECTED");
    }

    public void blockInternet_createSchedule_FromDetailsScreen() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("add icon"));
        locate.sendkeys_to_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Name"), newScheduleName);
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Sleep time"));
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot added'");
        clickBackButton(1);
    }

    public void editSchedule() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        WebElement e1 = driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@value='" + newScheduleName + "']//parent::XCUIElementTypeCell"));
        e1.findElement(AppiumBy.xpath("//XCUIElementTypeButton")).click();
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Edit"));
        locate.clear_editText_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Name"));
        locate.sendkeys_to_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Name"), editedScheduleName);
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Custom"));
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value='End time']//preceding-sibling::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeButton");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), endTimeDuration[0]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), endTimeDuration[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), endTimeDuration[2]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value='Start time']//preceding-sibling::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeButton");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), startTimeDuration[0]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), startTimeDuration[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), startTimeDuration[2]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[3]));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[4]));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[5]));
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot updated'");
        clickBackButton(1);
    }

    public void blockOrUnblockApps(String action,int count){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Apps"));
        utils.setImplicitWait(2);
        for(int i=1;i<=count;i++){
            try{
            System.out.println(driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeStaticText[3]")).getText()+" GONNA BE "+action);
            driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeOther[@label='Toggle Switch']")).click();
            driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been "+action+"ed.'")).isDisplayed();
            System.out.println("BEEN "+action+"ed");
            }
            catch (Exception e){if(e instanceof NoSuchElementException){
                utils.swipeUp();
                System.out.println(driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeStaticText[3]")).getText()+" GONNA BE "+action);
                driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeOther[@label='Toggle Switch']")).click();
                driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been "+action+"ed.'")).isDisplayed();
                System.out.println("BEEN "+action+"ed");
            }
                utils.setImplicitWait(10);
            }
        }
    }

    public void blockWebsites(String[] urls){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Website"));
        utils.setImplicitWait(2);
        for (String url : urls) {
            try{
                driver.findElement(AppiumBy.accessibilityId("InputText_0")).sendKeys(url);
                locate.click_on_element_using_predicateString("label=='Block'");
                driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been blocked.'")).isDisplayed();
                driver.findElement(AppiumBy.iOSNsPredicateString("label == '" + url + "'")).isDisplayed();}
            catch (Exception ignored){}
        }
        utils.setImplicitWait(10);
    }

    public void unblockWebsites(String[] urls){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Website"));
        utils.setImplicitWait(2);
        for (String url : urls) {
            try{
            driver.findElement(AppiumBy.iOSNsPredicateString("label == '" + url.replace("https://","") + "'")).isDisplayed();
            driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+url.replace("https://","") +"']//following-sibling::XCUIElementTypeImage")).click();
            driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been unblocked.'")).isDisplayed();}
            catch (Exception e){e.printStackTrace();}
        }
        utils.setImplicitWait(10);
    }


    public void deleteSchedule() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        WebElement e1 = driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@value='" + editedScheduleName + "']//parent::XCUIElementTypeCell"));
        e1.findElement(AppiumBy.xpath("//XCUIElementTypeButton")).click();
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Delete"));
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecLarge());
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot deleted'");
        clickBackButton(1);
        String s = locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@value='Block Internet']//following::XCUIElementTypeStaticText");
        System.out.println(s);
    }

    public void firstTimeSetup() {
        try {
            locate.wait_for_element_to_become_visible_using_ios_predicateString("value=='Set up Parental Control!'");
            locate.click_on_element_using_predicateString("name=='Next'");
        } catch (Exception ignored) {
        }
    }
}