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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_001_VerifyLoginPageUITest extends TestBase {
    private static final Logger log = LogManager.getLogger(TC_001_VerifyLoginPageUITest.class);

    LoginPage loginPage;
    UserSignin userSignin;
    SubjectSignin subjectSignin;

    static final String TCNAME = "TC_001_Verify the login page ui components";

    public TC_001_VerifyLoginPageUITest(){
        super(); //call super class constructor
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
    }

    @Test(priority = 1, description = "Verify all the components are showing in the login page")
    @Severity(SeverityLevel.NORMAL)
    @Description("tc desc - Verify all the components are showing in the login page")
    @Story("Story name : to check login pg title")

    public void validateLoginPageUITest(){

        log.info("log - validate Login Page Title");
        Assert.assertEquals(loginPage.validateLoginPageTitle(), "Clinical Trial Outcome Assessment",
                "Step 1 : Page title is not matching");
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "Step 1 - Page title verification");

        log.info("log - validate Signin Text");
        Assert.assertTrue(loginPage.validateSigninText(), "Sign in text is not showing");

        log.info("log - validate user Login Link");
        Assert.assertTrue(loginPage.userLoginLink(), "Login as User option is not showing");

        log.info("log - validate subject Login Link");
        Assert.assertTrue(loginPage.subjectLoginLink(), "Login as Subject option is not showing");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
