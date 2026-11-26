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

    private void step(int stepNo, String description) {
        log.info("Step {} - {}", stepNo, description);
    }

    @BeforeMethod
    public void setUp(){
        intialization();
        loginPage = new LoginPage();
        loginPage.clickUserLogin();
        userSignin = new UserSignin();
    }

    @Test(priority = 1)
    public void validateUserLoginPageUITest() throws InterruptedException {

        step(1, "Verify Sign in Text is displayed");
        Assert.assertTrue(userSignin.isSigninTextDisplayed(), "Signin text is not displayed");
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "User login page screenshot");

        step(2, "Verify userName field is displayed");
        Assert.assertTrue(userSignin.isUsernameDisplayed(), "userName field is not displayed");

        step(3, "Verify password field is displayed");
        Assert.assertTrue(userSignin.isPasswordDisplayed(), "password field is not displayed");

        step(4, "Verify signin button is displayed");
        Assert.assertTrue(userSignin.isSubmitBtnDisplayed(), "signin button is not displayed");

        step(5, "Verify forgot password button is displayed");
        Assert.assertTrue(userSignin.isForgotPwdDisplayed(), "forgot pwd link is not displayed");

        Thread.sleep(2000);

        step(6, "Click on the back to sign in button");
        userSignin.clickGoBack();

        step(7, "Verify user is redirected to the Signin page");
        Assert.assertTrue(loginPage.userLoginLink(), "user login option is not showing");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
