package android.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class signUpPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public signUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofMillis(5000));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //Elements
    @AndroidFindBy(id = "com.selfdrive.application:id/ll_my_account")
    private WebElement myAccount;

    @AndroidFindBy(id = "com.selfdrive.application:id/tv_new_user_sign_in")
    private WebElement newUSer;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.selfdrive.application:id/etFirstName\")")
    private WebElement firstName;

    @AndroidFindBy(id = "com.selfdrive.application:id/edtLastName")
    private WebElement lastName;

    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.selfdrive.application:id/rbMr\")")
    private WebElement gender;

    @AndroidFindBy(id="com.selfdrive.application:id/edtCountryCodeSignUp")
    private WebElement countryCode;

    @AndroidFindBy(id = "com.selfdrive.application:id/edtMobileNumberSignUp")
    private WebElement mobileNumber;

    @AndroidFindBy(id= "com.selfdrive.application:id/etEmailId")
    private WebElement emailId;

    @AndroidFindBy(id= "com.selfdrive.application:id/etDate")
    private WebElement dateOfBirth;

    @AndroidFindBy(id = "com.selfdrive.application:id/cbTermsAndConditon")
    private WebElement tnc;

    @AndroidFindBy(id="com.selfdrive.application:id/checkboxNotification")
    private WebElement checkAlert;

    @AndroidFindBy(id = "com.selfdrive.application:id/btnNext")
    private WebElement nextButton;
//    Actions

    public void newSignUp() throws MalformedURLException {
        wait.until(ExpectedConditions.visibilityOf(myAccount)).click();
    }

    public boolean isNewUserVisible(){
        return wait.until(ExpectedConditions.visibilityOf(newUSer)).isDisplayed();
    }

    public void clickNewUser() throws MalformedURLException {
        wait.until(ExpectedConditions.visibilityOf(newUSer)).click();
    }

    public void setFirstName(String value){
        wait.until(ExpectedConditions.elementToBeClickable(firstName)).sendKeys(value);

    }
    public void setLastName(String value){
        lastName.sendKeys(value);
    }

    public void setGender(){
        gender.click();
    }
    public boolean genderCheck(){
        return "true".equals(gender.getAttribute("checked"));
    }

    public void setCountryCode(String value){
        countryCode.sendKeys(value);
    }
    public void setMobileNumber(String value){
        mobileNumber.sendKeys(value);
    }
    public void setEmailId(String value){
        emailId.sendKeys(value);
    }
    public void setDateOfBirth(String value){
        dateOfBirth.sendKeys(value);
    }
    public void clickTnc(){
        tnc.click();
    }
    public boolean tncCheck(){
        return "true".equals(tnc.getAttribute("checked"));
    }
    public void enableAlerts(){
        checkAlert.click();
    }
    public void clickNextButton(){
        nextButton.click();
    }
}
