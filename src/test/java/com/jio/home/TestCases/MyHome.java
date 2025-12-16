package com.jio.home.TestCases;

import com.fazecast.jSerialComm.SerialPort;
import com.jio.home.Setup.BaseClass;
import org.testng.annotations.Test;

import java.time.LocalTime;

public class MyHome extends BaseClass{

    SerialPort port;

    @Test(priority = 1,enabled = true)
    public void Verify_whether_Smart_Bulb_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen(){
        iOSFunction.killApp();
        iOSFunction.launchApp();
        port= iotDeviceOnboardingMethods.configureArduino();
        iotDeviceOnboardingMethods.powerCycles(port,7,6,"ON",1000);
        iotDeviceOnboardingMethods.closePort(port);
        myHome.isIOTDeviceScanned("58:CF:79:71:AA:F6");
    }

    @Test(priority = 2,enabled = true,dependsOnMethods = "Verify_whether_Smart_Bulb_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen")
    public void Verify_whether_SMART_BULB_can_be_onboarded_successfully_using_JioHome_app(){
        myHome.onboardDevice("58:CF:79:71:AA:F6","AirFiber-JP-Restricted","Qazxswedc","Entire House","SMART BULB");
    }

    @Test(priority = 3,enabled = false,dependsOnMethods = "Verify_whether_SMART_BULB_can_be_onboarded_successfully_using_JioHome_app")
    public void Verify_whether_Smart_Bulb_can_be_Deleted_successfully_using_JioHome_app(){
        myHome.deleteDevice("SMART BULB");
    }

    @Test(priority = 4,enabled = true)
    public void Verify_whether_Smart_Plug_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen(){
        iotDeviceOnboardingMethods.powerCycles(port,5,7,"ON",1000);
        myHome.isIOTDeviceScanned("E8:DB:84:02:D0:DE");
        iotDeviceOnboardingMethods.closePort(port);
    }

    @Test(priority = 5,enabled = true,dependsOnMethods = "Verify_whether_Smart_Plug_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen")
    public void Verify_whether_SMART_PLUG_can_be_onboarded_successfully_using_JioHome_app(){
        myHome.onboardDevice("E8:DB:84:02:D0:DE","AirFiber-JP-Restricted","Qazxswedc","Entire House","SMART PLUG");
    }

    @Test(priority = 6,enabled = false,dependsOnMethods = "Verify_whether_SMART_PLUG_can_be_onboarded_successfully_using_JioHome_app")
    public void Verify_whether_Smart_Plug_can_be_Deleted_successfully_using_JioHome_app(){
        myHome.deleteDevice("SMART PLUG");
    }

    @Test(priority = 7,enabled = true)
    public void Verify_whether_Smart_LED_Driver_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen(){
        iotDeviceOnboardingMethods.powerCycles(port,5,8,"ON",1000);
        myHome.isIOTDeviceScanned("58:CF:79:73:7D:AE");
        iotDeviceOnboardingMethods.closePort(port);
    }

    @Test(priority = 8,enabled = true,dependsOnMethods = "Verify_whether_Smart_LED_Driver_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen")
    public void Verify_whether_Smart_LED_Driver_can_be_onboarded_successfully_using_JioHome_app(){
        myHome.onboardDevice("58:CF:79:73:7D:AE","AirFiber-JP-Restricted","Qazxswedc","Entire House","SMART LED DRIVER");
    }

    @Test(priority = 9,enabled = false,dependsOnMethods = "Verify_whether_Smart_LED_Driver_can_be_onboarded_successfully_using_JioHome_app")
    public void Verify_whether_Smart_LED_Driver_can_be_Deleted_successfully_using_JioHome_app(){
        myHome.deleteDevice("SMART LED DRIVER");
    }

    @Test(priority = 10,enabled = true)
    public void Verify_whether_Smart_IR_Baster_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen(){
        iotDeviceOnboardingMethods.powerCycles(port,5,9,"ON",1000);
        myHome.isIOTDeviceScanned("C8:2B:96:90:78:1E");
        iotDeviceOnboardingMethods.closePort(port);
    }

    @Test(priority = 11,enabled = true,dependsOnMethods = "Verify_whether_Smart_IR_Baster_can_be_kept_into_Inclusion_mode_and_is_being_scanned_successfully_at_ADD_DEVICE_screen")
    public void Verify_whether_Smart_IR_Baster_can_be_onboarded_successfully_using_JioHome_app(){
        myHome.onboardDevice("C8:2B:96:90:78:1E","AirFiber-JP-Restricted","Qazxswedc","Entire House","SMART IR BLASTER");
    }

    @Test(priority = 12,enabled = false,dependsOnMethods = "Verify_whether_Smart_IR_Baster_can_be_onboarded_successfully_using_JioHome_app")
    public void Verify_whether_Smart_IR_Baster_can_be_Deleted_successfully_using_JioHome_app(){
        myHome.deleteDevice("SMART IR BLASTER");
    }
}
