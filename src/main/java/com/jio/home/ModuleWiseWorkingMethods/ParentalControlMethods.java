package com.jio.home.ModuleWiseWorkingMethods;

import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.PageObjectClasses.DashboardPOC;
import com.jio.home.PageObjectClasses.ParentalControlsPOC;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.iOSSpecificMethods.LocatingStrategies;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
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
        locate.preLoadImage("shimmer");
    }

    String[] dob = {"10", "August", "2020"};
    String[] avatars = {"male", "female"};
    String[] profileTypes = {"kid", "teen", "adult"};
    String[] connectedDevices = {"MacBookPro", "MacBookAir", "realme-X7-Max"};
    String editedMemberName = "EditedName";
    String[] pauseInternetDuration = {"20", "30"};
    String newScheduleName = "Testschedule";
    String editedScheduleName = "Testschedule1_Renamed";
    String[] startTimeDuration = {"9", "40", "AM"};
    String[] endTimeDuration = {"10", "50", "PM"};
    String[] weekdays = {"S", "M", "T", "W", "T", "F", "S"};


    public void launch_parental_controls_from_dashboard() {
        locate.click_on_element_using_accessibility_Id(dashboard.getParentalControl());
        locate.waitForInvisibilityOfShimmerOfPC();
        AddLogsInReport.infoMessage("Clicked on Parental Control section on dashboard");
    }

    public void selectProfileType(String profileType) {
        switch (profileType.toLowerCase()) {
            case "kid":
                locate.click_on_element_using_accessibility_Id(pc_poc.getKidRadioBtn());
                AddLogsInReport.infoMessage("Selected Profile type: KID");
                break;
            case "teen":
                locate.click_on_element_using_accessibility_Id(pc_poc.getTeenRadioBtn());
                AddLogsInReport.infoMessage("Selected Profile type: TEEN");
                break;
            case "adult":
                locate.click_on_element_using_accessibility_Id(pc_poc.getAdultRadioBtn());
                AddLogsInReport.infoMessage("Selected Profile type: ADULT");
                break;
            default:
                System.out.println("Invalid profile type specified.");
        }
    }

    public void selectAvatar(String gender) {
        if (gender.equalsIgnoreCase("male")){
            locate.click_on_element_using_predicateString(pc_poc.getMaleAvatar());
            AddLogsInReport.infoMessage("Selected Avatar: MALE");
        }
        else if (gender.equalsIgnoreCase("female")){
            locate.click_on_element_using_predicateString(pc_poc.getFemaleAvatar());
            AddLogsInReport.infoMessage("Selected Avatar: FEMALE");
        }
        else{
            System.out.println("Invalid gender specified");
            AddLogsInReport.infoMessage("Selected Avatar: INVALID");
        }
    }

    public void select_devices_to_assign(String name) {
        utils.setImplicitWait(0);
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeButton")).click();
        AddLogsInReport.infoMessage("Selected Device to assign to the member is :"+locate.get_text_of_element_using_xpath("//XCUIElementTypeTable//XCUIElementTypeCell[1]//XCUIElementTypeStaticText"));
        utils.setImplicitWait(10);
//        locate.click_on_element_using_XPATH(pc_poc.getDeviceCheckboxXpath(name));
    }

    public String isMemberVisible(String name) {
        try {
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getParentalControlTitle());
            //scroll until the member name is visible
            String s= locate.get_text_of_element_using_predicate_String(pc_poc.getMemberName(name));
            AddLogsInReport.infoMessage(name+" is visible among the list of available member groups");
            return  s;
        } catch (Exception e) {
            e.printStackTrace();
            AddLogsInReport.failMessage(name+" is not visible among the list of available member groups");
            AddLogsInReport.attachScreenshot();
            return "";
        }
    }

    public String create_a_new_member_group(String memberName, boolean assignDevices) {
        try {
            locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
            AddLogsInReport.infoMessage("Parental Controls details page has been launched");
            utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
            AddLogsInReport.infoMessage("Found the 'Add New Member' button");
            locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
            AddLogsInReport.infoMessage("Clicked on 'Add New Member' button to start Add new member flow");
            locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), memberName);
            AddLogsInReport.infoMessage("Entered the name : "+memberName);
            locate.click_on_element_using_predicateString(pc_poc.getDayPlaceholder());
            AddLogsInReport.infoMessage("Clicked on Date of birth");
            locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), dob[1]);
            locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), dob[2]);
            locate.sendkeys_to_element_using_xpath(pc_poc.getDayPicker(), dob[0]);
            AddLogsInReport.infoMessage("Selected Date of Birth is: "+dob[0]+"/"+dob[1]+"/"+dob[2]);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            AddLogsInReport.infoMessage("Clicked on CONFIRM button");
            locate.click_on_element_using_accessibility_Id(pc_poc.getAccessProfileExpand());
            AddLogsInReport.infoMessage("Clicked on 'Change Access Profile' dropdown");
            selectProfileType(profileTypes[1]);
            selectAvatar(avatars[0]);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            AddLogsInReport.infoMessage("Clicked on SAVE button");
            try{
                if(driver.findElement(AppiumBy.accessibilityId("label_Unable to proceed")).isDisplayed()){
                    AddLogsInReport.infoMessage("Alert appeared:<br>Unable to proceed");
                    locate.click_on_element_using_accessibility_Id("label_Ok");
                    AddLogsInReport.infoMessage("Clicked on OK button");
                    memberName=memberName+new Random().nextInt(10);
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).clear();
                    AddLogsInReport.infoMessage("Cleared the duplicate name from text box");
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).sendKeys(memberName);
                    AddLogsInReport.infoMessage("Entered the new name of the member :"+memberName);
                    driver.findElement(AppiumBy.iOSNsPredicateString("label BEGINSWITH 'Enter family member details'")).click();
                    AddLogsInReport.infoMessage("Closed the keypad");
                    locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
                    AddLogsInReport.infoMessage("Clicked on SAVE button");
                }
            }catch (Exception e){
                if(!(e instanceof org.openqa.selenium.NoSuchElementException)){
                    e.printStackTrace();
                AddLogsInReport.failMessage("Something unexpected happened");
                AddLogsInReport.attachScreenshot();}
            }
