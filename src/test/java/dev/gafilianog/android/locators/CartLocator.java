package dev.gafilianog.android.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.09
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public class CartLocator {

    private CartLocator() {}

    public static final By TXT_PAGE_TITLE = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    public static final By BTN_PROCEED = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
}
