package dev.gafilianog.android.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.16
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public class CheckoutLocator {

    private CheckoutLocator() {}

    // Checkout
    public static final By TXT_PAGE_TITLE = By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV");
    public static final By ET_FULL_NAME = By.id("com.saucelabs.mydemoapp.android:id/fullNameET");
    public static final By ET_ADDRESS_1 = By.id("com.saucelabs.mydemoapp.android:id/address1ET");
    public static final By ET_ADDRESS_2 = By.id("com.saucelabs.mydemoapp.android:id/address2ET");
    public static final By ET_CITY = By.id("com.saucelabs.mydemoapp.android:id/cityET");
    public static final By ET_STATE = By.id("com.saucelabs.mydemoapp.android:id/stateET");
    public static final By ET_ZIP = By.id("com.saucelabs.mydemoapp.android:id/zipET");
    public static final By ET_COUNTRY = By.id("com.saucelabs.mydemoapp.android:id/countryET");
    public static final By BTN_CHECKOUT = By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    // Payment
    public static final By ET_NAME = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    public static final By ET_CARD = By.id("com.saucelabs.mydemoapp.android:id/cardNumberET");
    public static final By ET_CARD_EXP = By.id("com.saucelabs.mydemoapp.android:id/expirationDateET");
    public static final By ET_CARD_CVV = By.id("com.saucelabs.mydemoapp.android:id/securityCodeET");
    public static final By BTN_PAY = By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    // Review
    // Item
    public static final By TV_ITEM = By.id("com.saucelabs.mydemoapp.android:id/titleTV");
    public static final By TV_ITEM_PRICE = By.id("com.saucelabs.mydemoapp.android:id/priceTV");

    // BUYER
    public static final By TV_FULL_NAME = By.id("com.saucelabs.mydemoapp.android:id/fullNameTV");
    public static final By TV_ADDRESS = By.id("com.saucelabs.mydemoapp.android:id/addressTV");
    public static final By TV_CITY = By.id("com.saucelabs.mydemoapp.android:id/cityTV");

    // PAYMENT
    public static final By TV_CARD_NAME = By.id("com.saucelabs.mydemoapp.android:id/cardHolderTV");
    public static final By TV_CARD_NUMBER = By.id("com.saucelabs.mydemoapp.android:id/cardNumberTV");
    public static final By TV_SHIPPING_FEE = By.id("com.saucelabs.mydemoapp.android:id/amountTV");
    public static final By TV_TOTAL = By.id("com.saucelabs.mydemoapp.android:id/totalAmountTV");
    public static final By BTN_PLACE_ORDER = By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");

    // SUCCESS CHECKOUT
    public static final By TV_PURCHASE_SUCCESS = By.id("com.saucelabs.mydemoapp.android:id/completeTV");
    public static final By BTN_HOME = By.id("com.saucelabs.mydemoapp.android:id/shoopingBt");
}
