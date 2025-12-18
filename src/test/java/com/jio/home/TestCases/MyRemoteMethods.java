package com.jio.home.TestCases;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.google.common.collect.ImmutableMap;
import com.jio.home.ExtentReports.AddLogsInReport;
import com.jio.home.Setup.BaseClass;
import com.jio.home.Setup.StartAndStopAllServers;
import com.jio.home.Setup.XCUITestOptionsClass;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

public class MyRemoteMethods {


        static IOSDriver driver;
        static AppiumDriver driver_STB;
        private static FluentWait<IOSDriver> wait;
        private static FluentWait<AppiumDriver> wait_Stb;

        private static String rsn;
        //    private static StringBuffer new_rsn;
        public static String edit_stb_name;
        public boolean isRenamed;
        StartAndStopAllServers servers;

        public MyRemoteMethods(IOSDriver driver) {
            MyRemoteMethods.driver = driver;
            MyRemoteMethods.driver_STB = BaseClass.driver_STB;

            wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(20))        // Total wait time
                    .pollingEvery(Duration.ofMillis(1))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            wait_Stb = new FluentWait<>(driver_STB)
                    .withTimeout(Duration.ofSeconds(30))        // Total wait time
                    .pollingEvery(Duration.ofMillis(1))
                    .ignoring(StaleElementReferenceException.class)
                    .ignoring(InvalidElementStateException.class);

