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

    private void step(int stepNo, String description) {
        log.info("Step {} - {}", stepNo, description);
    }

    @BeforeMethod
    public void setUp(){
        intialization();
        loginPage = new LoginPage();
    }

    @Test
    public void verifySubjectLoginTest(){

        step(1, "Access the url " + prop.getProperty("url"));

        step(2, "Click on Login as Subject");
        loginPage.clickSubjectLogin();
        subjectSignin = new SubjectSignin();

        step(3, "Read the Subject email and password and fill it");
        String username = ExcelUtil1.getCellData("Subject", "Username", 2);
        String password = ExcelUtil1.getCellData("Subject", "Password", 2);
        subjectSignin.enterUsername(username);
        subjectSignin.enterPassword(password);

        step(4, "Click on Signin");
        subjectSignin.clickSignin();

        step(5, "Verify 'Your Studies' text is shown in the page");
        studiesPage = new StudiesPage();
        ScreenshotUtil.captureScreenshot(driver, TCNAME, "step5_your_studies");
        Assert.assertTrue(studiesPage.isYourStudiesDisplayed(), "Step 5: 'Your Studies' text is not displayed");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
