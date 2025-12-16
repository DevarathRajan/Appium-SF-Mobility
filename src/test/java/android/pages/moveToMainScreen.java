package android.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class moveToMainScreen {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public moveToMainScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }
//    Elements
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_button\")")
    private WebElement allowNotifications;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\")")
    private WebElement allowLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(9)")
    private WebElement abuDhabiLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(10)")
    private WebElement dubaiiLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(11)\"")
    private WebElement sharjahLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\\\"Expand\\\").instance(1)")
    private WebElement qatarLocation;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\\\"android.view.View\\\").instance(13)")
    private WebElement dohaLocation;

// Actions

    public void acceptNotification(){
        wait.until(ExpectedConditions.visibilityOf(allowNotifications)).click();
    }
    public void acceptLocation(){
        wait.until(ExpectedConditions.visibilityOf(allowLocation)).click();
    }
    public void selectLocation(){
        wait.until(ExpectedConditions.visibilityOf(abuDhabiLocation)).click();
    }

    // Combined startup flow
    public void combinedFlow(){
        try {
            acceptNotification();
        } catch (Exception ignored) {}
        try {
            acceptLocation();
        } catch (Exception ignored) {}
        try {
            selectLocation();
        } catch (Exception ignored) {}
    }
}
