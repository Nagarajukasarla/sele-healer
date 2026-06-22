package com.nag.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initializeDriver() {
        driver.set(new ChromeDriver());
    }

    public static WebDriver get() {
        return driver.get();
    }

    public static void remove() {
        driver.get().quit();
        driver.remove();
    }
}
