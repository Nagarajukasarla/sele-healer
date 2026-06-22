package com.nag.utils;

import com.nag.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    public static WebElement waitForVisibility(By locator, int timeout) {
        return new WebDriverWait(DriverManager.get(), Duration.ofSeconds(timeout))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator, int timeout) {
        return new WebDriverWait(DriverManager.get(), Duration.ofSeconds(timeout))
                .until(ExpectedConditions.elementToBeClickable(locator));

    }


}

