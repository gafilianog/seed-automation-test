package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.10
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.ProductListLocator;
import io.appium.java_client.android.AndroidDriver;

public class ProductListPage extends BasePage {

    public ProductListPage(AndroidDriver driver) {
        super(
            driver,
            ProductListLocator.TXT_PAGE_TITLE
        );
    }

    public boolean isProductCardVisible() {
        return isDisplayed(ProductListLocator.CARD_PRODUCT);
    }

    public void navigateToLoginPage() {
        click(ProductListLocator.BTN_HAMBURGER);
        click(ProductListLocator.MENU_LOGIN);
    }

    public void openPdp(String product) {
        click(ProductListLocator.CARD_PRODUCT_X(product));
    }

    public void sortProduct() {
        click(ProductListLocator.BTN_SORT);
    }
}
