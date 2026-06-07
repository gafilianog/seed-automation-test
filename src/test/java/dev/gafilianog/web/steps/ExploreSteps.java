package dev.gafilianog.web.steps;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 10.35
 * @project seed-automation-test
 */

import dev.gafilianog.web.pages.ExplorePage;
import dev.gafilianog.web.pages.HomePage;
import dev.gafilianog.web.pages.ProductPage;
import dev.gafilianog.web.utils.WebDriverManager;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class ExploreSteps {

    private HomePage homePage;
    private ExplorePage explorePage;
    private ProductPage productPage;

    @Before("@web")
    public void setUp() {
        WebDriver driver = WebDriverManager.getDriver();
        homePage = new HomePage(driver);
        explorePage = new ExplorePage(driver);
        productPage = new ProductPage(driver);
    }


    @Given("user is logged in to Bibit web")
    public void userIsLoggedInToBibitWeb() {
        Assert.assertTrue("Home page is not loaded", homePage.isPageLoaded());
    }

    @When("user navigates to Explore page")
    public void userNavigatesToExplorePage() {
        homePage.navigateToExplore();
        Assert.assertTrue("Explore page is not loaded", explorePage.isPageLoaded());
    }

    // Will search EXACT string of product for now.
    // Need to modify xpath to support flexible product search result with contains()
    @And("user searches for {string}")
    public void userSearchesFor(String product) {
        explorePage.searchProduct(product);
    }

    @Then("search results for {string} should be displayed")
    public void searchResultsForShouldBeDisplayed(String product) {
        Assert.assertTrue("Product not found", explorePage.isProductExists(product));
    }

    @And("user can open product {string} detail page")
    public void userCanOpenProductDetailPage(String product) {
        explorePage.openProductDetailPage(product);
        Assert.assertTrue("Product detail page is not loaded",
            productPage.isPageLoaded() &&
                productPage.isProductPageLoaded(product)
        );
    }

    @Then("user back to home page")
    public void userBackToHomePage() {
        productPage.navigateBack();
        productPage.navigateBack();
        homePage.navigateToHome();
    }
}
