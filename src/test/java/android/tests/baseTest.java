package android.tests;

import android.pages.moveToMainScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class baseTest {
    public AndroidDriver driver;
    public static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723/";
    protected Properties testData = new Properties();

    @BeforeClass

    public void setUp() throws MalformedURLException {
        setupTestData();
        // We cannot use desired capabilities as per W3c compliance if we are using appActivity and appPackage
//        DesiredCapabilities dc = new DesiredCapabilities();
//        dc.setCapability("platformName", "Android");
//        dc.setCapability("deviceName", "Android Emulator");
//        dc.setCapability("appium:automationName", "UiAutomator2");
//        dc.setCapability("appPackage", "com.selfdrive.application");
//        dc.setCapability("appActivity", "com.selfdrive.application.activities.SplashScreenActivity");
//        dc.setCapability("appium:newCommandTimeout", "3600");
//        dc.setCapability("appium:ensureWebviewsHavePages", true);
//        dc.setCapability("appium:nativeWebScreenshot", true);
//        dc.setCapability("appium:connectHardwareKeyboard", true);
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("Android Emulator");
        options.setAppPackage("com.selfdrive.application");
        options.setAppActivity("com.selfdrive.application.activities.SplashScreenActivity");
        options.setAutomationName("UiAutomator2");
//        options.setAutoGrantPermissions(true);
        options.setEnsureWebviewsHavePages(true);
        options.setNativeWebScreenshot(true);
        options.setNewCommandTimeout(Duration.ofSeconds(3600));
        options.setCapability("uiautomator2ServerLaunchTimeout", 120000);
        driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
    }
    public void setupTestData(){
        try{
            FileInputStream fis = new FileInputStream("src/test/resources/userData.properties");
            testData.load(fis);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("File not found");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
   @Test //Sample to get to the car selection page
    public void getToMainScreen (){
        moveToMainScreen startUp = new moveToMainScreen(driver);
startUp.combinedFlow();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
//        //Notification permission
//        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_button\")"))).click();
//        //Location Permission (Allow while using the app)
//       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\")"))).click();
//        //Choosing location as Abu Dhabi
//       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(9)"))).click();
//       Dubai location
//       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().className("android.view.View").instance(10)"))).click();
//       Sharjah location
//       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().className("android.view.View").instance(11)"))).click();
//       Qatar drop down
//       wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().description(\"Expand\").instance(1)"))).click();
//       Doha selection
//       wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(13)"))).click();


    }

    @AfterTest
    public void exit () throws MalformedURLException {
        driver.quit();
    }
}
