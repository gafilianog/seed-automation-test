package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 16.51
 * @project seed-automation-test
 */


import dev.gafilianog.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected AndroidDriver driver;
    protected WebDriverWait wait;
    private final By pageIndicator;

    public BasePage(AndroidDriver driver, By pageIndicator) {
        this.driver = driver;
        this.wait   = new WebDriverWait(
            driver,
            Duration.ofSeconds(
                Long.parseLong(ConfigReader.get("android.timeout"))
            )
        );
        this.pageIndicator = pageIndicator;
    }

    public boolean isPageLoaded() {
        waitForVisible(pageIndicator);
        return isDisplayed(pageIndicator);
    }

    public void waitUntilLoaded() {
        assertElementPresent(pageIndicator,
            this.getClass().getSimpleName() + " did not load in time"
        );
    }

    protected void assertElementPresent(By locator, String message) {
        waitForVisible(locator);
        if (!isDisplayed(locator)) {
            throw new IllegalStateException(message);
        }
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        waitForVisible(locator).click();
    }

    protected void type(By locator, String text) {
        waitForVisible(locator).sendKeys(text);
    }

    protected boolean isDisplayed(By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}
