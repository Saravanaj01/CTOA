package com.clinicaltrail.util;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {
    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);

    public static long Page_Load_Timeout = 20;
    public static long Implicit_Wait = 10;

    public static void captureScreenshot(WebDriver driver, String tcName, String screenshotName){
        try{
            Path dir = Paths.get("test-output", "screenshots", tcName);
            Files.createDirectories(dir);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dest = dir.resolve(screenshotName + "_" + System.currentTimeMillis() + ".png");
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            log.info("Screenshot saved: {}", dest.toAbsolutePath());

            // Attach the same image to the Allure report under the current test
            try (InputStream png = Files.newInputStream(dest)) {
                Allure.addAttachment(screenshotName, "image/png", png, "png");
            }

            /*

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String currentDir = System.getProperty("user.dir");
            FileUtils.copyFile(srcFile, newFile(currentDir+"/screenshots"+System.currentTimeMillis()+".png"));

             */
        }catch (Exception e){
            log.error("Could not capture screenshot: {}", e.getMessage(), e);
        }
    }
}
