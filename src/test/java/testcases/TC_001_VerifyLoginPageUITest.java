package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.SubjectSignin;
import com.clinicaltrail.pages.UserSignin;
import com.clinicaltrail.util.ScreenshotUtil;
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

    private void step(int stepNo, String description) {
        log.info("TC - "+TCNAME+" - Step {} - {}", stepNo, description);
    }

    @BeforeMethod
    public void setUp(){
        intialization();
        loginPage = new LoginPage();
    }

    @Test(priority = 1)
    public void validateLoginPageUITest(){
        step(1, "Verify the page title");
        Assert.assertEquals(loginPage.validateLoginPageTitle(), "Clinical Trial Outcome Assessment",
                "Step 1 : Page title is not matching");
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "Step 1 - Page title verification");

        step(2, "Verify Sign in text is displayed");
        Assert.assertTrue(loginPage.validateSigninText(), "Sign in text is not showing");

        step(3, "Verify the Login as User option");
        Assert.assertTrue(loginPage.userLoginLink(), "Login as User option is not showing");

        step(4, "Verify the Login as Subject option");
        Assert.assertTrue(loginPage.subjectLoginLink(), "Login as Subject option is not showing");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
