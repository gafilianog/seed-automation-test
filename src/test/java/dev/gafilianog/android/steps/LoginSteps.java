package dev.gafilianog.android.steps;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 17.27
 * @project seed-automation-test
 */

import dev.gafilianog.android.pages.LoginPage;
import dev.gafilianog.android.pages.ProductListPage;
import dev.gafilianog.android.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class LoginSteps {

    private LoginPage loginPage;
    private ProductListPage productListPage;

    @Before("@android")
    public void setUp() {
        AndroidDriver driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        productListPage = new ProductListPage(driver);
    }

    @Given("user is logged in to the app")
    public void userIsLoggedInToTheApp() {
        userIsOnTheLoginScreen();
        loginPage.doLogin();
        userShouldBeOnTheProductListScreen();
    }

    @Given("user is on the login screen")
    public void userIsOnTheLoginScreen() {
        productListPage.navigateToLoginPage();
        Assert.assertTrue(
            "Login screen did not load",
            loginPage.isPageLoaded()
        );
    }

    @When("user enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        loginPage.doLogin(username, password);
    }

    @Then("user should be on the product list screen")
    public void userShouldBeOnTheProductListScreen() {
        Assert.assertTrue(
            "Product list page did not load after login",
            productListPage.isPageLoaded() &&
                productListPage.isProductCardVisible()
        );
    }

    @After("@android")
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
