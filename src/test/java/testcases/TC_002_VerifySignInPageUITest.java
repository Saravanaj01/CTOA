package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.SubjectSignin;
import com.clinicaltrail.pages.UserSignin;
import com.clinicaltrail.util.ScreenshotUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_002_VerifySignInPageUITest extends TestBase {

    private static final Logger log = LogManager.getLogger(TC_002_VerifySignInPageUITest.class);
    static final String TC_NAME = "TC_002_VerifySignInPageUI";

    LoginPage loginPage;

    public TC_002_VerifySignInPageUITest(){
        super();
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
    }

    @Test(priority = 1, description = "Verify the sign in page title")
    @Severity(SeverityLevel.NORMAL)
    @Description("tc desc - Verify the sign in page title")
    @Story("Story name : to check sign in pg title")
    public void verifySignInPageUITest(){

        // step(1, "Open the url " + prop.getProperty("url"));
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step2_login_page");

        log.info("log - validate Login Page Title");
        Assert.assertEquals(loginPage.validateLoginPageTitle(), "Clinical Trial Outcome Assessment",
                "Step 2: page title does not match");

        log.info("log - validate User Login Link");
        Assert.assertTrue(loginPage.userLoginLink(), "Step 3: 'Login as User' link is not displayed");

        log.info("log - validate Subject Login Link");
        Assert.assertTrue(loginPage.subjectLoginLink(), "Step 4: 'Login as Subject' link is not displayed");

        loginPage.clickUserLogin();
        UserSignin userSignin = new UserSignin();
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step5_user_sign_in");

        log.info("log - verify username is displayed");
        Assert.assertTrue(userSignin.isUsernameDisplayed(), "Step 5: User sign in page did not open");

        log.info("log - Click go back link");
        userSignin.clickGoBack();
        Assert.assertTrue(loginPage.userLoginLink(), "Step 6: did not return to sign in page from User sign in");

        loginPage.clickSubjectLogin();
        SubjectSignin subjectSignin = new SubjectSignin();
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step7_subject_sign_in");

        log.info("log - Click go back link");
        Assert.assertTrue(subjectSignin.isSubtitleDisplayed(), "Step 7: Subject sign in page did not open");

        loginPage.clickGoBack();
        Assert.assertTrue(loginPage.subjectLoginLink(), "Step 8: did not return to sign in page from Subject sign in");
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus() == ITestResult.FAILURE && driver != null){
            ScreenshotUtil.captureScreenshot(driver, TC_NAME, result.getName() + "_failure");
        }
        driver.quit();
    }

}
