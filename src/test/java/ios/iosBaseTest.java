package ios;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class iosBaseTest {
    public static IOSDriver driver;
    public static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723/";
    protected Properties testData = new Properties();
    public static final String APP_PATH = System.getProperty("user.dir")+"/apps/ios/app.ipa";

    @BeforeClass
    public void setup() throws MalformedURLException {

        XCUITestOptions dc =  new XCUITestOptions();
        dc.setPlatformName("IOS");
        dc.setAutomationName("XCUITest");
        dc.setDeviceName("iPhone 15 Pro");
        dc.setPlatformVersion("17.4");
        dc.setBundleId("com.yourcompany.yourapp"); //if the app is installed
//        dc.setApp(APP_PATH);// if the app is on your test directory
        dc.setUdid(System.getenv("UDID")); //-> if real device
        dc.setUseNewWDA(true);
        dc.setAutoAcceptAlerts(true); //--> automatically accepts alerts

        driver = new IOSDriver(new URL(APPIUM_SERVER_URL),dc);
        }

    public void setUpTestData(){
        try{
            FileInputStream fis = new FileInputStream("src/test/resources/userData.properties");
            testData.load(fis);
        }
    catch (Exception e){
        e.printStackTrace();
        }
    }

    @Test //Sample to get to the car selection page
    public void getToMainScreen (){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        //Notification permission
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_button\")"))).click();
        //Location Permission (Allow while using the app)
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\")"))).click();
        //Choosing location as Abu Dhabi
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(9)"))).click();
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
