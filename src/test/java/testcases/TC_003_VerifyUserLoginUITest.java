package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.UserSignin;
import com.clinicaltrail.util.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_003_VerifyUserLoginUITest extends TestBase {

    private static final Logger log = LogManager.getLogger(TC_003_VerifyUserLoginUITest.class);

    LoginPage loginPage;
    UserSignin userSignin;

    static final String TCNAME = "TC_003_Verify user login page ui components";

    public TC_003_VerifyUserLoginUITest(){
        super();
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
        loginPage.clickUserLogin();
        userSignin = new UserSignin();
    }

    @Test(priority = 1)
    public void validateUserLoginPageUITest() throws InterruptedException {

        log.info("Verify the sign in text");
        Assert.assertTrue(userSignin.isSigninTextDisplayed(), "Signin text is not displayed");
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "User login page screenshot");

        log.info("Verify the username text");
        Assert.assertTrue(userSignin.isUsernameDisplayed(), "userName field is not displayed");

        log.info("Verify the password text");
        Assert.assertTrue(userSignin.isPasswordDisplayed(), "password field is not displayed");

        log.info("Verify the submit button");
        Assert.assertTrue(userSignin.isSubmitBtnDisplayed(), "signin button is not displayed");

        log.info("Verify the forgot password link");
        Assert.assertTrue(userSignin.isForgotPwdDisplayed(), "forgot pwd link is not displayed");

        Thread.sleep(2000);

        userSignin.clickGoBack();

        log.info("Verify user is redirected to the Signin page");
        Assert.assertTrue(loginPage.userLoginLink(), "user login option is not showing");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
