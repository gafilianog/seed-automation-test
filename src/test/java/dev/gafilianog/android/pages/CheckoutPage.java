package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.33
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.CheckoutLocator;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    public CheckoutPage(AndroidDriver driver) {
        super(
            driver,
            CheckoutLocator.TXT_PAGE_TITLE
        );
    }

    public void fillShippingInfo(String fullName, String address1, String address2,
        String city, String state, String zip, String country) {
        waitUntilLoaded();
        type(CheckoutLocator.ET_FULL_NAME, fullName);
        type(CheckoutLocator.ET_ADDRESS_1, address1);
        type(CheckoutLocator.ET_ADDRESS_2, address2);
        type(CheckoutLocator.ET_CITY, city);
        type(CheckoutLocator.ET_STATE, state);
        type(CheckoutLocator.ET_ZIP, zip);
        type(CheckoutLocator.ET_COUNTRY, country);
    }

    public void proceedToPayment() {
        click(CheckoutLocator.BTN_CHECKOUT);
    }
}
