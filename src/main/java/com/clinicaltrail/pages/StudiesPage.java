package com.clinicaltrail.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StudiesPage extends LoginPage{
    private static final Logger log = LogManager.getLogger(StudiesPage.class);

    //Page factory
    @FindBy(xpath = "//h1[normalize-space()='Your Studies']")
    WebElement yourStudiesTitle;

    public StudiesPage(){
        PageFactory.initElements(driver, this);
    }

    //Actions:

    public boolean isYourStudiesDisplayed(){
        log.info("Checking 'Your Studies' title is displayed");
        return yourStudiesTitle.isDisplayed();
    }
}
