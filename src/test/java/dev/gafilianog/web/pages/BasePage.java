package dev.gafilianog.web.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 10.05
 * @project seed-automation-test
 */


import dev.gafilianog.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected long timeout;
    protected WebDriverWait wait;
    private final By pageIndicator;

    public BasePage(WebDriver driver, By pageIndicator) {
        this.driver = driver;
        this.timeout = Long.parseLong(ConfigReader.get("web.timeout"));
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(timeout)
        );
        this.pageIndicator = pageIndicator;
    }

    public boolean isPageLoaded() {
        waitForVisible(pageIndicator);
        return isDisplayed(pageIndicator);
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

    public void navigateBack() {
        driver.navigate().back();
    }
}
