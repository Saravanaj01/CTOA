package com.clinicaltrail.util;

import org.testng.ITestResult;
import org.testng.IRetryAnalyzer;

public class RetryAnalyser implements IRetryAnalyzer{
    int counter = 0;
    int retryLimit = 1;

    public boolean retry(ITestResult result){
        if(counter < retryLimit){
            counter++;
            return true;
        }
        return false;
    }
}
