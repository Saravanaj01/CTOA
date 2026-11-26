package com.clinicaltrail.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.events.WebDriverListener;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class WebDriverLogger implements WebDriverListener {

    private static final Logger log = LogManager.getLogger(WebDriverLogger.class);

    @Override
    public void beforeAnyCall(Object target, Method method, Object[] args) {
        log.debug("[WebDriver] {}.{} args={}",
                method.getDeclaringClass().getSimpleName(), method.getName(), maskArgs(method, args));
    }

    @Override
    public void afterAnyCall(Object target, Method method, Object[] args, Object result) {
        log.debug("[WebDriver] done {}", method.getName());
    }

    @Override
    public void onError(Object target, Method method, Object[] args, InvocationTargetException e) {
        log.error("[WebDriver] FAILED {} - {}", method.getName(), e.getTargetException().toString());
    }

    private String maskArgs(Method method, Object[] args) {
        if (args == null) {
            return "[]";
        }
        // Keep typed input (e.g. passwords) out of the logs and reports
        if (method.getName().equals("sendKeys")) {
            return "[****]";
        }
        return Arrays.toString(args);
    }
}
