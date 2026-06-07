package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.10
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.ProductDetailLocator;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductDetailPage extends BasePage {

    public ProductDetailPage(AndroidDriver driver) {
        super(
            driver,
            ProductDetailLocator.TV_PRODUCT_TITLE
        );
    }

    public void selectColor(String color) {
        waitUntilLoaded();
        click(ProductDetailLocator.COLOR_X(color));
    }

    public void setQuantity(int quantity) {
        for (int i = 1; i < quantity; i++) {
            click(ProductDetailLocator.BTN_QTY_PLUS);
        }
    }

    public int getCurrentQuantity() {
        return Integer.parseInt(
            waitForVisible(ProductDetailLocator.TV_QTY).getText()
        );
    }

    public void addToCart() {
        click(ProductDetailLocator.BTN_ADD_TO_CART);
    }

    public void goToCart() {
        click(ProductDetailLocator.BTN_CART);
    }
}
