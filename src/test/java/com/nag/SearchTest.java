package com.nag;

import com.nag.driver.DriverManager;
import com.nag.pages.HomePage;
import com.nag.providers.TestDataProvider;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setUp() {
        DriverManager.initializeDriver();
        driver = DriverManager.get();

        driver.get("https://shopcoecommerce.netlify.app");
        homePage = new HomePage(driver);
    }

    @AfterClass
    public void tearDown() {
        DriverManager.remove();
    }

    @Test(dataProvider = "productsData", dataProviderClass = TestDataProvider.class)
    public void searchProduct(JSONObject data) {
        String input = data.getString("input");
        homePage.searchForProduct(input);

    }

    @Test
    public void performScroll() {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("window.scrollBy(0, 1500)");
    }

    @Test
    public void performScrollToSpecificElement() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Bla");
        }
        homePage.scrollToViewAllButton();
    }
}
