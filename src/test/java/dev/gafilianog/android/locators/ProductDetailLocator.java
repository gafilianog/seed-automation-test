package dev.gafilianog.android.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.08
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public class ProductDetailLocator {

    private ProductDetailLocator() {}

    public static final By TV_PRODUCT_TITLE = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    public static final By BTN_ADD_TO_CART = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    public static final By BTN_QTY_PLUS = By.id("com.saucelabs.mydemoapp.android:id/plusIV");
    public static final By BTN_QTY_MINUS = By.id("com.saucelabs.mydemoapp.android:id/minusIV");
    public static final By TV_QTY = By.id("com.saucelabs.mydemoapp.android:id/noTV");

    public static By COLOR_X(String color) {
        return By.xpath(String.format("//android.widget.ImageView[@content-desc=\"%s color\"]", color));
    }

    public static final By BTN_CART = By.id("com.saucelabs.mydemoapp.android:id/cartIV");
}
