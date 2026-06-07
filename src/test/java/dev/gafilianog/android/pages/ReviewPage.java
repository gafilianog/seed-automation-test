package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.38
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.CheckoutLocator;
import io.appium.java_client.android.AndroidDriver;

public class ReviewPage extends BasePage {

    public ReviewPage(AndroidDriver driver) {
        super(
            driver,
            CheckoutLocator.TXT_PAGE_TITLE
        );
    }

    private double parsePrice(String priceText) {
        return Double.parseDouble(
            priceText
                .trim()
                .replace("$", "")
                .replace(",", "")
        );
    }

    // item
    public String getItemName() {
        return waitForVisible(CheckoutLocator.TV_ITEM).getText();
    }

    public double getItemPrice() {
        scrollToTop();
        return parsePrice(
            waitForVisible(CheckoutLocator.TV_ITEM_PRICE).getText()
        );
    }

    // buyer info
    public String getFullName() {
        return waitForVisible(CheckoutLocator.TV_FULL_NAME).getText();
    }

    public String getAddress() {
        return waitForVisible(CheckoutLocator.TV_ADDRESS).getText();
    }

    public String getCity() {
        return waitForVisible(CheckoutLocator.TV_CITY).getText();
    }

    // payment info
    public String getCardName() {
        scrollToBottom();
        return waitForVisible(CheckoutLocator.TV_CARD_NAME).getText();
    }

    public String getCardNumber() {
        return waitForVisible(CheckoutLocator.TV_CARD_NUMBER).getText();
    }

    public double getShippingFee() {
        scrollToBottom();
        return parsePrice(
            waitForVisible(CheckoutLocator.TV_SHIPPING_FEE).getText()
        );
    }

    public double getTotal() {
        return parsePrice(
            waitForVisible(CheckoutLocator.TV_TOTAL).getText()
        );
    }

    public void placeOrder() {
        click(CheckoutLocator.BTN_PLACE_ORDER);
    }
}
