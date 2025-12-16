package com.jio.home.PageObjectClasses;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class MyHomePOC {

        @AndroidFindBy(xpath = "//android.view.View[@content-desc='Notification Icon']//following-sibling::android.view.View")
        private WebElement notificationIconSibling;

        @AndroidFindBy(accessibility = "Add")
        private WebElement addButton;

        @AndroidFindBy(accessibility = "Add device")
        private WebElement addDeviceButton;

        @AndroidFindBy(accessibility = "Next")
        private WebElement nextButton;

        @AndroidFindBy(accessibility = "Try Again")
        private WebElement tryAgainButton;

        @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to WiFi network']")
        private WebElement addToWifiNetworkText;

        @AndroidFindBy(accessibility = "Connect")
        private WebElement connectButton;

        @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter WiFi password']")
        private WebElement enterWifiPasswordText;

        @AndroidFindBy(className = "android.widget.EditText")
        private WebElement editText;

        @AndroidFindBy(accessibility = "Save")
        private WebElement saveButton;

        @AndroidFindBy(xpath = "//android.widget.TextView[@text='Device added successfully']")
        private WebElement deviceAddedSuccessfullyText;

        @AndroidFindBy(accessibility = "View Device Controls")
        private WebElement viewDeviceControlsButton;

        @AndroidFindBy(accessibility = "Back")
        private WebElement backButton;

        @AndroidFindBy(accessibility = "More details")
        private WebElement moreDetailsButton;

        @AndroidFindBy(accessibility = "Delete Device")
        private WebElement deleteDeviceButton;

        @AndroidFindBy(accessibility = "Yes")
        private WebElement yesButton;

        // Getters and Setters

        public WebElement getNotificationIconSibling() {
            return notificationIconSibling;
        }

        public void setNotificationIconSibling(WebElement notificationIconSibling) {
            this.notificationIconSibling = notificationIconSibling;
        }

        public WebElement getAddButton() {
            return addButton;
        }

        public void setAddButton(WebElement addButton) {
            this.addButton = addButton;
        }

        public WebElement getAddDeviceButton() {
            return addDeviceButton;
        }

        public void setAddDeviceButton(WebElement addDeviceButton) {
            this.addDeviceButton = addDeviceButton;
        }

        public WebElement getNextButton() {
            return nextButton;
        }

        public void setNextButton(WebElement nextButton) {
            this.nextButton = nextButton;
        }

        public WebElement getTryAgainButton() {
            return tryAgainButton;
        }

        public void setTryAgainButton(WebElement tryAgainButton) {
            this.tryAgainButton = tryAgainButton;
        }

        public WebElement getAddToWifiNetworkText() {
            return addToWifiNetworkText;
        }

        public void setAddToWifiNetworkText(WebElement addToWifiNetworkText) {
            this.addToWifiNetworkText = addToWifiNetworkText;
        }

        public WebElement getConnectButton() {
            return connectButton;
        }

        public void setConnectButton(WebElement connectButton) {
            this.connectButton = connectButton;
        }

        public WebElement getEnterWifiPasswordText() {
            return enterWifiPasswordText;
        }

        public void setEnterWifiPasswordText(WebElement enterWifiPasswordText) {
            this.enterWifiPasswordText = enterWifiPasswordText;
        }

        public WebElement getEditText() {
            return editText;
        }

        public void setEditText(WebElement editText) {
            this.editText = editText;
        }

        public WebElement getSaveButton() {
            return saveButton;
        }

        public void setSaveButton(WebElement saveButton) {
            this.saveButton = saveButton;
        }

        public WebElement getDeviceAddedSuccessfullyText() {
            return deviceAddedSuccessfullyText;
        }

        public void setDeviceAddedSuccessfullyText(WebElement deviceAddedSuccessfullyText) {
            this.deviceAddedSuccessfullyText = deviceAddedSuccessfullyText;
        }

        public WebElement getViewDeviceControlsButton() {
            return viewDeviceControlsButton;
        }

        public void setViewDeviceControlsButton(WebElement viewDeviceControlsButton) {
            this.viewDeviceControlsButton = viewDeviceControlsButton;
        }

        public WebElement getBackButton() {
            return backButton;
        }

        public void setBackButton(WebElement backButton) {
            this.backButton = backButton;
        }

        public WebElement getMoreDetailsButton() {
            return moreDetailsButton;
        }

        public void setMoreDetailsButton(WebElement moreDetailsButton) {
            this.moreDetailsButton = moreDetailsButton;
        }

        public WebElement getDeleteDeviceButton() {
            return deleteDeviceButton;
        }

        public void setDeleteDeviceButton(WebElement deleteDeviceButton) {
            this.deleteDeviceButton = deleteDeviceButton;
        }

        public WebElement getYesButton() {
            return yesButton;
        }

        public void setYesButton(WebElement yesButton) {
            this.yesButton = yesButton;
        }
}