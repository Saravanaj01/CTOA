package testcases;

import com.clinicaltrail.base.TestBase;
import com.clinicaltrail.pages.LoginPage;
import com.clinicaltrail.pages.StudiesPage;
import com.clinicaltrail.pages.SubjectSignin;
import com.clinicaltrail.util.ExcelUtil2;
import com.clinicaltrail.util.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_005_VerifySubjectLoginTest_DataProv extends TestBase {
    private static final Logger log = LogManager.getLogger(TC_005_VerifySubjectLoginTest_DataProv.class);

    LoginPage loginPage;
    SubjectSignin subjectSignin;
    StudiesPage studiesPage;

    static final String filePath = "./src/main/resources/TestData.xlsx";
    static final String sheetName = "Subject";

    static final String TCNAME = "TC_005_VerifySubjectLoginTest_DataProvider";

    public TC_005_VerifySubjectLoginTest_DataProv(){
        super();
    }

    private void step(int stepNo, String description) {
        log.info("Step {} - {}", stepNo, description);
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        Object[][] data = ExcelUtil2.readExcelData(filePath, sheetName);
        return data;
    }

    @BeforeMethod
    public void setUp(){
        initialization();
        loginPage = new LoginPage();
    }

    @Test(dataProvider = "getData")
    public void verifySubjectLoginTest(String username, String password){

        step(1, "Access the url " + prop.getProperty("url"));

        step(2, "Click on Login as Subject");
        loginPage.clickSubjectLogin();
        subjectSignin = new SubjectSignin();

        step(3, "Enter Subject email and password");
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
