package dev.gafilianog.web.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 11.42
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public final class ProductLocator {

    public ProductLocator() {}

    // this "contains type headline" xpath will support Mutual Fund, Bond, and Stock product
    public static By TXT_PRODUCT_TITLE_X(String product) {
        return By.xpath(String.format("//div[contains(@type,'headline')]//div[text()='%s']", product));
    }

    public static final By BTN_BELI = By.xpath("//button[@data-content='Beli']");
}