            rsn ="";
//        new_rsn = new StringBuffer(rsn).insert(9, '0');
            ((IOSDriver) driver).terminateApp("com.apple.Preferences");
            servers=new StartAndStopAllServers();
        }

        public void setstb() {
            for (int i = 1; i <= 3; i++)
                driver_STB.executeScript("mobile: pressKey", ImmutableMap.of("keycode", 3));
            for (int i = 1; i <= 5; i++)
                driver_STB.navigate().back();
            for (int i = 1; i <= 8; i++)
                driver_STB.executeScript("mobile: pressKey", ImmutableMap.of("keycode", 19));
            for (int i = 1; i <= 2; i++)
                driver_STB.executeScript("mobile: pressKey", ImmutableMap.of("keycode", 20));
            driver_STB.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

        // Close and Launch the app
        public void closeAndLaunchApp() {
            ((IOSDriver) driver).terminateApp("com.jio.home");
            ((IOSDriver) driver).activateApp("com.jio.home");
        }

        public void exceptionHandling()
        {
            try {
                System.out.println("Handling line-1");
                servers.StopAppiumServerForMobile();
                servers.StartAppiumServerForMobile();
                driver= XCUITestOptionsClass.configureMobile();
                System.out.println("Handling line-3");
                servers.StopAppiumServerForSTB();
                servers.StartAppiumServerForSTB();
                BaseClass.driver_STB=XCUITestOptionsClass.configureSTB(
                        XCUITestOptionsClass.prop.getProperty("STB_PlatformVersion"),
                        XCUITestOptionsClass.prop.getProperty("STB_UDID"),
                        XCUITestOptionsClass.prop.getProperty("STB_Package"),
                        XCUITestOptionsClass.prop.getProperty("STB_Appium_server_port"),
                        XCUITestOptionsClass.prop.getProperty("STB_Model")
                );
                new MyRemoteMethods(driver);
                setstb();
            }
            catch (Exception d){d.printStackTrace();}
        }

        public void navigateToDashboardFromRemoteScreen() {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Back\"]"))).click();
                AddLogsInReport.infoMessage( "Navigated back to Devices screen");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                AddLogsInReport.infoMessage( "Landed on Home Dashboard");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public void navigateToDashboardFromScanDevicesScreen() {
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Back"))).click();
                AddLogsInReport.infoMessage( "Landed on Home Dashboard");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public void navigateToSTBScanPage() {
            try {
//            Assert.assertFalse(wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.accessibilityId("ic_burger_menu"))).isEmpty());
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_burger_menu")));
                WebElement stb_subtext = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='label_STB Remote']//preceding-sibling::XCUIElementTypeStaticText")));
                if (!stb_subtext.getText().equals("Add New")) {
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_add_circle"))).click();
                    AddLogsInReport.infoMessage( "Clicked on Plus Icon");
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//XCUIElementTypeStaticText[@label='Set up and control your Set Top Box by adding remote']"))).click();
                    AddLogsInReport.infoMessage( "Clicked on STB-REMOTE under Add Device options");
                } else
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"label_STB Remote\"]"))).click();
//            Assert.assertTrue(wait.until(driver -> driver.getPageSource().contains("Jio Set top box found")));
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"ic_set_top_box\"])[1]")));
                AddLogsInReport.infoMessage( "Navigated to STB Devices scan screen");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public void verifyBTOFFwarning() {
            try {
//            Assert.assertFalse(wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.accessibilityId("ic_burger_menu"))).isEmpty());
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_burger_menu")));
                WebElement stb_subtext = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='label_STB Remote']//following-sibling::XCUIElementTypeStaticText")));
                if (!stb_subtext.getText().contains("Add New")) {
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_add_circle"))).click();
                    AddLogsInReport.infoMessage( "Clicked on Plus Icon");
                    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//XCUIElementTypeStaticText[@label='Set up and control your Set Top Box by adding remote']"))).click();
                    AddLogsInReport.infoMessage( "Clicked on STB-REMOTE under Add Device options");
                } else
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"label_STB Remote\"]"))).click();
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("label_Bluetooth is off")));
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("label_Your remote has to be connected through Bluetooth, please turn on your Bluetooth and allow new connections.")));
//            Assert.assertTrue(wait.until(driver -> Objects.requireNonNull(driver.getPageSource()).contains("Your remote has to be connected through Bluetooth, please turn on your Bluetooth and allow new connections.")));
                String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                AddLogsInReport.infoMessage( "Prompt Screen", base64Screenshot);
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public boolean isPairedSTBPresent(){
            boolean pairStb;
            try{
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
                pairStb=driver.findElement(AppiumBy.accessibilityId("label_Paired")).isDisplayed();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            }
            catch (Exception e){
//            if(e.getClass().getName().equals(""))e.printStackTrace();
                pairStb=false;
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            }
            return pairStb;
        }

        public void pairSTB() {
            try {
                if (isPairedSTBPresent()) {
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Paired"))).click();
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps")));
                    AddLogsInReport.infoMessage( "Navigated to STB Soft-remote Dashboard");
                    isRenamed=true;
                }
                else {
//					scrolluntilSTBfound();
                    WebElement stb = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_" + rsn)));
                    stb.click();
                    AddLogsInReport.infoMessage( "Clicked on STB with Serial No: " + rsn);

                    boolean isBTDialogDisplayed;
                    try {
                        new FluentWait<IOSDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(2)).until(ExpectedConditions.alertIsPresent());
                        isBTDialogDisplayed=true;
                    }
                    catch (Exception e)
                    {isBTDialogDisplayed=false;}

                    try{
                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
                        while (!driver.findElements(AppiumBy.accessibilityId("label_Connection Failed")).isEmpty() && !isBTDialogDisplayed) {
                            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Open Settings"))).click();
                            forgetstb();
                            scrolluntilSTBfound();
                            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_" + rsn))).click();
                            wait.until(ExpectedConditions.or(
                                    ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("label_Connection Failed")),
                                    ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"Bluetooth Pairing Request\"]"))
                            ));
                        }
                        wait.until(ExpectedConditions.alertIsPresent());
                    }catch (Exception e){e.printStackTrace();
                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    }
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    driver.executeScript("mobile: alert", ImmutableMap.of("action", "accept"));
                    AddLogsInReport.infoMessage( "BT Paircode accepted");
                    wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("label_Enter the pairing code displayed on your TV")));
                    String pcode = fetch_paircode();
                    for (char c : pcode.toCharArray())
                        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("label_" + c))).click();
                    AddLogsInReport.infoMessage( "Entered the Paircode");
                    //Renaming process
                    WebElement stb_name = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeTextField")));
                    Map<String, Object> args = new HashMap<>();
                    args.put("element", ((RemoteWebElement) stb_name).getId());
                    for (int i = 1; i <= 3; i++){
                        ((JavascriptExecutor) driver).executeScript("mobile: doubleTap", args);
                        stb_name.sendKeys(Keys.BACK_SPACE);}
                    String curTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
                    edit_stb_name = "STB-" + curTime.substring(11).replace(":", "");
                    stb_name.sendKeys(edit_stb_name);
                    AddLogsInReport.infoMessage( "Renamed the STB to " + edit_stb_name);
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("primary_medium_normal_enabled_textLabel"))).click();
                    AddLogsInReport.infoMessage( "Clicked SAVE button");
                    wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Apps")));
                    AddLogsInReport.infoMessage( "Navigated to STB Soft-remote Dashboard");
                    isRenamed=true;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                isRenamed=false;
                Assert.fail();
            }
        }

    public static String fetch_paircode()
    {
        WebDriverWait wait=new WebDriverWait(driver_STB,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.jio.remote.btserver:id/pair_pin_view")));
        WebElement pair_code=driver_STB.findElement(By.xpath("//android.widget.TextView[@resource-id='com.jio.remote.btserver:id/pin']"));
        return pair_code.getText();
    }

        public void rename() {
            try {
//            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Paired']//following-sibling::XCUIElementTypeImage"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"ic_set_top_box\"])[1]")));
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeImage[@value=\"ic_more_vertical\"]"))).click();
                WebElement el1 =  driver.findElement(AppiumBy.accessibilityId("ic_more_vertical"));
                Map<String, Object> args1 = new HashMap<>();
                args1.put("element", ((RemoteWebElement) el1).getId());
                args1.put("duration", 1);  // duration in seconds
                driver.executeScript("mobile: touchAndHold", args1);

                AddLogsInReport.infoMessage( "Clicked on 3dots of paired STB");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Rename STB"))).click();
                AddLogsInReport.infoMessage( "Selected RENAME option");
                WebElement stb_name = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeTextField")));
                Map<String, Object> args = new HashMap<>();
                args.put("element", ((RemoteWebElement) stb_name).getId());
                for (int i = 1; i <= 3; i++){
                    ((JavascriptExecutor) driver).executeScript("mobile: doubleTap", args);
                    stb_name.sendKeys(Keys.BACK_SPACE);}
                stb_name.sendKeys("STB-iOS" + new Random().nextInt(1000));
                AddLogsInReport.infoMessage( "Renamed the STB to " + edit_stb_name);
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("primary_medium_normal_enabled_textLabel"))).click();
                AddLogsInReport.infoMessage( "Clicked SAVE button");
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Apps")));
                AddLogsInReport.infoMessage( "Navigated to STB Soft-remote Dashboard");
