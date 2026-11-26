package com.clinicaltrail.pages;

import com.clinicaltrail.base.TestBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserSignin extends TestBase {
    private static final Logger log = LogManager.getLogger(UserSignin.class);

    //Page factory
    @FindBy(xpath = "//h2[contains(text(),'User sign in')]")
    WebElement signinText;

    @FindBy(id="login-identifier")
    WebElement username;

    @FindBy(id="login-password")
    WebElement password;

    @FindBy(xpath = "//button[text()='Sign in']")
    WebElement submitBtn;

    @FindBy(xpath = "//button[contains(.,'Forgot password')]")
    WebElement forgotPwd;

    @FindBy(xpath = "//a[contains(.,'Back to sign in options')]")
    WebElement goBack;

    public UserSignin(){
        PageFactory.initElements(driver, this);
    }

    //Actions :

    public boolean isSigninTextDisplayed(){
        return signinText.isDisplayed();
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

    public void clickGoBack(){
        log.info("Clicking 'Back to sign in options' on User sign in page");
        goBack.click();
    }

}