//            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getAssign_label());
            locate.wait_for_element_to_become_invisible_using_accessibility_id(pc_poc.getToast_memberAddedSuccessfully());
            if (assignDevices) {
                select_devices_to_assign(connectedDevices[2]);
                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
                AddLogsInReport.infoMessage("Clicked on CONFIRM button");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label == 'Add more members'")));
                AddLogsInReport.infoMessage("Selected device has been assigned successfully");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label == 'Done'"))).click();
                AddLogsInReport.infoMessage("Clicked on DONE button");
//                locate.wait_for_element_to_be_clickable_using_accessibility_id(pc_poc.getSaveBtnPrimaryMedium());
//                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecMedium());
            } else{
                locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecLarge());
            AddLogsInReport.infoMessage("Clicked on 'SKIP AND SAVE button'");
            }
            Assert.assertEquals(isMemberVisible(memberName).toString(), memberName);
            AddLogsInReport.infoMessage("New member has been created successfully");
        } catch (Exception e) {
            e.printStackTrace();
            AddLogsInReport.failMessage("Something unexpected happened");
            AddLogsInReport.attachScreenshot();
        }
        return memberName;
    }

    public void checkForDuplicateNamePopup(String memberName){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        AddLogsInReport.infoMessage("Parental Controls details page has been launched");
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Found the 'Add New Member' button");
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Clicked on 'Add New Member' button to start Add new member flow");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), memberName);
        AddLogsInReport.infoMessage("Entered the name : "+memberName);
        locate.click_on_element_using_predicateString(pc_poc.getDayPlaceholder());
        AddLogsInReport.infoMessage("Clicked on Date of birth");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), dob[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), dob[2]);
        locate.sendkeys_to_element_using_xpath(pc_poc.getDayPicker(), dob[0]);
        AddLogsInReport.infoMessage("Selected Date of Birth is: "+dob[0]+"/"+dob[1]+"/"+dob[2]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on CONFIRM button");
        locate.click_on_element_using_accessibility_Id(pc_poc.getAccessProfileExpand());
        AddLogsInReport.infoMessage("Clicked on 'Change Access Profile' dropdown");
        selectProfileType(profileTypes[1]);
        selectAvatar(avatars[0]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on SAVE button");
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='This username already exists. Please enter a different one.'")).getAttribute("label");
        AddLogsInReport.infoMessage("App displayed an alert:<br>"+s);
        driver.findElement(AppiumBy.iOSNsPredicateString("label=='Ok'")).click();
        AddLogsInReport.infoMessage("Clicked on OK button");
        clickBackButton(1);
    }

    public void checkForMemberNameLimit(){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        AddLogsInReport.infoMessage("Parental Controls details page has been launched");
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Found the 'Add New Member' button");
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Clicked on 'Add New Member' button to start Add new member flow");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), "ab");
        AddLogsInReport.infoMessage("Entered the name : ab");
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='Username must be greater than 2 characters'")).getAttribute("label");
        AddLogsInReport.infoMessage("App displayed an error:<br>"+s);
        clickBackButton(1);
    }

    public void checkForSpecialChar(){
        locate.wait_for_element_to_be_visible_using_xpath(pc_poc.getMemberTile());
        AddLogsInReport.infoMessage("Parental Controls details page has been launched");
        utils.swipeUpUntilElementFound(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Found the 'Add New Member' button");
        locate.click_on_element_using_accessibility_Id(pc_poc.getAddNewMemberBtn());
        AddLogsInReport.infoMessage("Clicked on 'Add New Member' button to start Add new member flow");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getEnterNameTextBox(), "☺️✌️🙈❤️🤣");
        AddLogsInReport.infoMessage("Entered the name : ☺️✌️🙈❤️🤣");
        String s=driver.findElement(AppiumBy.iOSNsPredicateString("label=='Enter Value, Name'")).getAttribute("value");
        Assert.assertNotEquals(s,"☺️✌️🙈❤️🤣");
        AddLogsInReport.infoMessage("No text has been entered inside textbox as expected");
        clickBackButton(1);
    }

    public void open_member_details(String name) {
        try {
            //scroll until the member name is visible
            utils.swipeUpUntilElementFoundUsingPredicateString("label=='"+name+"'");
            locate.click_on_element_using_predicateString(pc_poc.getMemberName(name));
            AddLogsInReport.infoMessage("Clicked on the member:"+name);
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getMemberDetails_label());
            AddLogsInReport.infoMessage("Member details has been launched");
        } catch (Exception e) {
            e.printStackTrace();
            AddLogsInReport.failMessage("Something unexpected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public String edit_member_name(boolean cancel) {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        AddLogsInReport.infoMessage("Clicked on EDIT icon");
        locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
        AddLogsInReport.infoMessage("Selected RENAME option");
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getEditMemberName_label());
        AddLogsInReport.infoMessage("Bottom sheet EDIT MEMBER NAME has been opened");
        if (cancel) {
            locate.click_on_element_using_accessibility_Id(pc_poc.getBtnTerMedium());
            AddLogsInReport.infoMessage("Clicked on \"X\" button");
        }
        else {
            locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
            AddLogsInReport.infoMessage("Cleared the existing text");
            locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedMemberName);
            AddLogsInReport.infoMessage("Entered the text:"+editedMemberName);
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            AddLogsInReport.infoMessage("Clicked on \"SAVE\" button");
            try{
                if(driver.findElement(AppiumBy.accessibilityId("label_Unable to proceed")).isDisplayed())
                {
                    AddLogsInReport.infoMessage("Alert appeared:<br>Unable to proceed");
                    locate.click_on_element_using_accessibility_Id("label_Ok");
                    AddLogsInReport.infoMessage("Clicked on OK button");
                    locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
                    AddLogsInReport.infoMessage("Clicked on EDIT icon");
                    locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
                    AddLogsInReport.infoMessage("Selected RENAME option");
                    editedMemberName=editedMemberName+new Random().nextInt(100);
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).clear();
                    AddLogsInReport.infoMessage("Cleared the existing text");
                    driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Name']//following-sibling::XCUIElementTypeTextField")).sendKeys(editedMemberName);
                    AddLogsInReport.infoMessage("Entered the text:"+editedMemberName);
                    locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
                    AddLogsInReport.infoMessage("Clicked on \"SAVE\" button");
                }
            }catch (Exception e){
                if(!(e instanceof NoSuchElementException)){
                    e.printStackTrace();
                AddLogsInReport.failMessage("Something unexpected happened");
                AddLogsInReport.attachScreenshot();}
            }
            String editedName = locate.get_text_of_element_using_xpath(pc_poc.getMemberName());
            Assert.assertEquals(editedName, editedMemberName);
            AddLogsInReport.infoMessage("Selected member has been renamed successfully");
        }
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getMemberDetails_label());
        return editedMemberName;
    }

    public void change_profile_type_from_members_details_page(String profile, boolean cancelProcess) {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        AddLogsInReport.infoMessage("Clicked on EDIT icon");
        locate.click_on_element_using_accessibility_Id(pc_poc.getProfileOption());
        AddLogsInReport.infoMessage("Selected CHANGE PROFILE TYPE option");
        if (cancelProcess){
            locate.click_on_element_using_accessibility_Id(pc_poc.getCloseBtn());
            AddLogsInReport.infoMessage("Clicked on \"X\" button");
        }
        else {
            switch (profile.toLowerCase()) {
                case "kid":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getKidProfileType());
                    AddLogsInReport.infoMessage("Selected Profile type: KID");
                    break;
                case "teen":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getTeenProfileType());
                    AddLogsInReport.infoMessage("Selected Profile type: TEEN");
                    break;
                case "adult":
                    locate.click_on_element_using_accessibility_Id(pc_poc.getAdultProfileType());
                    AddLogsInReport.infoMessage("Selected Profile type: ADULT");
                    break;
                default:
                    System.out.println("Invalid profile type specified.");
            }
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            AddLogsInReport.infoMessage("Clicked on CONFIRM button");
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
            AddLogsInReport.infoMessage("Clicked on CONTINUE button");
            locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getProfileChangeToast());
            AddLogsInReport.infoMessage("Toast message:\"The profile type has been updated successfully\" has been displayed");
            String type = locate.get_text_of_element_using_xpath(pc_poc.getProfileTypeOnMemberPage());
            Assert.assertTrue(type.toLowerCase().contains(profile.toLowerCase()));
            AddLogsInReport.infoMessage("Profile type has been changed successfully");
        }
    }

    public void view_restricted_categories() {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        AddLogsInReport.infoMessage("Clicked on EDIT icon");
        locate.click_on_element_using_accessibility_Id(pc_poc.getRestrictedCategoriesOption());
        AddLogsInReport.infoMessage("Selected RESTRICTED CATEGORIES option");
        AddLogsInReport.infoMessage("All the restricted categories has been displayed");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on OK button");
        locate.click_on_element_using_accessibility_Id(pc_poc.getBackBtn());
        AddLogsInReport.infoMessage("Clicked on BACK button to navigate to previous screen");
    }

    public void deleteProfile() {
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        AddLogsInReport.infoMessage("Clicked on EDIT icon");
        locate.click_on_element_using_accessibility_Id(pc_poc.getRemoveMemberOption());
        AddLogsInReport.infoMessage("Selected REMOVE MEMBER option");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        AddLogsInReport.infoMessage("Clicked on REMOVE button");
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getToast_memberDeleteSuccessfully());
        AddLogsInReport.infoMessage("Toast observed :<br>The user has been removed successfully");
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
        AddLogsInReport.infoMessage("Clicked on "+curDeviceName);
        String lastSeen=locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@label=\""+curDeviceName+"\"]//following-sibling::XCUIElementTypeStaticText");
        AddLogsInReport.infoMessage("Details page of "+curDeviceName+" has been displayed");
        if(lastSeen.contains("ago")){
            AddLogsInReport.infoMessage("Device is offline.So it cannot be renamed");
            return curDeviceName;
        }
        else{
        locate.click_on_element_using_accessibility_Id(pc_poc.getPencilIcon());
        AddLogsInReport.infoMessage("Clicked on Edit icon");
        locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
        AddLogsInReport.infoMessage("Cleared the existing text");
        locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedDeviceName);
        AddLogsInReport.infoMessage("Entered the text: "+editedDeviceName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on SAVE button");
        String deviceName = locate.get_text_of_element_using_xpath(pc_poc.getClientName(editedDeviceName));
        Assert.assertEquals(deviceName, editedDeviceName);
        AddLogsInReport.infoMessage("Device has been renamed successfully");
        return editedDeviceName;
        }
    }

    public void clickMoreDeviceOptions(String deviceName) {
        utils.swipeUpUntilElementFoundUsingPredicateString("value=='All devices'");
        utils.swipeUp();
        swipeUntilConnectedDeviceIsVisibleOnTheScreen(deviceName);
        AddLogsInReport.infoMessage("Swiped until the "+deviceName+" has displayed");
        locate.click_on_element_using_XPATH(pc_poc.getMoreOptions(deviceName));
        AddLogsInReport.infoMessage("Clicked on 3 dots menu");
    }

    public void swipeUntilConnectedDeviceIsVisibleOnTheScreen(String deviceName) {
        utils.swipeUpUntilElementFoundUsingPredicateString("value == '" + deviceName + "'");
    }

    public void openDeviceDetails(String deviceName) {
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@label='" + deviceName + "']");
        AddLogsInReport.infoMessage("launched the "+deviceName+" details page");
    }

    public void tallyDeviceDetails(String curDeviceName){
        String[] sa={"Connected to","Connectivity","Band","MAC Address","IPv4 Address","IPv6 Address"};
        String lastSeen=locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@label=\""+curDeviceName+"\"]//following-sibling::XCUIElementTypeStaticText");
        AddLogsInReport.infoMessage("LAST SEEN OF THE DEVICE: "+lastSeen);
        String ell;
        utils.setImplicitWait(0);
        for(String s:sa) {
            try{
            ell = driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='" + s + "']//preceding-sibling::XCUIElementTypeStaticText")).getAttribute("value");
            AddLogsInReport.infoMessage(s.toUpperCase()+": "+ell);
            }
            catch (Exception ignored){
                AddLogsInReport.failMessage("Something unexpected happened");
                AddLogsInReport.attachScreenshot();
            }
        }
        utils.setImplicitWait(10);
    }

    public void renameFromMoreOptions(String editedName) {
        //Rename Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getRenameOption());
        AddLogsInReport.infoMessage("Selected RENAME option");
        locate.clear_editText_using_accessibility_Id(pc_poc.getEditName_placeholder());
        AddLogsInReport.infoMessage("Cleared the existing text");
        locate.sendkeys_to_element_using_accessibility_Id(pc_poc.getEditName_placeholder(), editedName);
        AddLogsInReport.infoMessage("Entered text: "+editedName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on SAVE button");
    }

    public void blockOrUnblockInternetFromMoreOptions() {
        //Block or Unblock Internet
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
        AddLogsInReport.infoMessage("Reversed the toggle button");
    }

    public void verifyBlockInternetToast() {
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value BEGINSWITH 'Internet access has been blocked'")).isDisplayed())
            AddLogsInReport.infoMessage("INTERNET BLOCKED SUCCESSFULLY");
        else{
            AddLogsInReport.infoMessage("Something not expected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public void verifyUnblockInternetToast() {
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value BEGINSWITH 'Internet access has been restored'")).isDisplayed())
            AddLogsInReport.infoMessage("INTERNET UNBLOCKED SUCCESSFULLY");
        else{
            AddLogsInReport.infoMessage("Something not expected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public void assignDeviceFromDeviceDetailsPage(String grpName) {
        //Assign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on \"Assign to Member button\"");
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value=\"" + grpName + "\"]//following-sibling::XCUIElementTypeOther");
        AddLogsInReport.infoMessage("Selected the group :"+grpName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        AddLogsInReport.infoMessage("Clicked on CONFIRM button");
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'The device has been assigned successfully.'")).isDisplayed()) {
            locate.wait_for_element_to_become_invisible_using_ios_predicateString("value == 'The device has been assigned successfully.'");
            AddLogsInReport.infoMessage("DEVICE ASSIGNED SUCCESSFULLY");
        } else{
            AddLogsInReport.infoMessage("Something not expected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public void unassignDeviceFromDeviceDetailsPage(String deviceName) {
        //Unassign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecMedium());
        AddLogsInReport.infoMessage("Clicked on \"Unassign Device\"");
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationPopup(deviceName));
        AddLogsInReport.infoMessage("Confirmation popup: \"UNASSIGN DEVICE\" has been appeared");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        AddLogsInReport.infoMessage("Clicked on Continue button");
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'The device has been unassigned.'")).isDisplayed())
            AddLogsInReport.infoMessage("DEVICE UNASSIGNED SUCCESSFULLY");
        else{
            AddLogsInReport.infoMessage("Something not expected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public void assignDeviceFromMoreOptions(String grpName) {
        //Assign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getAssign_option());
        AddLogsInReport.infoMessage("Selected Assign Device option");
        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value=\"" + grpName + "\"]//following-sibling::XCUIElementTypeOther");
        AddLogsInReport.infoMessage("Selected the group :"+grpName);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        AddLogsInReport.infoMessage("Clicked on CONFIRM button");
    }

    public void unassignDeviceFromMoreOptions(String deviceName) {
        //Unassign Device
        locate.click_on_element_using_accessibility_Id(pc_poc.getUnassign_option());
        AddLogsInReport.infoMessage("Selected Unassign Device option");
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationPopup(deviceName));
        AddLogsInReport.infoMessage("Confirmation popup: \"UNASSIGN DEVICE\" has been appeared");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryLarge());
        AddLogsInReport.infoMessage("Clicked on Continue button");
        locate.wait_for_element_to_be_visible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationToast());
        AddLogsInReport.infoMessage("Toast observed: \"The device has been unassigned\"");
        locate.wait_for_element_to_become_invisible_using_accessibility_id(pc_poc.getUnassignDeviceConfirmationToast());
    }

    public void clickBackButton(int times) {
        for(int i=1;i<=times;i++){
            locate.click_on_element_using_accessibility_Id(pc_poc.getBackBtn());
            AddLogsInReport.infoMessage("Clicked on BACK button to navigate to previous screen");}
    }

    public void pauseInternetFromMemberDetailsPage(boolean quitProcess) {
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
        AddLogsInReport.infoMessage("Reversed the toggle button");
        if (quitProcess){
            locate.click_on_element_using_accessibility_Id(pc_poc.getBtnTerMedium());
            AddLogsInReport.infoMessage("Clicked on 'X' button to interrupt the flow");
        }
        else {
            locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), pauseInternetDuration[0]);
            locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), pauseInternetDuration[1]);
            AddLogsInReport.infoMessage("Duration applied is: "+pauseInternetDuration[0]+"H"+pauseInternetDuration[1]+"M");
            locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
            AddLogsInReport.infoMessage("Clicked on Confirm button");
            if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'Internet access has been paused.'")).isDisplayed())
                AddLogsInReport.infoMessage("INTERNET PAUSED SUCCESSFULLY");
            else{
                AddLogsInReport.infoMessage("Something not expected happened");
                AddLogsInReport.attachScreenshot();
            }
        }
    }

    public void unpauseInternetFromMemberDetailsPage() {
        locate.click_on_element_using_predicateString("label=='Toggle Switch'");
        AddLogsInReport.infoMessage("Reversed the toggle button");
        if (driver.findElement(AppiumBy.iOSNsPredicateString("value == 'Internet access has been resumed.'")).isDisplayed())
            AddLogsInReport.infoMessage("INTERNET UNPAUSED SUCCESSFULLY");
        else{
            AddLogsInReport.infoMessage("Something not expected happened");
            AddLogsInReport.attachScreenshot();
        }
    }

    public void blockInternet_createSchedule_FromDetailsScreen() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("add icon"));
        AddLogsInReport.infoMessage("Clicked pn 'Add schedule +' button");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Name"), newScheduleName);
        AddLogsInReport.infoMessage("Name entered for new Schedule is: "+newScheduleName);
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Sleep time"));
        AddLogsInReport.infoMessage("Selected Duration is Sleep time");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on SAVE button");
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot added'");
        AddLogsInReport.infoMessage("Confirmation toast has been received");
        clickBackButton(1);
    }

    public void editSchedule() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+newScheduleName+"']//following-sibling::XCUIElementTypeButton")).click();
        AddLogsInReport.infoMessage("Clicked on 3 dots of selected schedule");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Edit"));
        AddLogsInReport.infoMessage("Clicked on \"Edit\" option");
        locate.clear_editText_using_accessibility_Id("InputText_0");
        AddLogsInReport.infoMessage("Cleared the existing text");
        locate.sendkeys_to_element_using_accessibility_Id("InputText_0", editedScheduleName);
        AddLogsInReport.infoMessage("Name entered is :"+editedScheduleName);
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnValue("Custom"));
        AddLogsInReport.infoMessage("Selected Duration is Custom");
