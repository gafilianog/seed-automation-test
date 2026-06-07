package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.10
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.CartLocator;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage extends BasePage {

    public CartPage(AndroidDriver driver) {
        super(
            driver,
            CartLocator.TXT_PAGE_TITLE
        );
    }

    public void proceedToCheckout() {
        click(CartLocator.BTN_PROCEED);
    }
}
