package dev.gafilianog.web.locators;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 10.37
 * @project seed-automation-test
 */


import org.openqa.selenium.By;

public final class ExploreLocator {

    private ExploreLocator() {}

    public static final By TXT_TITLE_EXPLORE_PAGE = By.xpath("//div[contains(@class,'Title') and text() = 'Explore']");
    public static final By SEARCH_PRODUCT = By.xpath("//p[normalize-space()='Cari produk investasi']");
    public static final By INPUT_SEARCH_PRODUCT = By.xpath("//input[contains(@placeholder,'Cari produk')]");
    public static By CARD_PRODUCT_X(String product) {
        return By.xpath(String.format("//div[@data-symbol='%s']", product));
    }
}
