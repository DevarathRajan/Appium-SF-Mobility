package android.tests;

import android.pages.signUpPage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.time.Duration;

public class userSignUP extends baseTest {
    @Test
    public void signup() throws MalformedURLException {
////        scrollUtil scroll = new scrollUtil(driver);
////        scroll.scrollToText("My Account").click();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(5000));
//        //clicking on my account:
//        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.selfdrive.application:id/ll_my_account"))).click();
//        //New user signup page opens up
//        WebElement newUSer = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.id("com.selfdrive.application:id/tv_new_user_sign_in")));
//        Assert.assertTrue(newUSer.isDisplayed());
//        if (newUSer.isDisplayed()){
//            System.out.println("New user is displayed");
//            newUSer.click();
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.selfdrive.application:id/etFirstName\")"))).sendKeys(testData.getProperty("firstName"));
//            System.out.println("Loaded firstname = " + testData.getProperty("firstName"));
//            driver.findElement(AppiumBy.id("com.selfdrive.application:id/edtLastName")).sendKeys(testData.getProperty("lastName"));
//            System.out.println("Loaded lastname = " + testData.getProperty("lastName"));
//            WebElement gender = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"com.selfdrive.application:id/rbMr\")"));
//            gender.click();
//            System.out.println("Gender selected moving to assertions");
//            Assert.assertTrue(gender.getAttribute("checked").equals("true"));
//            if (!gender.isSelected()){
//                System.out.println("Gender not selected");
//            }
//            System.out.println("Loading country code");
//            driver.findElement(AppiumBy.id("com.selfdrive.application:id/edtCountryCodeSignUp")).sendKeys(testData.getProperty("countryCode"));
//            System.out.println("Loaded country code = " + testData.getProperty("countryCode"));
//            driver.findElement(AppiumBy.id("com.selfdrive.application:id/edtMobileNumberSignUp")).sendKeys(testData.getProperty("phoneNumber"));
//            System.out.println("Loaded Mobile phone = " + testData.getProperty("mobileNumber"));
//            driver.findElement(AppiumBy.id("com.selfdrive.application:id/etEmailId")).sendKeys(testData.getProperty("email"));
//            System.out.println("Loaded email = " + testData.getProperty("email"));
//            driver.findElement(AppiumBy.id("com.selfdrive.application:id/etDate")).sendKeys(testData.getProperty("dateOfBirth"));
//            System.out.println("Loaded DOB = " + testData.getProperty("dateOfBirth"));
//            WebElement TnC= driver.findElement(AppiumBy.id("com.selfdrive.application:id/cbTermsAndConditon"));
//            TnC.click();
//            Assert.assertTrue(TnC.getAttribute("checked").equals("true"));
//            WebElement alerts = driver.findElement(AppiumBy.id("com.selfdrive.application:id/checkboxNotification"));
//            alerts.click();
////            Assert.assertTrue(alerts.getAttribute("checked").equals("true"));
//
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.selfdrive.application:id/btnNext"))).click();
//
////            WebElement sfLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator("com.selfdrive.application:id/imgSelfdriveLogo")));
////            Assert.assertTrue(sfLogo.isDisplayed());
//        }
//        else {
//            System.out.println("No signup screen");
//        }

        signUpPage signUp  = new signUpPage(driver);
        signUp.newSignUp();
        Assert.assertTrue(signUp.isNewUserVisible(),"Not visible");
        signUp.clickNewUser();
        signUp.setFirstName(testData.getProperty("firstName"));
        signUp.setLastName(testData.getProperty("lastName"));
        signUp.setGender();
        Assert.assertTrue(signUp.genderCheck(), "not Selected");
        signUp.setCountryCode(testData.getProperty("countryCode"));
        signUp.setMobileNumber(testData.getProperty("phoneNumber"));
        signUp.setEmailId(testData.getProperty("email"));
        signUp.setDateOfBirth(testData.getProperty("dateOfBirth"));
        signUp.clickTnc();
        Assert.assertTrue(signUp.tncCheck(), "not checked");
        signUp.enableAlerts();
        signUp.clickNextButton();

    }
}
