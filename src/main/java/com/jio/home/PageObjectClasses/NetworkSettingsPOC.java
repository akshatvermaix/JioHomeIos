package com.jio.home.PageObjectClasses;

import com.jio.home.ExtentReports.AddLogsInReport;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class NetworkSettingsPOC {

    IOSDriver driver;
    protected WebDriverWait wait;

    public NetworkSettingsPOC(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

   /*
   protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    */

    protected WebElement waitVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        return wait.until(d -> {
            try {
                WebElement el = d.findElement(locator);
                return el.isDisplayed() ? el : null;
            } catch (Exception e) {
                return null; // keep waiting
            }
        });
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void tap(By locator) {
        waitVisible(locator).click();
    }

    protected void scrollToElement(By locator, int maxSwipes, String direction) {
        int attempts = 0;
        while (attempts < maxSwipes && driver.findElements(locator).isEmpty()) {
            Map<String, Object> params = new HashMap<>();
            params.put("direction", direction == null ? "down" : direction);
            driver.executeScript("mobile: swipe", params);
            attempts++;
        }
    }

    protected void scrollIntoView(By locator) {
        scrollToElement(locator, 6, "down");
    }

    private final By tabHome = AppiumBy.accessibilityId("Home");
    private final By tabNetwork = AppiumBy.accessibilityId("Network");
    private final By tabMore = AppiumBy.accessibilityId("More");
    private final By routerIcon = AppiumBy.accessibilityId("ic_wifi_router");
    private final By rebootIcon = AppiumBy.accessibilityId("label_Reboot");
    private final By disableNetworkSecurity = AppiumBy.accessibilityId("label_Disable Network security?");

    private final By hdrMyWifi = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_My WiFi'`]");
    private final By nsTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Network Security'`]");
    private final By nsToggle = AppiumBy.iOSNsPredicateString("label == 'Toggle Switch'");
    private final By wifiTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_WiFi'`]");
    private final By wifiSsid = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_AirFiber-JP-Restricted'`]");
    private final By wifiSettings = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Settings'`]");
    private final By speedTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Speed Test'`]");
    private final By speedValue = AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND label ENDSWITH 'Mbps'");
    private final By devicesTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Devices'`]");
    private final By guestTitle = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Guest WiFi'`]");
    private final By actionReboot = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Reboot'`]");
    private final By actionDiag = AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'label_Run Diagnostics'`]");

    private final By routerSerialNo = AppiumBy.xpath("//XCUIElementTypeStaticText[@value='Serial Number']//following-sibling::XCUIElementTypeStaticText");
    private final By macAddress = AppiumBy.xpath("//XCUIElementTypeStaticText[@value='MAC Address']//following-sibling::XCUIElementTypeStaticText");
    private final By routerFirmware = AppiumBy.xpath("//XCUIElementTypeStaticText[@value='Firmware Version']//following-sibling::XCUIElementTypeStaticText");
    private final By networkStatusDashboard = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"label_Network\"]//following-sibling::XCUIElementTypeStaticText");
    private final By networkStatusOnDetailsScreen = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"label_FixedVoice Number\"]//following-sibling::XCUIElementTypeStaticText");

    @iOSXCUITFindBy(accessibility = "secondary_large_normal_enabled_textLabel")
    private WebElement saveBtn_sec_large;

    public WebElement getSaveBtnSecondaryLarge() {return saveBtn_sec_large;}

    public By getTabHomeLocator() {
        return tabHome;
    }

    public By getTabNetworkLocator() {
        return tabNetwork;
    }

    public By getTabMoreLocator() {
        return tabMore;
    }

    public By getMyWifiHeaderLocator() {
        return hdrMyWifi;
    }

    public By getNetworkSecurityTitleLocator() {
        return nsTitle;
    }

    public By getNetworkSecurityToggleLocator() {
        return nsToggle;
    }

    public By getWifiTitleLocator() {
        return wifiTitle;
    }

    public By getWifiSsidLocator() {
        return wifiSsid;
    }

    public By getWifiSettingsLocator() {
        return wifiSettings;
    }

    public By getSpeedTestTitleLocator() {
        return speedTitle;
    }

    public By getSpeedValueLocator() {
        return speedValue;
    }

    public By getDevicesTitleLocator() {
        return devicesTitle;
    }

    public By getGuestWifiTitleLocator() {
        return guestTitle;
    }

    public By getRebootActionLocator() {
        return actionReboot;
    }

    public By getRunDiagnosticsActionLocator() {
        return actionDiag;
    }

    public WebElement getTabHome() {
        return waitVisible(tabHome);
    }

    public WebElement getTabNetwork() {
        return waitVisible(tabNetwork);
    }

    public WebElement getTabMore() {
        return waitVisible(tabMore);
    }

    public WebElement getMyWifiHeader() {
        return waitVisible(hdrMyWifi);
    }

    public WebElement getNetworkSecurityTitle() {
        return waitVisible(nsTitle);
    }

    public WebElement getNetworkSecurityToggle() {
        return waitVisible(nsToggle);
    }

    public WebElement getWifiTitle() {
        return waitVisible(wifiTitle);
    }

    public WebElement getWifiSsid() {
        return waitVisible(wifiSsid);
    }

    public WebElement getWifiSettings() {
        return waitVisible(wifiSettings);
    }

    public WebElement getSpeedTestTitle() {
        return waitVisible(speedTitle);
    }

    public WebElement getSpeedValue() {
        return waitVisible(speedValue);
    }

    public WebElement getDevicesTitle() {
        return waitVisible(devicesTitle);
    }

    public WebElement getRebootIcon() {
        return waitVisible(rebootIcon);
    }

    public By getDisableNetworkSecurityLocator() {
        return disableNetworkSecurity;
    }

    public WebElement getGuestWifiTitle() {
        return waitVisible(guestTitle);
    }

    public WebElement getRouterIcon() {
        return waitVisible(routerIcon);
    }
    public WebElement getRouterSerialNumber() {
        return waitVisible(routerSerialNo);
    }
    public WebElement getRouterMac() {
        return waitVisible(macAddress);
    }
    public WebElement getRouterFirmware() {
        return waitVisible(routerFirmware);
    }
    public WebElement getNetworkStatusOnDashboard() {
        return waitVisible(networkStatusDashboard);
    }
    public WebElement getNetworkStatusOnDetailsPage() {
        return waitVisible(networkStatusOnDetailsScreen);
    }

    public boolean isOnNetworkTab() {
        return isDisplayed(tabNetwork);
    }

    public boolean isMyWifiHeaderVisible() {
        return isDisplayed(hdrMyWifi);
    }

    public boolean isNetworkSecurityToggleVisible() {
        return isDisplayed(nsToggle);
    }

    public boolean isWifiCardVisible() {
        return isDisplayed(wifiTitle);
    }

    public boolean isSpeedTestCardVisible() {
        return isDisplayed(speedTitle);
    }

    public boolean isDevicesCardVisible() {
        return isDisplayed(devicesTitle);
    }

    public boolean isGuestWifiCardVisible() {
        return isDisplayed(guestTitle);
    }

    public boolean isSerialNumberVisible() {
        return isDisplayed(routerSerialNo);
    }

    public NetworkSettingsPOC goToNetworkTab() {
        tap(tabNetwork);
        AddLogsInReport.infoMessage("Clicked on 'Network' option from bottom of the screen");
        return this;
    }

    public NetworkSettingsPOC goToHomeTab() {
        tap(tabHome);
        AddLogsInReport.infoMessage("Clicked on 'Home' option from bottom of the screen");
        return this;
    }

    public NetworkSettingsPOC goToMoreTab() {
        tap(tabMore);
        AddLogsInReport.infoMessage("Clicked on 'More' option from bottom of the screen");
        return this;
    }

    public NetworkSettingsPOC toggleNetworkSecurity() {
        tap(nsToggle);
        AddLogsInReport.infoMessage("Reversed the Toggle of Network Security button");
        return this;
    }

    public String getNetworkSecurityState() {
        return getNetworkSecurityToggle().getAttribute("value");
    }

    public String getWifiSsidText() {
        return getWifiSsid().getAttribute("label");
    }

    public NetworkSettingsPOC openWifiSettings() {
        tap(wifiSettings);
        return this;
    }

    public String getLastDownloadSpeedText() {
        return getSpeedValue().getAttribute("label");
    }

    public NetworkSettingsPOC tapReboot() {
        scrollIntoView(actionReboot);
        tap(actionReboot);
        return this;
    }

    public NetworkSettingsPOC tapRunDiagnostics() {
        scrollIntoView(actionDiag);
        tap(actionDiag);
        return this;
    }
}