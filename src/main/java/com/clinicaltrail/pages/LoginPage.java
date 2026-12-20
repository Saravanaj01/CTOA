package com.clinicaltrail.pages;

import com.clinicaltrail.base.TestBase;

import io.qameta.allure.Step;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends TestBase {
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    //Page factory
    @FindBy(xpath = "//span[contains(text(),'Login as User')]")
    private WebElement userLogin;

    @FindBy(xpath = "//span[text()='Login as Subject']")
    private WebElement subjectLogin;

    @FindBy(xpath = "//h2[text()='Sign in']")
    private WebElement signInText;

    public LoginPage(){
        PageFactory.initElements(driver, this);
    }

    //Actions:

    @Step("validating the login page title")
    public String validateLoginPageTitle(){
        return driver.getTitle();
    }

    @Step("validating the sign in text")
    public boolean validateSigninText(){
        return signInText.isDisplayed();
    }

    @Step("validating the user login text")
    public boolean userLoginLink(){
        return userLogin.isDisplayed();
    }

    @Step("validating the subject login text")
    public boolean subjectLoginLink(){
        return subjectLogin.isDisplayed();
    }

    @Step("Click on user login")
    public void clickUserLogin(){
        log.info("log - Clicking 'Login as User'");
        userLogin.click();
    }

    @Step("Click on subject login")
    public void clickSubjectLogin(){
        log.info("log - Clicking 'Login as Subject'");
        subjectLogin.click();
    }

    @Step("Click on go back")
    public void clickGoBack(){
        log.info("log - Clicking 'Back to sign in options'");
        WebElement goBack = driver.findElement(By.xpath("//a[contains(.,'Back to sign in options')]"));
        goBack.click();
    }

}
