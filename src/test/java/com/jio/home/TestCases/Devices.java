package com.jio.home.TestCases;

import com.jio.home.ModuleWiseWorkingMethods.DevicesMethods;
import com.jio.home.Setup.BaseClass;
import com.jio.home.iOSSpecificMethods.iOSFeatures;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Devices extends BaseClass {

    DevicesMethods devicesPart;

    @BeforeClass
    public void configureApp(){
        iOSFunction.killAppWithoutLogs();
        iOSFunction.launchAppWithoutLogs();
        devicesPart=new DevicesMethods(driver);
    }

    String connectedGatewayName="";

    @Test(priority = 1,enabled = false, description = "Verify whether switching gateway is working properly")
    public void switchToGateway(){
        devicesPart.navigateToDevices();
//        devicesPart.switchGateway("Home_DB1C");
//        connectedGatewayName=devicesPart.connectedGatewayIs();
//        devicesPart.compareTwoItems("Home_DB1C",connectedGatewayName);
        devicesPart.switchGateway("Home_E2E5");
        connectedGatewayName=devicesPart.connectedGatewayIs();
        devicesPart.compareTwoItems("Home_E2E5",connectedGatewayName);
    }

    @Test(priority = 2,enabled = true,description = "Verify whether Simple Alert device could be operated smoothly")
    public void simpleAlert(){
        devicesPart.navigateToDevices();
        devicesPart.openDeviceDetails("Simple alert");
        devicesPart.verifySimpleAlertFunctionalities("Emergency");
        devicesPart.clickBackFromDevicesPage("Simple alert");
    }

    @Test(priority = 3,enabled = true,description = "Verify whether Motion Sensor could be operated smoothly")
    public void motionSensor(){
        devicesPart.navigateToDevices();
        devicesPart.openDeviceDetails("Motion sensor");
        devicesPart.verifyMotionSensorFunctionalities();
        devicesPart.clickBackFromDevicesPage("Motion sensor");
    }

    @Test(priority = 4,enabled = true,description = "Verify whether Temperature and Humidity Sensor could be operated smoothly")
    public void tempSensor(){
        devicesPart.navigateToDevices();
        devicesPart.openDeviceDetails("Temperature");
        devicesPart.verifyMotionSensorFunctionalities();
        devicesPart.clickBackFromDevicesPage("Temperature and humidity");
    }

    @Test(priority = 5,enabled = true,description = "Verify whether Water leak Sensor could be operated smoothly")
    public void waterSensor(){
        devicesPart.navigateToDevices();
        devicesPart.openDeviceDetails("Water leak sensor_140");
        devicesPart.verifyWaterSensorFunctionalities();
        devicesPart.clickBackFromDevicesPage("Water leak sensor_140");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if(result.getStatus()==ITestResult.FAILURE){
            iOSFeatures.killApp();
            iOSFeatures.launchApp();
            devicesPart.navigateToDevices();
        }
    }
}