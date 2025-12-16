package com.jio.home.PageObjectClasses;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class DashboardPOC {

    IOSDriver driver;

    public DashboardPOC(IOSDriver driver){
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @iOSXCUITFindBy(accessibility = "ic_wifi")
    private WebElement network;

    @iOSXCUITFindBy(accessibility = "Parental Control")
    private WebElement parentalControl;

    @iOSXCUITFindBy(accessibility = "ic_back")
    private WebElement backBtn;

    public WebElement getParentalControl(){
        return parentalControl;
    }
    public WebElement getNetworkHeader(){return network;}
    public WebElement getBackBtn(){return backBtn;}

}
