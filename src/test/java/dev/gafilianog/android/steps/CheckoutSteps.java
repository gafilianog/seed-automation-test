package dev.gafilianog.android.steps;

/*
 * @author Gafiliano Gapili
 * @created 07/06/2026 - 19.46
 * @project seed-automation-test
 */

import dev.gafilianog.android.pages.*;
import dev.gafilianog.android.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class CheckoutSteps {

    private ProductListPage productListPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private PaymentPage paymentPage;
    private ReviewPage reviewPage;
    private OrderSuccessPage orderSuccessPage;

    @Before("@android")
    public void setUp() {
        AndroidDriver driver = DriverManager.getDriver();
        productListPage   = new ProductListPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage          = new CartPage(driver);
        checkoutPage      = new CheckoutPage(driver);
        paymentPage       = new PaymentPage(driver);
        reviewPage        = new ReviewPage(driver);
        orderSuccessPage  = new OrderSuccessPage(driver);
    }

    @When("user selects product {string}")
    public void userSelectsProduct(String product) {
        productListPage.openPdp(product);
    }

    @And("user selects color {string}")
    public void userSelectsColor(String color) {
        productDetailPage.selectColor(color);
    }

    @And("user sets quantity to {int}")
    public void userSetsQuantityToQuantity(int qty) {
        productDetailPage.setQuantity(qty);
        Assert.assertEquals("qty not match", qty, productDetailPage.getCurrentQuantity());
    }

    @And("user adds product to cart")
    public void userAddsProductToCart() {
        productDetailPage.addToCart();
    }

    @And("user proceeds to checkout")
    public void userProceedsToCheckout() {
        productDetailPage.goToCart();
        cartPage.proceedToCheckout();
    }

    @And("user fills shipping info with name {string} address1 {string} address2 {string} city {string} state {string} zip {string} country {string}")
    public void userFillsShippingInfoWithNameAddressAddressCityStateZipCountry(
        String fullName,
        String address1,
        String address2,
        String city,
        String state,
        String zip,
        String country
    ) {
        Assert.assertTrue("Checkout page is not loaded",
            checkoutPage.isPageLoaded());

        checkoutPage.fillShippingInfo(
            fullName,
            address1,
            address2,
            city,
            state,
            zip,
            country
        );
    }

    @And("user proceeds to payment")
    public void userProceedsToPayment() {
        checkoutPage.proceedToPayment();
    }

    @And("user fills payment info with name {string} card {string} expiry {string} cvv {string}")
    public void userFillsPaymentInfoWithNameCardExpiryCvv(
        String cardName,
        String cardNumber,
        String cardExp,
        String cvv
    ) {
        paymentPage.fillPaymentInfo(
            cardName,
            cardNumber,
            cardExp,
            cvv
        );
    }

    @And("user proceeds to review")
    public void userProceedsToReview() {
        paymentPage.proceedToReview();
    }

    @Then("review should show item {string}")
    public void reviewShouldShowItem(String product) {
        Assert.assertTrue(
            "Item name mismatch on review",
            reviewPage.getItemName().contains(product)
        );
    }

    @And("review should show full name {string}")
    public void reviewShouldShowFullName(String fullName) {
        Assert.assertEquals(
            "Full name mismatch on review",
            fullName,
            reviewPage.getFullName()
        );
    }

    @And("review should show address {string}")
    public void reviewShouldShowAddress(String address1) {
        Assert.assertEquals(
            "Address mismatch on review",
            address1,
            reviewPage.getAddress()
        );
    }

    @And("review should show city {string} and state {string}")
    public void reviewShouldShowCityAndState(String city, String state) {
        Assert.assertEquals(
            "City mismatch on review",
            city + ", " + state,
            reviewPage.getCity()
        );
    }

    @And("review should show card name {string}")
    public void reviewShouldShowCardName(String cardName) {
        Assert.assertEquals(
            "Card name mismatch on review",
            cardName,
            reviewPage.getCardName()
        );
    }

    @And("review should show correct card number {string} and total amount from quantity {int}")
    public void reviewShouldShowCorrectCardNumberAndTotalAmountFromQuantity(
        String cardNumber,
        int qty
    ) {
        Assert.assertEquals(
            "Card name mismatch on review",
            cardNumber,
            reviewPage.getCardNumber()
        );

        double itemPrice = reviewPage.getItemPrice();
        double shippingFee = reviewPage.getShippingFee();
        double total = reviewPage.getTotal();
        double expected = shippingFee + (itemPrice * (double) qty);

        Assert.assertEquals(
            String.format("Total mismatch — expected %.2f but got %.2f", expected, total),
            expected,
            total,
            0.01  // 0.01 delta for double comparison
        );
    }

    @When("user places the order")
    public void userPlacesTheOrder() {
        reviewPage.placeOrder();
    }

    @Then("order should be placed successfully")
    public void orderShouldBePlacedSuccessfully() {
        Assert.assertTrue("Failed to place order",
            orderSuccessPage.isPageLoaded());

        orderSuccessPage.goBackHome();
    }
}
