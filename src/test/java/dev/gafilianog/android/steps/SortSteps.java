package dev.gafilianog.android.steps;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 18.14
 * @project seed-automation-test
 */

import dev.gafilianog.android.pages.LoginPage;
import dev.gafilianog.android.pages.ProductListPage;
import dev.gafilianog.android.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortSteps {

    private LoginPage loginPage;
    private ProductListPage productListPage;

    @Before("@android")
    public void setUp() {
        AndroidDriver driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        productListPage = new ProductListPage(driver);
    }

    @When("user opens sort options")
    public void userOpensSortOptions() {
        productListPage.openSortOption();
    }

    @And("user selects sort by {string}")
    public void userSelectsSortBy(String sortOption) {
        productListPage.sortOption(sortOption.trim());
    }

    @Then("products should be sorted by {string}")
    public void productsShouldBeSortedBy(String sortOption) {
        switch (sortOption) {
            case "Name - Descending" -> {
                List<String> names = productListPage.getProductNames();
                List<String> sorted = new ArrayList<>(names);

                sorted.sort(Comparator.reverseOrder());
                Assert.assertEquals(
                    "Products not sorted by name descending",
                    sorted,
                    names
                );
            }
            case "Price - Ascending" -> {
                List<Double> prices = productListPage.getProductPrices();
                List<Double> sorted = new ArrayList<>(prices);
                Collections.sort(sorted);
                Assert.assertEquals(
                    "Products not sorted by price ascending",
                    sorted,
                    prices
                );
            }
            default -> throw new IllegalArgumentException(
                "Unknown sort option: " + sortOption
            );
        }
    }

    @After("@android")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
