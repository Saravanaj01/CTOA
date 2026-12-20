package com.clinicaltrail.pages;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.util.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubjectSignin extends TestBase {
    private static final Logger log = LogManager.getLogger(SubjectSignin.class);

    //Page factory
    @FindBy(xpath = "//h2[normalize-space()='Subject sign in']")
    private WebElement subtitle;

    @FindBy(id = "login-identifier")
    private WebElement username;

    @FindBy(id = "login-password")
    private WebElement password;

    @FindBy(xpath = "//button[text()='Sign in']")
    private WebElement submitBtn;

    @FindBy(xpath = "//button[contains(.,'Forgot password')]")
    private WebElement forgotPwd;

    @FindBy(xpath = "//a[contains(.,'Back to sign in options')]")
    private WebElement goBack;

    public SubjectSignin(){
        PageFactory.initElements(driver, this);
    }

    //Actions:

    public boolean isSubtitleDisplayed(){
        try{
            new WebDriverWait(driver, Duration.ofSeconds(ScreenshotUtil.Implicit_Wait))
                    .ignoring(NoSuchElementException.class)
                    .until(ExpectedConditions.visibilityOf(subtitle));
            return true;
        }catch (TimeoutException e){
            return false;
        }
    }

    public boolean isUsernameDisplayed(){
        return username.isDisplayed();
    }

    public boolean isPasswordDisplayed(){
        return password.isDisplayed();
    }

    public boolean isSubmitBtnDisplayed(){
        return submitBtn.isDisplayed();
    }

    public boolean isForgotPwdDisplayed(){
        return forgotPwd.isDisplayed();
    }

    public void enterUsername(String value){
        log.info("log - Entering subject username");
        username.sendKeys(value);
    }

    public void enterPassword(String value){
        log.info("log - Entering subject password");
        password.sendKeys(value);
    }

    public void clickSignin(){
        log.info("log - Clicking 'Sign in' on Subject sign in page");
        submitBtn.click();
    }

    public void clickGoBack(){
        log.info("log - Clicking 'Back to sign in options' on Subject sign in page");
        goBack.click();
    }

}