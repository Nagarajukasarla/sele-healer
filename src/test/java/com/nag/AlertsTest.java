package com.nag;

import com.nag.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AlertsTest {
    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        DriverManager.initializeDriver();
        driver = DriverManager.get();
    }

    @AfterClass
    public void tearDown() {
        DriverManager.remove();
    }

    @Test
    public void performAlertOperations() throws Exception {
        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");

        WebElement alertBoxButton = driver.findElement(By.id("alertBox"));

        alertBoxButton.click();

        Thread.sleep(2000);
        System.out.println("Output: " + driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
    }
}
