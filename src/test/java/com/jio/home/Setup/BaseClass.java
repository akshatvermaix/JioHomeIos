package com.jio.home.Setup;

import com.jio.home.ExtentReports.ConfigureExtentReport;
import com.jio.home.iOSSpecificMethods.iOSFeatures;
import com.jio.home.iOSSpecificMethods.AppiumUtils;
import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.ExtentReports.ExtentReportListener;
import com.jio.home.JioHomeSpecificMethods.MyHome.IOTDeviceOnboarding;
import com.jio.home.JioHomeSpecificMethods.MyHome.MyHomeMethods;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;
import java.util.Properties;

public class BaseClass {

    public static IOSDriver driver;
    public static AndroidDriver driver_STB;
    StartAndStopAllServers servers;
    ExtentReportListener listener;

    public Properties prop;
    public static AppiumUtils appiumFunction;
    public static iOSFeatures iOSFunction;
    public static MyHomeMethods myHome;
    public static IOTDeviceOnboarding iotDeviceOnboardingMethods;

    @BeforeSuite
    public void configure() throws IOException {
        servers=new StartAndStopAllServers();
        servers.StartAppiumServerForMobile();
        driver= XCUITestOptionsClass.configureMobile();
        listener=new ExtentReportListener();

        this.prop= XCUITestOptionsClass.prop;
        appiumFunction =new AppiumUtils(driver);
        iOSFunction=new iOSFeatures(driver);
        myHome=new MyHomeMethods(driver,prop);
        iotDeviceOnboardingMethods=new IOTDeviceOnboarding();
        AddLogsInReport.driver=driver;
        ConfigureExtentReport.configExtent();

        if(prop.getProperty("additional_device").equals("YES")){
                    servers.StartAppiumServerForSTB();
                    driver_STB= XCUITestOptionsClass.configureSTB(
                    prop.getProperty("STB_PlatformVersion"),
                    prop.getProperty("STB_UDID"),
                    prop.getProperty("STB_Package"),
                    prop.getProperty("STB_Appium_server_port"),
                    prop.getProperty("STB_Model"));
        }
    }

    @AfterSuite
    public void tearDown(){
        ConfigureExtentReport.extent.flush();
        servers.StopAppiumServerForMobile();
        if(prop.getProperty("additional_device").equals("YES")){
            servers.StartAppiumServerForSTB();}
        }

}