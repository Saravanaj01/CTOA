package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.SubjectSignin;
import com.clinicaltrail.pages.UserSignin;
import com.clinicaltrail.util.ScreenshotUtil;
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
        intialization();
        loginPage = new LoginPage();
    }

    @Test
    public void verifySignInPageUITest(){
        // 1-2. Url is opened in setUp; verify the page title
        step(1, "Open the url " + prop.getProperty("url"));
        step(2, "Verify the page title");
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step2_login_page");
        Assert.assertEquals(loginPage.validateLoginPageTitle(), "Clinical Trial Outcome Assessment",
                "Step 2: page title does not match");

        // 3-4. Verify both sign-in links are displayed
        step(3, "Verify the link 'Login as User'");
        Assert.assertTrue(loginPage.userLoginLink(), "Step 3: 'Login as User' link is not displayed");

        step(4, "Verify the link 'Login as Subject'");
        Assert.assertTrue(loginPage.subjectLoginLink(), "Step 4: 'Login as Subject' link is not displayed");

        // 5-6. Login as User opens the User sign in page; go back to sign in options
        step(5, "Click 'Login as User' and verify the User sign in page opens");
        loginPage.clickUserLogin();
        UserSignin userSignin = new UserSignin();
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step5_user_sign_in");
        Assert.assertTrue(userSignin.isUsernameDisplayed(), "Step 5: User sign in page did not open");

        step(6, "Click 'Back to sign in options' and verify the sign in page is shown");
        userSignin.clickGoBack();
        Assert.assertTrue(loginPage.userLoginLink(), "Step 6: did not return to sign in page from User sign in");

        // 7-8. Login as Subject opens the Subject sign in page; go back to sign in options
        step(7, "Click 'Login as Subject' and verify the Subject sign in page opens");
        loginPage.clickSubjectLogin();
        SubjectSignin subjectSignin = new SubjectSignin();
        ScreenshotUtil.captureScreenshot(driver, TC_NAME, "step7_subject_sign_in");
        Assert.assertTrue(subjectSignin.isSubtitleDisplayed(), "Step 7: Subject sign in page did not open");

        step(8, "Click 'Back to sign in options' and verify the sign in page is shown");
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

    private void step(int stepNo, String description){
        log.info("Step {}: {}", stepNo, description);
    }
}
