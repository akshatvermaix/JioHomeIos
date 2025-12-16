package com.jio.home.Setup;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URI;
import java.time.Duration;
import java.util.Properties;

public class XCUITestOptionsClass {

    static Properties prop;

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
}
