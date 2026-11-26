package com.clinicaltrail.pages;

import com.clinicaltrail.base.TestBase;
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

    public String validateLoginPageTitle(){
        return driver.getTitle();
    }

    public boolean validateSigninText(){
        return signInText.isDisplayed();
    }

    public boolean userLoginLink(){
        return userLogin.isDisplayed();
    }

    public boolean subjectLoginLink(){
        return subjectLogin.isDisplayed();
    }

    public void clickUserLogin(){
        log.info("Clicking 'Login as User'");
        userLogin.click();
    }

    public void clickSubjectLogin(){
        log.info("Clicking 'Login as Subject'");
        subjectLogin.click();
    }

    public void clickGoBack(){
        log.info("Clicking 'Back to sign in options'");
        WebElement goBack = driver.findElement(By.xpath("//a[contains(.,'Back to sign in options')]"));
        goBack.click();
    }

}
