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
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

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

    protected void scrollToBottom() {
        scroll(0.8, 0.2);
    }

    protected void scrollToTop() {
        scroll(0.2, 0.8);
    }

    private void scroll(double startRatio, double endRatio) {
        int screenHeight = driver.manage().window().getSize().getHeight();
        int screenWidth  = driver.manage().window().getSize().getWidth();

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 0)
            .addAction(finger.createPointerMove(
                Duration.ZERO, PointerInput.Origin.viewport(),
                screenWidth / 2, (int)(screenHeight * startRatio)))
            .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            .addAction(finger.createPointerMove(
                Duration.ofMillis(600), PointerInput.Origin.viewport(),
                screenWidth / 2, (int)(screenHeight * endRatio)))
            .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
}