//
//        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value='End time']//preceding-sibling::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeButton");
//        AddLogsInReport.infoMessage("Clicked on END TIME to set the timer");
//        locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), endTimeDuration[0]);
//        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), endTimeDuration[1]);
//        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), endTimeDuration[2]);
//        AddLogsInReport.infoMessage("End Time applied is: "+endTimeDuration[0]+":"+endTimeDuration[1]+endTimeDuration[2]);
//        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
//        AddLogsInReport.infoMessage("Clicked on \"Set time\" button");

        locate.click_on_element_using_XPATH("//XCUIElementTypeStaticText[@value='Start time']//preceding-sibling::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeButton");
        AddLogsInReport.infoMessage("Clicked on START TIME to set the timer");
        locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), startTimeDuration[0]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), startTimeDuration[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), startTimeDuration[2]);
        AddLogsInReport.infoMessage("Start Time applied is: "+startTimeDuration[0]+":"+startTimeDuration[1]+startTimeDuration[2]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on \"Set time\" button");

        locate.sendkeys_to_element_using_predicateString(pc_poc.getDayPicker(), endTimeDuration[0]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getMonthPicker(), endTimeDuration[1]);
        locate.sendkeys_to_element_using_predicateString(pc_poc.getYearPicker(), endTimeDuration[2]);
        AddLogsInReport.infoMessage("End Time applied is: "+endTimeDuration[0]+":"+endTimeDuration[1]+endTimeDuration[2]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on \"Set time\" button");

        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[3]));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[4]));
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel(weekdays[5]));
        AddLogsInReport.infoMessage("Days Applied are: "+weekdays[3]+", "+weekdays[4]+", "+weekdays[5]);
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnPrimaryMedium());
        AddLogsInReport.infoMessage("Clicked on \"Save\" button");
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot updated'");
        AddLogsInReport.infoMessage("Schedule has been successfully edited");
        clickBackButton(1);
    }

    public void deleteSchedule() {
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Internet"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+editedScheduleName+"']//following-sibling::XCUIElementTypeButton")).click();
        AddLogsInReport.infoMessage("Clicked on 3 dots of selected schedule");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Delete"));
        AddLogsInReport.infoMessage("Clicked on \"Delete\" option");
        locate.click_on_element_using_accessibility_Id(pc_poc.getSaveBtnSecLarge());
        AddLogsInReport.infoMessage("Clicked on \"Yes,delete\" button");
        locate.wait_for_element_to_become_visible_using_ios_predicateString("value CONTAINS 'slot deleted'");
        AddLogsInReport.infoMessage("Schedule has been successfully Deleted");
        clickBackButton(1);
        String s = locate.get_text_of_element_using_xpath("//XCUIElementTypeStaticText[@value='Block Internet']//following::XCUIElementTypeStaticText");
        System.out.println(s);
    }

    public void blockOrUnblockApps(String action,int count){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Apps"));
        AddLogsInReport.infoMessage("Clicked on \"Apps\" option");
        utils.setImplicitWait(2);
        for(int i=1;i<=count;i++){
            try{
            AddLogsInReport.infoMessage(driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeStaticText[3]")).getText()+" APP IS GOING TO BE "+action+"ed");
            driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeOther[@label='Toggle Switch']")).click();
            driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been "+action+"ed.'")).isDisplayed();
            AddLogsInReport.infoMessage("Selected App has been "+action+"ed successfully");
            }
            catch (Exception e){if(e instanceof NoSuchElementException){
                utils.swipeUp();
                AddLogsInReport.infoMessage(driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeStaticText[3]")).getText()+" APP IS GOING TO BE "+action+"ed");
                driver.findElement(AppiumBy.xpath("//XCUIElementTypeTable//XCUIElementTypeCell["+i+"]//XCUIElementTypeOther[@label='Toggle Switch']")).click();
                driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been "+action+"ed.'")).isDisplayed();
                AddLogsInReport.infoMessage("Selected App has been "+action+"ed successfully");
            }
                utils.setImplicitWait(10);
            }
        }
    }

    public void blockWebsites(String[] urls){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Website"));
        AddLogsInReport.infoMessage("Clicked on \"Website\" option");
        utils.setImplicitWait(2);
        for (String url : urls) {
            try{
                driver.findElement(AppiumBy.accessibilityId("InputText_0")).sendKeys(url);
                AddLogsInReport.infoMessage("Entered URL to block is: "+url);
                locate.click_on_element_using_predicateString("label=='Block'");
                AddLogsInReport.infoMessage("Clicked on BLOCK button");
                driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been blocked.'")).isDisplayed();
                AddLogsInReport.infoMessage("Confirmation toast of Website block has been appeared");
                driver.findElement(AppiumBy.iOSNsPredicateString("label == '" + url + "'")).isDisplayed();
                AddLogsInReport.infoMessage("URL is listed under Blocked URLs");
            }
            catch (Exception ignored){}
        }
        utils.setImplicitWait(10);
    }

    public void unblockWebsites(String[] urls){
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Block Content"));
        AddLogsInReport.infoMessage("Clicked on \"Block Internet\" option");
        locate.click_on_element_using_predicateString(pc_poc.getPredicateStringBasedOnLabel("Website"));
        AddLogsInReport.infoMessage("Clicked on \"Website\" option");
        utils.setImplicitWait(2);
        for (String url : urls) {
            try{
            driver.findElement(AppiumBy.iOSNsPredicateString("label == '" + url.replace("https://","") + "'")).isDisplayed();
            driver.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='"+url.replace("https://","") +"']//following-sibling::XCUIElementTypeImage")).click();
            AddLogsInReport.infoMessage("Clicked on 'x' icon for the corresponding selected URL");
            driver.findElement(AppiumBy.iOSNsPredicateString("label ENDSWITH 'has been unblocked.'")).isDisplayed();
            AddLogsInReport.infoMessage("Confirmation toast of Website unblock has been appeared");
            }
            catch (Exception e){e.printStackTrace();}
        }
        utils.setImplicitWait(10);
    }


    public void firstTimeSetup() {
        try {
            locate.wait_for_element_to_become_visible_using_ios_predicateString("value=='Set up Parental Control!'");
            AddLogsInReport.infoMessage("Set up Parental Control Popup appeared");
            locate.click_on_element_using_predicateString("name=='Next'");
            AddLogsInReport.infoMessage("Clicked on NEXT button");
        } catch (Exception ignored) {
        }
    }
}