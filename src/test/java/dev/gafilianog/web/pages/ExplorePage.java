package dev.gafilianog.web.pages;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 10.05
 * @project seed-automation-test
 */


import dev.gafilianog.web.locators.ExploreLocator;
import org.openqa.selenium.WebDriver;

public class ExplorePage extends BasePage {

    public ExplorePage(WebDriver driver) {
        super(
            driver,
            ExploreLocator.TXT_TITLE_EXPLORE_PAGE
        );
    }

    public void searchProduct(String product) {
        click(ExploreLocator.SEARCH_PRODUCT);
        assertElementPresent(ExploreLocator.INPUT_SEARCH_PRODUCT, "Input search product not found — page may not be loaded properly");
        type(ExploreLocator.INPUT_SEARCH_PRODUCT, product);
    }

    public boolean isProductExists(String product) {
        return isDisplayed(ExploreLocator.CARD_PRODUCT_X(product));
    }

    public void openProductDetailPage(String product) {
        click(ExploreLocator.CARD_PRODUCT_X(product));
    }
}
