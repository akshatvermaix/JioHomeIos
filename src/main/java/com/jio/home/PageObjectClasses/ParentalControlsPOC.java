package com.jio.home.PageObjectClasses;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ParentalControlsPOC {

    IOSDriver driver;

    public ParentalControlsPOC(IOSDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    // Page Object Locators
    @iOSXCUITFindBy(accessibility = "ic_add_circle")
    private WebElement addNewMemberBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeCell")
    private WebElement memberTile;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"ic_add_circle\"")
    private WebElement addNewMemberBtn_predicateString;

    @iOSXCUITFindBy(iOSNsPredicate = "value==\"Enter your name\"")
    private WebElement enterNameTextBox;

    @iOSXCUITFindBy(iOSNsPredicate = "value == 'dd'")
    private WebElement dd_placeholder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypePickerWheel[@index='0']")
    private WebElement dayPicker;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypePickerWheel[@index='1']")
    private WebElement monthPicker;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypePickerWheel[@index='2']")
    private WebElement yearPicker;

    @iOSXCUITFindBy(accessibility = "primary_medium_normal_enabled_textLabel")
    private WebElement saveBtn_primary_medium;

    @iOSXCUITFindBy(accessibility = "primary_large_normal_enabled_textLabel")
    private WebElement saveBtn_primary_large;

    @iOSXCUITFindBy(accessibility = "secondary_large_normal_enabled_textLabel")
    private WebElement saveBtn_sec_large;

    @iOSXCUITFindBy(accessibility = "secondary_medium_normal_enabled_textLabel")
    private WebElement saveBtn_sec_medium;

    @iOSXCUITFindBy(accessibility = "tertiary_medium_normal_enabled_iconRight")
    private WebElement Btn_ter_medium;

    @iOSXCUITFindBy(accessibility = "label_Change access profile")
    private WebElement accessProfileExpand;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"RadioButton\"`][1]")
    private WebElement kidRadioBtn;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"RadioButton\"`][2]")
    private WebElement teenRadioBtn;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"RadioButton\"`][3]")
    private WebElement adultRadioBtn;

    @iOSXCUITFindBy(iOSNsPredicate = "name BEGINSWITH 'ic_male'")
    private WebElement maleAvatar;

    @iOSXCUITFindBy(iOSNsPredicate = "name BEGINSWITH 'ic_female'")
    private WebElement femaleAvatar;

    @iOSXCUITFindBy(accessibility = "label_A new profile has been created successfully.")
    private WebElement toast_memberAddedSuccessfully;

    @iOSXCUITFindBy(accessibility = "label_The user has been removed successfully.")
    private WebElement toast_memberDeletedSuccessfully;

    @iOSXCUITFindBy(accessibility = "label_Assign Devices")
    private WebElement assign_label;

    @iOSXCUITFindBy(accessibility = "label_Assign Device")
    private WebElement assign_option;

    @iOSXCUITFindBy(accessibility = "label_Unassign Device")
    private WebElement unassign_option;

    @iOSXCUITFindBy(accessibility = "label_Member details")
    private WebElement memberDetails_label;

    @iOSXCUITFindBy(accessibility = "label_Parental Control")
    private WebElement parentalControlTitle;

    @iOSXCUITFindBy(accessibility = "ic_edit_pen")
    private WebElement pencilIcon;

    @iOSXCUITFindBy(accessibility = "label_Rename")
    private WebElement renameOption;

    @iOSXCUITFindBy(accessibility = "label_Change profile type")
    private WebElement profileOption;

    @iOSXCUITFindBy(accessibility = "label_Restricted categories")
    private WebElement restrictedCategoriesOption;

    @iOSXCUITFindBy(accessibility = "label_Remove Member")
    private WebElement removeMemberOption;

    @iOSXCUITFindBy(accessibility = "label_Edit Member Name")
    private WebElement editMemberName_label;

    @iOSXCUITFindBy(accessibility = "InputText_0")
    private WebElement editName_placeholder;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"label_Teen\"")
    private WebElement teenProfileType;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"label_Adult\"")
    private WebElement adultProfileType;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"label_Kid\"")
    private WebElement kidProfileType;

    @iOSXCUITFindBy(accessibility = "ic_back")
    private WebElement backBtn;

    @iOSXCUITFindBy(accessibility = "ic_close")
    private WebElement closeBtn;

    @iOSXCUITFindBy(accessibility = "label_The profile type has been updated successfully.")
    private WebElement profileChangeToast;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@value='ic_edit_pen']//following-sibling::XCUIElementTypeStaticText")
    private WebElement profileTypeOnMemberPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='']//preceding-sibling:;XCUIElementTypeImage]")
    private WebElement moreOptions;

    @iOSXCUITFindBy(accessibility = "label_The device has been unassigned.")
    private WebElement unassignedConfirmationToast;


    // Getters
    public WebElement getAddNewMemberBtn() { return addNewMemberBtn; }
    public WebElement getMemberTile() { return memberTile; }
    public WebElement getAddNewMemberBtnUsingPredicateString() { return addNewMemberBtn_predicateString; }
    public WebElement getEnterNameTextBox() {return enterNameTextBox;}
    public WebElement getDayPlaceholder() {return dd_placeholder;}
    public WebElement getDayPicker() {return dayPicker;}
    public WebElement getMonthPicker() {return monthPicker;}
    public WebElement getYearPicker() {return yearPicker;}
    public WebElement getSaveBtnPrimaryMedium() {return saveBtn_primary_medium;}
    public WebElement getSaveBtnPrimaryLarge() {return saveBtn_primary_large;}
    public WebElement getSaveBtnSecLarge() {return saveBtn_sec_large;}
    public WebElement getSaveBtnSecMedium() {return saveBtn_sec_medium;}
    public WebElement getBtnTerMedium() {return Btn_ter_medium;}
    public WebElement getAccessProfileExpand() {return accessProfileExpand;}
    public WebElement getKidRadioBtn() {return kidRadioBtn;}
    public WebElement getTeenRadioBtn() {return teenRadioBtn;}
    public WebElement getAdultRadioBtn() {return adultRadioBtn;}
    public WebElement getMaleAvatar() {return maleAvatar;}
    public WebElement getFemaleAvatar() {return femaleAvatar;}
    public WebElement getToast_memberAddedSuccessfully() {return toast_memberAddedSuccessfully;}
    public WebElement getToast_memberDeleteSuccessfully() {return toast_memberDeletedSuccessfully;}
    public WebElement getAssign_label() {return assign_label;}
    public WebElement getAssign_option() {return assign_option;}
    public WebElement getUnassign_option() {return unassign_option;}
    public WebElement getMemberDetails_label() {return memberDetails_label;}
    public String getDeviceCheckboxXpath(String name) {return "//XCUIElementTypeStaticText[@label='"+name+"']//following-sibling::XCUIElementTypeButton";}
    public WebElement getParentalControlTitle() {return parentalControlTitle;}
    public String getMemberName(String name) {return "label ==  \"" + name + "\"";}
    public WebElement getPencilIcon() {return pencilIcon;}
    public WebElement getRenameOption() {return renameOption;}
    public WebElement getRestrictedCategoriesOption() {return restrictedCategoriesOption;}
    public WebElement getRemoveMemberOption() {return removeMemberOption;}
    public WebElement getProfileOption() {return profileOption;}
    public WebElement getEditMemberName_label() {return editMemberName_label;}
    public WebElement getEditName_placeholder() {return editName_placeholder;}
    public String getMemberName() {return "//XCUIElementTypeImage[@value='ic_edit_pen']//preceding-sibling::XCUIElementTypeStaticText";}
    public WebElement getTeenProfileType() {return teenProfileType;}
    public WebElement getAdultProfileType() {return adultProfileType;}
    public WebElement getKidProfileType() {return kidProfileType;}
    public WebElement getBackBtn() {return backBtn;}
    public WebElement getCloseBtn() {return closeBtn;}
    public WebElement getProfileChangeToast() {return profileChangeToast;}
    public WebElement getProfileTypeOnMemberPage() {return profileTypeOnMemberPage;}
    public String getClientOptionsXpath(String name){return "//XCUIElementTypeStaticText[@value='"+name+"']//preceding-sibling::XCUIElementTypeImage";}
    public String getClientName(String name){return "//XCUIElementTypeStaticText[@value='"+name+"']";}
    public String getMoreOptions(String deviceName){return "//XCUIElementTypeStaticText[@label='"+deviceName+"']//preceding-sibling::XCUIElementTypeImage[@label='more vertical icon']";}
    public String getUnassignDeviceConfirmationPopup(String deviceName){return "label_Are you sure you want to unassign "+deviceName+" from this user?";}
    public WebElement getUnassignDeviceConfirmationToast(){return unassignedConfirmationToast;}
    public String getPredicateStringBasedOnLabel(String label){ return "label == '"+label+"'";}
    public String getPredicateStringBasedOnValue(String name){ return "value == '"+name+"'";}


    // Setters
//    public void setParentalControlSection(WebElement value) { this.parentalControlSection = value; }

}
