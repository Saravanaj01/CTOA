package com.clinicaltrail.base;

import com.clinicaltrail.util.ScreenshotUtil;
import com.clinicaltrail.util.WebDriverLogger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class TestBase {
    private static final Logger log = LogManager.getLogger(TestBase.class);

    public static WebDriver driver;
    public static Properties prop;

    public TestBase(){
        try{
            prop = new Properties();
            FileInputStream fis = new FileInputStream("E:/My Files/Clinical Trail Outcome Assessment-Automation/CTOA/src/main/java/com/clinicaltrail/config/config.properties");
            //E:/My Files/Clinical Trail Outcome Assessment-Automation/CTOA/src/main/java/com/clinicaltrail/config/config.properties
            prop.load(fis);

        }catch (FileNotFoundException e){
            log.error("config.properties not found", e);
        }catch (IOException e){
            log.error("Failed to read config.properties", e);
        }
    }

    public static void intialization(){
        String browserName = prop.getProperty("browser");
        log.info("Initializing browser: {}", browserName);

        if(browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("ie")) {
            driver = new EdgeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();
        } else {
            log.error("Invalid browser in config.properties: {}", browserName);
        }
        driver = new EventFiringDecorator<WebDriver>(new WebDriverLogger()).decorate(driver);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ScreenshotUtil.Page_Load_Timeout));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ScreenshotUtil.Implicit_Wait));

        log.info("Opening URL: {}", prop.getProperty("url"));
        driver.get(prop.getProperty("url"));
    }
}
