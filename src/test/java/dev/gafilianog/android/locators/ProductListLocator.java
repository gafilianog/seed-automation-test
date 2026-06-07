package dev.gafilianog.android.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.03
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public final class ProductListLocator {

    // TODO: Understand again why need constructor for public final class
    private ProductListLocator() {}

    public static final By TXT_PAGE_TITLE = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    public static final By CARD_PRODUCT = By.id("com.saucelabs.mydemoapp.android:id/productRV");
    public static final By BTN_SORT = By.id("com.saucelabs.mydemoapp.android:id/sortIV");
    public static final By BTN_HAMBURGER = By.id("com.saucelabs.mydemoapp.android:id/menuIV");
    public static final By MENU_LOGIN = By.xpath("//android.widget.TextView[@content-desc=\"Login Menu Item\"]");

    public static By CARD_PRODUCT_X(String product) {
        return By.xpath(String.format("//android.widget.TextView[@content-desc=\"Product Title\" and @text=\"%s\"]", product));
    }
}
