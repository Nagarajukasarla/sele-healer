package com.nag.pages;

import com.nag.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HomePage extends BasePage {

    private final By searchInput = By.xpath("//input[@data-testid='desktop-search-input']");
    private final By shopNowButton = By.xpath("//a[@data-testid='hero-vt-shop']");
    private final By viewAllButton = By.xpath("//a[@data-testid='view-all-new-arrivals']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchForProduct(String input) {
        WebElement searchElement = WaitUtils.waitForVisibility(searchInput, 3);
        searchElement.clear();
        searchElement.sendKeys(input);
        searchElement.sendKeys(Keys.ENTER);
    }

    public void clickOnShopNow() {
        WaitUtils.waitForClickable(shopNowButton, 3).click();
    }

    public void scrollToViewAllButton() {
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        WebElement viewAllButtonElement = WaitUtils.waitForVisibility(this.viewAllButton, 3);
        javascriptExecutor.executeScript("arguments[0].scrollIntoView({block: 'center'})", viewAllButtonElement);
//
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            System.out.println("Bla");
//        }

        Actions actions = new Actions(driver);
        actions.moveToElement(viewAllButtonElement)
                .pause(Duration.ofSeconds(2))
                .perform();
    }
}