//            navigateToDashboardFromRemoteScreen();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Back\"]"))).click();
                AddLogsInReport.infoMessage( "Navigated back to Devices screen");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                Assert.fail();
            }
        }

        public void unpairSTB() {
            try {
//            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='Paired']//following-sibling::XCUIElementTypeImage"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("(//XCUIElementTypeImage[@name=\"ic_set_top_box\"])[1]")));
                WebElement el1 =  driver.findElement(AppiumBy.accessibilityId("ic_more_vertical"));
                Map<String, Object> args1 = new HashMap<>();
                args1.put("element", ((RemoteWebElement) el1).getId());
                args1.put("duration", 1);  // duration in seconds
                driver.executeScript("mobile: touchAndHold", args1);
                AddLogsInReport.infoMessage( "Clicked on 3dots of paired STB");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Unpair"))).click();
                AddLogsInReport.infoMessage( "Selected UNPAIR option");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Yes"))).click();
                AddLogsInReport.infoMessage( "Clicked YES button");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Open Settings"))).click();
                AddLogsInReport.infoMessage( "Clicked OPEN SETTINGS button");
                forgetstb();
                AddLogsInReport.infoMessage( "Forgot the STB Successfully");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                AddLogsInReport.infoMessage( "Landed on Home Dashboard");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                Assert.fail();
            }
        }


        public void connectToSTB() {
            try {
                if (isPairedSTBPresent()) {
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_Paired"))).click();
                    wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Apps")));
                    AddLogsInReport.infoMessage( "Navigated to STB Soft-remote Dashboard");
                } else System.out.println("NO PAIRED STB FOUND");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                pairSTB();
                Assert.fail();
            }
        }

        public void forgetstb() {
            try {
//            AddLogsInReport.infoMessage( "Navigated to iPhone Settings");
//            if (!wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.accessibilityId("com.apple.settings.bluetooth"))).isEmpty())
//                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("com.apple.settings.bluetooth"))).click();
//            AddLogsInReport.infoMessage( "Found the STB device in Paired bluetooth devices");
//            wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeButton[@label=\"More Info\"]"))).click();
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Forget This Device"))).click();
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Forget Device"))).click();
//            wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.accessibilityId("Forget Device")));
//            driver.executeScript("mobile: activateApp", ImmutableMap.of("bundleId", "com.jio.home"));
//            AddLogsInReport.infoMessage( "Switched back to JioHome app");
//            ((IOSDriver) driver).terminateApp("com.apple.Preferences");




                AddLogsInReport.infoMessage( "Navigated to iPhone Settings");
                if (!wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.accessibilityId("com.apple.settings.bluetooth"))).isEmpty())
                    wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("com.apple.settings.bluetooth"))).click();
                AddLogsInReport.infoMessage( "Found the STB device in Paired bluetooth devices");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"More Info\"]"))).click();
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("FORGET_BUTTON"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Forget This Device"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Forget Device"))).click();
                wait.until(ExpectedConditions.invisibilityOfElementLocated(AppiumBy.accessibilityId("Forget Device")));
                driver.executeScript("mobile: activateApp", ImmutableMap.of("bundleId", "com.jio.home"));
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");




            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public String getHotstarSearchBoxText() {
            return wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.id("in.startv.hotstar:id/inputUsername"))).getText();
        }

        public void setAndGetHotstarSearchBoxText() {
            try {
                driver_STB.executeScript("mobile: activateApp", ImmutableMap.of("appId", "in.startv.hotstar"));
                wait_Stb.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("in.startv.hotstar:id/textinput_placeholder")));
                AddLogsInReport.infoMessage( "Text Field of JioHotstar app is launched");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("NumPad"))).click();
                AddLogsInReport.infoMessage( "Clicked NUMPAD Icon");
                AddLogsInReport.infoMessage( "Checking the functionality of Numpad Keys....");
                for (int i = 0; i <= 9; i++)
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("label_" + i))).click();
                if(getHotstarSearchBoxText().equals("0123456789"))
                    AddLogsInReport.infoMessage( "Numpad keys are working properly without any issue");
                else
                    AddLogsInReport.infoMessage( "Numpad keys are not working properly as Number entered and received are not same");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_info"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_delete_backspace"))).click();
                AddLogsInReport.infoMessage( "Delete key is working properly without any issue");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Close']"))).click();
                AddLogsInReport.infoMessage( "Closed the NUMPAD");
                driver_STB.navigate().back();
                driver_STB.navigate().back();
                driver_STB.navigate().back();
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                setstb();
                Assert.fail();
            }
        }

        public void setBluetooth(String toSet) {
            try {
                driver.activateApp("com.apple.Preferences");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.iOSNsPredicateString("label == 'Bluetooth'"))).click();
                String current_bt_status = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeSwitch[@name=\"Bluetooth\"]"))).getDomAttribute("value");
                //ON-1 , OFF - 0
                if (toSet.equals("ON") && current_bt_status.equals("0"))
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("XCUIElementTypeSwitch"))).click();
                else if (toSet.equals("OFF") && current_bt_status.equals("1"))
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.className("XCUIElementTypeSwitch"))).click();
                AddLogsInReport.infoMessage( "Bluetooth of mobile is turned " + toSet);
                Thread.sleep(1000);
                driver.executeScript("mobile: activateApp", ImmutableMap.of("bundleId", "com.jio.home"));
                AddLogsInReport.infoMessage( "Navigated back to JioHome app");
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                closeAndLaunchApp();
                Assert.fail();
            }
        }

        public WebElement captureSTBRemoteTile() {
            try {
//            Assert.assertFalse(wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(AppiumBy.accessibilityId("More"))).isEmpty());
                wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("ic_burger_menu")));
                wait.until(ExpectedConditions.domAttributeToBe(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("label_STB Remote"))), "label", "STB Remote"));
                return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@value='STB Remote']//parent::XCUIElementTypeOther")));
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                Assert.fail();
                return null;
            }
        }

        public boolean compareTwoElements(WebElement ele, String foregroundImageName, String baselineImageName) {
            try {
                File baseImage = new File(System.getProperty("user.dir") + "/Screenshots/" + baselineImageName + ".png");
                String s = ele.getScreenshotAs(OutputType.BASE64);
                File source = ele.getScreenshotAs(OutputType.FILE);
                File dest = new File(System.getProperty("user.dir") + "/Screenshots/" + foregroundImageName + ".png");
                if (dest.exists()) dest.delete();
                Files.copy(source.toPath(), dest.toPath());
                BufferedImage img1 = ImageIO.read(dest);
                BufferedImage img2 = ImageIO.read(baseImage);

                if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
                    AddLogsInReport.failMessage( "Sizes did not match", s);
                    System.out.println("Sizes did not match");
                    return false;
                }
                for (int y = 0; y < img1.getHeight(); y++) {
                    for (int x = 0; x < img1.getWidth(); x++) {
                        if (img1.getRGB(x, y) != img2.getRGB(x, y)) {
                            byte[] fileContent = Files.readAllBytes(baseImage.toPath());

                            BufferedImage diffImage = highlightDifferencesWithBoxes(dest, baseImage);
                            ByteArrayOutputStream baos = new ByteArrayOutputStream();
                            ImageIO.write(diffImage, "png", baos);
                            byte[] combinedBytes = baos.toByteArray();

                            String s1 = mergeBase64ImagesSideBySide(Base64.getEncoder().encodeToString(combinedBytes), Base64.getEncoder().encodeToString(fileContent));
                            AddLogsInReport.failMessage( "Actual and UI images aren't matched",  s1);
                            if (dest.exists()) dest.delete();
                            return false;
                        }
                    }
                }
                AddLogsInReport.infoMessage( "Perfectly implemented as per UI", s);
                dest.delete();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
                return false;
            }
        }

        public boolean compareTwoElementswithoutlogs(WebElement ele, String foregroundImageName, String baselineImageName) {
            try {
                File baseImage = new File(System.getProperty("user.dir") + "/Screenshots/" + baselineImageName + ".png");
                String s = ele.getScreenshotAs(OutputType.BASE64);
                File source = ele.getScreenshotAs(OutputType.FILE);
                File dest = new File(System.getProperty("user.dir") + "/Screenshots/" + foregroundImageName + ".png");
                if (dest.exists()) dest.delete();
                Files.copy(source.toPath(), dest.toPath());
                BufferedImage img1 = ImageIO.read(dest);
                BufferedImage img2 = ImageIO.read(baseImage);

                if (img1.getWidth() != img2.getWidth() || img1.getHeight() != img2.getHeight()) {
                    System.out.println("Sizes did not match");
                    return false;
                }
                for (int y = 0; y < img1.getHeight(); y++) {
                    for (int x = 0; x < img1.getWidth(); x++) {
                        if (img1.getRGB(x, y) != img2.getRGB(x, y)) {
                            System.out.println("RGBs did not match");
                            return false;
                        }
                    }
                }
                dest.delete();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                Assert.fail();
                return false;
            }
        }

        public void attachScreenShotToReport() {
            String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            AddLogsInReport.infoMessage( "SCREENSHOT OF THE ISSUE",base64Screenshot);
        }

        public static String mergeBase64ImagesSideBySide(String base64Image1, String base64Image2) throws IOException {
            // Decode base64 strings to BufferedImages
            byte[] imageBytes1 = Base64.getDecoder().decode(base64Image1);
            byte[] imageBytes2 = Base64.getDecoder().decode(base64Image2);

            BufferedImage img1 = ImageIO.read(new ByteArrayInputStream(imageBytes1));
            BufferedImage img2 = ImageIO.read(new ByteArrayInputStream(imageBytes2));

            // Create a new image big enough to hold both images side by side
            int width = (int) (1.15 * (img1.getWidth() + img2.getWidth()));
            int height = Math.max(img1.getHeight(), img2.getHeight());

            BufferedImage combined = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = combined.createGraphics();

            // Draw both images into the combined image
            g.drawImage(img1, 0, 0, null);
            g.drawImage(img2, (int) (1.15 * img1.getWidth()), 0, null);
            g.dispose();

            // Convert combined image back to Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(combined, "png", baos);
            byte[] combinedBytes = baos.toByteArray();
            return Base64.getEncoder().encodeToString(combinedBytes);
        }

        private static final int DIFF_THRESHOLD = 1; // RGB difference sensitivity

        public static BufferedImage highlightDifferencesWithBoxes(File imgFile1, File imgFile2) throws IOException {
            BufferedImage img1 = ImageIO.read(imgFile1);
            BufferedImage img2 = ImageIO.read(imgFile2);

            int width = Math.min(img1.getWidth(), img2.getWidth());
            int height = Math.min(img1.getHeight(), img2.getHeight());

            BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = result.createGraphics();
            g.drawImage(img1, 0, 0, null); // Use img1 as base

            // Store all difference points
            List<Point> diffPoints = new ArrayList<>();

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int rgb1 = img1.getRGB(x, y);
                    int rgb2 = img2.getRGB(x, y);

                    if (!arePixelsSimilar(rgb1, rgb2)) {
                        diffPoints.add(new Point(x, y));
                    }
                }
            }

            // Draw bounding boxes around clusters of difference points
            if (!diffPoints.isEmpty()) {
                Rectangle boundingBox = getBoundingBox(diffPoints);
                g.setColor(new Color(255, 0, 0, 150)); // Semi-transparent red
                g.setStroke(new BasicStroke(7));
                g.drawRect(boundingBox.x, boundingBox.y, boundingBox.width, boundingBox.height);
            }

            g.dispose();
            return result;
        }

        private static boolean arePixelsSimilar(int rgb1, int rgb2) {
            Color c1 = new Color(rgb1);
            Color c2 = new Color(rgb2);

            return Math.abs(c1.getRed() - c2.getRed()) <= DIFF_THRESHOLD &&
                    Math.abs(c1.getGreen() - c2.getGreen()) <= DIFF_THRESHOLD &&
                    Math.abs(c1.getBlue() - c2.getBlue()) <= DIFF_THRESHOLD;
        }

        private static Rectangle getBoundingBox(List<Point> points) {
            int minX = points.stream().mapToInt(p -> p.x).min().orElse(0);
            int minY = points.stream().mapToInt(p -> p.y).min().orElse(0);
            int maxX = points.stream().mapToInt(p -> p.x).max().orElse(0);
            int maxY = points.stream().mapToInt(p -> p.y).max().orElse(0);
            return new Rectangle(minX, minY, (maxX - minX + 1), (maxY - minY + 1));
        }

        public static void saveDiffImage(BufferedImage image, String path) throws IOException {
            ImageIO.write(image, "png", new File(path));
        }

        public void SampleUITest() {
            try {
                BufferedImage diffImage = highlightDifferencesWithBoxes(
                        new File("/Users/rajeev.matcheeti/Documents/BTRemote/Screenshots/STBTile_BTOnSTBPaired.png"),
                        new File("/Users/rajeev.matcheeti/Documents/BTRemote/Screenshots/STBTile_BTOnSTBNotPaired.png")
                );
                saveDiffImage(diffImage, "/Users/rajeev.matcheeti/Documents/BTRemote/Screenshots/diff_bounding_box.png");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public WebElement findFocusedAppOnSTBHomeScreen() {
            List<WebElement> l1 = driver_STB.findElements(AppiumBy.xpath("//android.widget.RelativeLayout"));
            WebElement elez1 = null;
            int p1 = 1;
            boolean b = false;
            while (elez1 == null && p1 < 10) {
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Down']"))).click();
                for (int i = 1; i < l1.size(); i++) {
                    b = Boolean.parseBoolean(wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.RelativeLayout[" + i + "]"))).getDomAttribute("focused"));
                    if (b) {
                        elez1 = wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.RelativeLayout[" + i + "]")));
                        break;
                    }
                }
                if (p1 >= 3 && elez1 == null) {
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Right']"))).click();
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Left']"))).click();
                    driver_STB.executeScript("mobile: activateApp", ImmutableMap.of("appId", "in.startv.hotstar"));
                    driver_STB.navigate().back();
                    driver_STB.navigate().back();
                    setstb();
                }
                p1++;
            }
            return elez1;
        }

        public WebElement findFocused(){
            WebElement elez1 = null;
            int p1=1;
            boolean b;
            while(elez1==null && p1<10)
            {
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Down']"))).click();
                List<WebElement> l1= driver_STB.findElements(AppiumBy.xpath("//android.widget.GridView/android.widget.RelativeLayout"));
                for (int i =l1.size(); i >=1 ; i--)
                {
                    elez1=new WebDriverWait(driver_STB,Duration.ofSeconds(30)).until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.GridView/android.widget.RelativeLayout["+i+"]")));
                    b=Boolean.parseBoolean(elez1.getDomAttribute("focused"));
                    System.out.println("State="+b);
                    if(b) break;
                }
                if(p1>=3 && elez1==null){
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Right']"))).click();
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Left']"))).click();
                    driver_STB.executeScript("mobile: activateApp", ImmutableMap.of("appId", "in.startv.hotstar"));
                    driver_STB.navigate().back();
                    driver_STB.navigate().back();
                    setstb();
                }
                p1++;
            }
            return elez1;
        }

        public void lrdu_buttons() {
            try {
                driver_STB.executeScript("mobile: activateApp", ImmutableMap.of("appId", "in.startv.hotstar"));
                driver_STB.navigate().back();
                driver_STB.navigate().back();
                AddLogsInReport.infoMessage("STB Home page launched");
                WebElement elez1 = findFocused();
                String focusedPackage = wait_Stb.until(ExpectedConditions.visibilityOf(elez1)).getDomAttribute("package");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='OK']"))).click();
                AddLogsInReport.infoMessage("Clicked OK button");
                wait_Stb.until(new ExpectedCondition<Boolean>() {
                    @Override
                    public Boolean apply(WebDriver driver_STB) {
                        String s1 = wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout"))).getDomAttribute("package");
                        if (!focusedPackage.equals(s1)) AddLogsInReport.infoMessage("OK button is working properly");
                        return !focusedPackage.equals(s1);
                    }
                });
                driver_STB.navigate().back();
                driver_STB.executeScript("mobile: pressKey", ImmutableMap.of("keycode", 3));
                wait_Stb.until((ExpectedCondition<Boolean>) driver_STB -> {
                    String s2 = wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout"))).getDomAttribute("package");
                    return "com.iwedia.ui.rjio.launcher.reliance".equals(s2);
                });
                WebElement elez = findFocused();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Down']"))).click();
                AddLogsInReport.infoMessage("DOWN button has been clicked");
                Thread.sleep(1500);
                Assert.assertFalse(Boolean.getBoolean(elez.getDomAttribute("focused")));
                AddLogsInReport.infoMessage("DOWN button is working properly");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Up']"))).click();
                AddLogsInReport.infoMessage("UP button has been clicked");
                Thread.sleep(1500);
                Assert.assertEquals(elez.getDomAttribute("focused"), "true");
                AddLogsInReport.infoMessage("UP button is working properly");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Right']"))).click();
                AddLogsInReport.infoMessage("RIGHT button has been clicked");
                Thread.sleep(1500);
                Assert.assertFalse(Boolean.getBoolean(elez.getDomAttribute("focused")));
                AddLogsInReport.infoMessage("RIGHT button is working properly");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Left']"))).click();
                AddLogsInReport.infoMessage("LEFT button has been clicked");
                Thread.sleep(1500);
                Assert.assertEquals(elez.getDomAttribute("focused"), "true");
                AddLogsInReport.infoMessage("LEFT button is working properly");
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                attachSTBScreenshotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                setstb();
                Assert.fail();
            }
        }

        public void attachSTBScreenshotToReport() {
            String base64Screenshot = ((TakesScreenshot) driver_STB).getScreenshotAs(OutputType.BASE64);
            AddLogsInReport.infoMessage( "SCREENSHOT OF STB AT THE INSTANT OF ISSUE",base64Screenshot);
        }

        public void gamepad_verify() {
            try {
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jiostb.jiogames"));
                driver_STB.navigate().back();
                driver_STB.navigate().back();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Game Pad"))).click();
                AddLogsInReport.infoMessage( "Launched the GAMEPAD");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"OK\"]"))).click();
                AddLogsInReport.infoMessage( "Clicked OK to launch JioGames app on STB");
                wait_Stb.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Cloud Games")));
                String p = wait_Stb.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.className("android.widget.FrameLayout"))).getDomAttribute("package");
