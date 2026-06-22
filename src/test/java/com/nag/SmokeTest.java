package com.nag;

import com.nag.driver.DriverManager;
import com.nag.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SmokeTest {
    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void loadPages() {
        homePage = new HomePage(driver);
    }

    @BeforeMethod
    public void setup() {
        DriverManager.initializeDriver();
        driver = DriverManager.get();
        driver.get("https://shopcoecommerce.netlify.app");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.remove();
    }

    @Test
    public void test1() {
        homePage.searchForProduct("Shirts for men");
    }

    @Test
    public void test2() {
        homePage.clickOnShopNow();
    }

}
