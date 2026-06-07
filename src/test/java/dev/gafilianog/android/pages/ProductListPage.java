package dev.gafilianog.android.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.10
 * @project seed-automation-test
 */


import dev.gafilianog.android.locators.ProductListLocator;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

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

    public void openSortOption() {
        click(ProductListLocator.BTN_SORT);
    }

    public void sortOption(String option) {
        click(ProductListLocator.OPTION_SORT_X(option));
    }

    public List<String> getProductNames() {
        List<WebElement> nameElements = driver.findElements(
            ProductListLocator.PRODUCT_NAME_LIST
        );

        return nameElements.stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        List<WebElement> priceElements = driver.findElements(
            ProductListLocator.PRODUCT_PRICE_LIST
        );

        return priceElements.stream()
            .map(e -> Double.parseDouble(
                e.getText().replace("$", "").trim()
            ))
            .collect(Collectors.toList());
    }
}