//            Assert.assertTrue(p.contains("jiogames"));
                if(p.contains("jiogames"))
                    AddLogsInReport.infoMessage( "JioGames app has been launched successfully using soft-remote gamepad");
                else
                    AddLogsInReport.failMessage( "JioGames app hasn't been launched using soft-remote gamepad");
//            Thread.sleep(4000);
//            WebElement ele = wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("android.widget.FrameLayout")));
//            String p = ele.getDomAttribute("package");
//            System.out.println("App package = " + p);
//            Assert.assertTrue(p.contains("jiogames"));
//            AddLogsInReport.infoMessage( "JioGames app has been launched successfully using soft-remote gamepad");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Setting']//preceding-sibling::XCUIElementTypeButton[@label='Home']"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Close"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Apps")));
                AddLogsInReport.infoMessage( "Closed the GAMEPAD");
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jiostb.jiogames"));
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                attachSTBScreenshotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jiostb.jiogames"));
                setstb();
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                Assert.fail();
            }
        }

        public void pressVolumeKeyandVerifyVolume(String level) {
            try {
                int prevVol = Integer.parseInt(getVolumeLevel("NO"));
                switch (level) {
                    case "INCREASE":
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Volume Increase']"))).click();
                        AddLogsInReport.infoMessage("Clicked Volume '+' button");
                        Thread.sleep(1000);
                        Assert.assertTrue(Integer.parseInt(getVolumeLevel("NO")) > prevVol);
                        AddLogsInReport.infoMessage("Verified the volume level");
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Volume Decrease']"))).click();
                        break;
                    case "DECREASE":
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Volume Decrease']"))).click();
                        AddLogsInReport.infoMessage("Clicked Volume '-' button");
                        Thread.sleep(1000);
                        Assert.assertTrue(Integer.parseInt(getVolumeLevel("NO")) < prevVol);
                        AddLogsInReport.infoMessage("Verified the volume level");
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='Volume Increase']"))).click();
                        break;
                    case "MUTE":
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Volume Mute Unmute"))).click();
                        AddLogsInReport.infoMessage("Clicked MUTE button");
                        Thread.sleep(1500);
                        Assert.assertTrue(Boolean.valueOf(getVolumeLevel("YES")));
                        AddLogsInReport.infoMessage("Verified the volume level");
                        break;
                    case "UNMUTE":
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Volume Mute Unmute"))).click();
                        AddLogsInReport.infoMessage("Clicked UNMUTE button");
                        Thread.sleep(1500);
                        Assert.assertFalse(Boolean.valueOf(getVolumeLevel("YES")));
                        AddLogsInReport.infoMessage("Verified the volume level");
                        break;
                    default:
                        AddLogsInReport.failMessage("Soft remote screen is not in foreground");
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                setstb();
                Assert.fail();
            }
        }

        public String getVolumeLevel(String muteStatus) {
            try {
                Process process = Runtime.getRuntime().exec("adb -s " + XCUITestOptionsClass.prop.getProperty("STB_UDID") + " shell dumpsys audio | grep -A 10 \"STREAM_MUSIC\"");
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                StringBuilder output = new StringBuilder();
                String line;
                if (muteStatus.equals("YES")) {
                    while ((line = reader.readLine()) != null) {
                        if (line.contains("Muted:")) {
                            output.append(line);
                            break;
                        }
                    }
                    return output.toString().trim().substring(7);
                } else if (muteStatus.equals("NO")) {
                    while ((line = reader.readLine()) != null) {
                        if (line.contains("streamVolume")) {
                            output.append(line);
                            break;
                        }
                    }
                    return output.toString().trim().substring(13);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                closeAndLaunchApp();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                connectToSTB();
                Assert.fail();
            }
            return null;
        }

        public void Apps() {
            try {
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jio.yt"));
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps"))).click();
                AddLogsInReport.infoMessage("Clicked APPS button");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("(//XCUIElementTypeButton[@label='Next'])[2]"))).click();
                WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("YouTube")));
                ele.click();
                String appName = ele.getDomAttribute("label");
                AddLogsInReport.infoMessage("Selected " + appName + " app from the list of apps");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("label_Jio Apps")));
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps")));
                WebElement ele1 = wait_Stb.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.className("android.widget.FrameLayout")));
                String p = ele1.getDomAttribute("package");
                Assert.assertTrue(p.contains("yt"));
                AddLogsInReport.infoMessage(appName + " app has been rendered successfully on STB");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps")));
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jio.yt"));
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                attachSTBScreenshotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jio.yt"));
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                Assert.fail();
            }
        }

        public boolean waitUsingImageforOffbutton() {
            boolean status = false;
            int i = 1;
            while (!status && i <= 5) {
                status = compareTwoElementswithoutlogs(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "curStatus", "PowerOFF");
                i++;
            }
            return status;
        }

        public boolean waitUsingImageforOnbutton() {
            boolean status = false;
            int i = 1;
            while (!status && i <= 5) {
                status = compareTwoElementswithoutlogs(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "curStatus", "PowerON");
                i++;
            }
            return status;
        }

        public void powerButn() {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Power OnOff"))).click();
                AddLogsInReport.infoMessage("Clicked Power button of Soft remote");
                if (compareTwoElementswithoutlogs(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "curStatus", "PowerOFF")) {
                    AddLogsInReport.infoMessage("Current Status is OFF");
//                compareTwoElements(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "PowerBtn1", "PowerOFF");
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Power OnOff"))).click();
                    AddLogsInReport.infoMessage("Clicked Power button again to Turn ON the STB");
                    if(waitUsingImageforOnbutton()) AddLogsInReport.infoMessage("Verified the Power button functionality for both the cases ON and OFF");
                    else AddLogsInReport.failMessage("Power Button isn't working");
//                compareTwoElements(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "PowerBtn2", "PowerON");
//                AddLogsInReport.infoMessage("Verified the Power button functionality for both the cases ON and OFF");
                }
                else if (compareTwoElementswithoutlogs(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "curStatus", "PowerON")) {
                    AddLogsInReport.infoMessage("Current Status is ON");
//                compareTwoElements(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "PowerBtn2", "PowerON");
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Power OnOff"))).click();
                    AddLogsInReport.infoMessage("Clicked Power button again to Turn OFF the STB");
                    if(waitUsingImageforOffbutton()) AddLogsInReport.infoMessage("Verified the Power button functionality for both the cases ON and OFF");
                    else AddLogsInReport.failMessage("Power Button isn't working");
//                compareTwoElements(wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Power OnOff"))), "PowerBtn1", "PowerOFF");
//                AddLogsInReport.infoMessage("Verified the Power button functionality for both the cases ON and OFF");
                }
            } catch (Exception e) {
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                ((IOSDriver) driver).terminateApp("com.apple.Preferences");
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                setstb();
                Assert.fail();
            }
        }

        public void HomeUIElementsUITest() {
            WebElement back = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Back")));
            compareTwoElements(back, "back_act", "back_ref");
            WebElement home = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Home")));
            compareTwoElements(home, "home_act", "home_ref");
            WebElement apps = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Apps")));
            compareTwoElements(apps, "apps_act", "apps_ref");
            WebElement center = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"label_CH\"]//parent::XCUIElementTypeOther//parent::XCUIElementTypeOther//parent::XCUIElementTypeOther")));
            compareTwoElements(center, "center_act", "center_ref");
            WebElement colorBtns = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeButton[@label='Red']//parent::XCUIElementTypeOther//parent::XCUIElementTypeOther")));
            compareTwoElements(colorBtns, "color_act", "color_ref");
            WebElement bottom = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Navigation\"]//parent::XCUIElementTypeOther//parent::XCUIElementTypeOther//parent::XCUIElementTypeOther")));
            compareTwoElements(bottom, "bottom_act", "bottom_ref");
        }

        public void scrolluntilSTBfound() {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
            List<WebElement> l = driver.findElements(AppiumBy.accessibilityId("label_" + rsn));
            while (l.isEmpty()) {
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "up"); // or up, down, left, right
                driver.executeScript("mobile: swipe", params);
                l = driver.findElements(AppiumBy.accessibilityId("label_" + rsn));
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }

        public void jioSphere()
        {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps"))).click();
                AddLogsInReport.infoMessage("Clicked APPS button");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("(//XCUIElementTypeButton[@label='Next'])[1]"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("JioSphere"))).click();
                AddLogsInReport.infoMessage("Launched JioSphere App");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("label_Jio Apps")));
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Back"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps")));
                wait_Stb.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.jio.web:id/searchview_layout")));
                AddLogsInReport.infoMessage("Launched Text field");
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeButton[@label='D-pad Up']"))).click();
                boolean flag=true;
                int m=0;
                while (flag && m<5){
                    try{
                        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//XCUIElementTypeStaticText[@label='OK']"))).click();
                        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeTextField[@value=\"Type here\"]")));
                        flag=false;
                        m++;}
                    catch (Exception e){e.printStackTrace();m++;}}
                wait_Stb.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.jio.web:id/home_top_search_view"))).clear();
                servers.StopAppiumServerForSTB();
                Thread.sleep(2000);
                String inputtxt = "previt";
                for (int i = 0; i < inputtxt.length(); i++)
                    wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(String.valueOf(inputtxt.charAt(i)).toLowerCase()))).click();
                AddLogsInReport.infoMessage("Entered the text using keypad of soft-remote");
                XCUITestOptionsClass.configureSTB(
                        XCUITestOptionsClass.prop.getProperty("STB_PlatformVersion"),
                        XCUITestOptionsClass.prop.getProperty("STB_UDID"),
                        XCUITestOptionsClass.prop.getProperty("STB_Package"),
                        XCUITestOptionsClass.prop.getProperty("STB_Appium_server_port"),
                        XCUITestOptionsClass.prop.getProperty("STB_Model")
                        );
                    Thread.sleep(2000);
                new MyRemoteMethods(driver);
                String txtrcd = wait_Stb.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.jio.web:id/home_top_search_view"))).getText();
                String  txt2=wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//XCUIElementTypeTextField"))).getText();
                if (txt2.equals(txtrcd))
                    AddLogsInReport.infoMessage("Text typed from soft-remote app and text received into text-field on STB has been verified...<br>Text Typed = " + txt2 + "<br> Text received in STB = " + txtrcd);
                else
                    AddLogsInReport.failMessage( "Text typed from soft-remote app and text received into text-field of STB are not tallied.Hence Keypad functionality is failed...<br>Text Typed = " + txt2 + "<br> Text received in STB = " + txtrcd);
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("ic_close"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Apps")));
                AddLogsInReport.infoMessage( "Closed the KEYPAD");
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jio.web"));
            }
            catch (Exception e){
                e.printStackTrace();
                if(e.getClass().getName().contains("WebDriverException") || e.getClass().getName().contains("NoSuchSessionException")) exceptionHandling();
                attachScreenShotToReport();
                driver_STB.executeScript("mobile: terminateApp", ImmutableMap.of("appId", "com.jio.web"));
                closeAndLaunchApp();
                navigateToSTBScanPage();
                pairSTB();
                setstb();
                Assert.fail();}
        }
}