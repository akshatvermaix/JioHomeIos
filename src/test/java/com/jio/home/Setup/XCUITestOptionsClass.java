package com.jio.home.Setup;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

public class XCUITestOptionsClass {

    public static Properties prop;

    public static IOSDriver configureMobile(){
        try {
            prop=SetPropertiesFile.loadPropertiesFile("/src/test/java/com/jio/home/TestData/EnvironmentDetails/EnvironmentDetails.properties");

            XCUITestOptions options= new XCUITestOptions();
            options.setDeviceName(prop.getProperty("iOS_Device_Name"));
            options.setUdid(prop.getProperty("iOS_Device_Udid"));
            options.setPlatformName("iOS");
            options.setBundleId(prop.getProperty(prop.getProperty("iOS_app_bundleId")));
            options.setPlatformVersion(prop.getProperty("iOS_Device_platformVersion"));
            options.setAutomationName("XCUITest");
            options.setNewCommandTimeout(Duration.ofSeconds(300));
            options.setCapability("shouldWaitForQuiescence",false);
            options.setCapability("useNewWDA",false);
            options.setCapability("noReset",true);
            options.setCapability("animationCoolOffTimeout",0);
            IOSDriver driver=new IOSDriver(new URI("http://127.0.0.1:"+prop.getProperty("iOS_Appium_server_port")).toURL(),options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println(prop.getProperty("iOS_Device_Model")+ " CONFIGURED SUCCESSFULLY");
            return driver;
        }
        catch (Exception e)
        {e.printStackTrace();}
        return null;
    }

    public static AndroidDriver configureSTB(String platformVersion,String udid,String App_package,String server_port,String device_model){
        try {
            prop=SetPropertiesFile.loadPropertiesFile("/src/test/java/com/jio/home/TestData/EnvironmentDetails/EnvironmentDetails.properties");
            UiAutomator2Options options2 = new UiAutomator2Options();
            options2.setCapability("appium:platformVersion", platformVersion);
            options2.setCapability("udid", udid);
            options2.setCapability("appium:automationName", "uiautomator2");
            options2.setCapability("appium:package", App_package);
            options2.setCapability("noReset", true);
            options2.setCapability("autoGrantPermissions", true);
            options2.setCapability("appium:ignoreHiddenApiPolicyError", true);
            options2.setCapability("fullReset", false);
            options2.setNewCommandTimeout(Duration.ofMillis(120000));
            options2.setAdbExecTimeout(Duration.ofMillis(120000));
            options2.setUiautomator2ServerLaunchTimeout(Duration.ofMillis(120000));
            options2.setUiautomator2ServerInstallTimeout(Duration.ofMillis(120000));
            options2.skipServerInstallation();
            AndroidDriver driver_additional_device = new AndroidDriver(new URI("http://127.0.0.1:" +server_port).toURL(), options2);
            driver_additional_device.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println("DEVICE : " + device_model + " CONFIGURED SUCCESSFULLY");
            return driver_additional_device;
        }
        catch (Exception e)
        {e.printStackTrace();}
        return null;
    }

}
