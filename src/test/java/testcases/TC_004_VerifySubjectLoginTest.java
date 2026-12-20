package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.StudiesPage;
import com.clinicaltrail.pages.SubjectSignin;
import com.clinicaltrail.util.ExcelUtil1;
import com.clinicaltrail.util.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_004_VerifySubjectLoginTest extends TestBase {
    private static final Logger log = LogManager.getLogger(TC_004_VerifySubjectLoginTest.class);

    LoginPage loginPage;
    SubjectSignin subjectSignin;
    StudiesPage studiesPage;

    static final String TCNAME = "TC_004_VerifySubjectLoginTest";

    public TC_004_VerifySubjectLoginTest(){
        super();
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
    }

    @Test
    public void verifySubjectLoginTest(){

        log.info("Click on Login as Subject");
        loginPage.clickSubjectLogin();
        subjectSignin = new SubjectSignin();

        log.info("Read the Subject email and password");
        String username = ExcelUtil1.getCellData("Subject", "Username", 2);
        String password = ExcelUtil1.getCellData("Subject", "Password", 2);

        log.info("Enter Subject email and password");
        subjectSignin.enterUsername(username);
        subjectSignin.enterPassword(password);

        log.info("Click on Signin");
        subjectSignin.clickSignin();

        log.info("Verify 'Your Studies' text is shown in the page");
        studiesPage = new StudiesPage();
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "step5_your_studies");
        Assert.assertTrue(studiesPage.isYourStudiesDisplayed(), "'Your Studies' text is not displayed");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
