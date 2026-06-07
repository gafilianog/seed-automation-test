package dev.gafilianog.web.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 13.13
 * @project seed-automation-test
 */


import dev.gafilianog.web.locators.ProductLocator;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(
            driver,
            ProductLocator.BTN_BELI
        );
    }

    public boolean isProductPageLoaded(String product) {
        return isDisplayed(ProductLocator.TXT_PRODUCT_TITLE_X(product));
    }
}
