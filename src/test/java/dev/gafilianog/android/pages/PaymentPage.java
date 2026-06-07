package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.34
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.CheckoutLocator;
import io.appium.java_client.android.AndroidDriver;

public class PaymentPage extends BasePage {

    public PaymentPage(AndroidDriver driver) {
        super(
            driver,
            CheckoutLocator.TXT_PAGE_TITLE
        );
    }

    public void fillPaymentInfo(String name, String cardNumber,
        String expiry, String cvv) {
        type(CheckoutLocator.ET_NAME, name);
        type(CheckoutLocator.ET_CARD, cardNumber);
        type(CheckoutLocator.ET_CARD_EXP, expiry);
        type(CheckoutLocator.ET_CARD_CVV, cvv);
    }

    public void proceedToReview() {
        click(CheckoutLocator.BTN_PAY);
    }
}
