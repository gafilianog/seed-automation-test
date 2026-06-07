package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.41
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.CheckoutLocator;
import io.appium.java_client.android.AndroidDriver;

public class OrderSuccessPage extends BasePage {

    public OrderSuccessPage(AndroidDriver driver) {
        super(
            driver,
            CheckoutLocator.TV_PURCHASE_SUCCESS
        );
    }

    public void goBackHome() {
        click(CheckoutLocator.BTN_HOME);
    }
}
