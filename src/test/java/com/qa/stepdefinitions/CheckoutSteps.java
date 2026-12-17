package com.qa.stepdefinitions;

import com.qa.factory.DriverFactory;
import com.qa.pages.CartPage;
import com.qa.pages.CheckoutPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class CheckoutSteps {

    private final CartPage cartPage = new CartPage(DriverFactory.getDriver());
    private final CheckoutPage checkoutPage = new CheckoutPage(DriverFactory.getDriver());

    @Then("cart should contain {int} items")
    public void cartShouldContainItems(int expectedCount) {
        Assert.assertEquals(cartPage.getCartItemNames().size(), expectedCount);
    }

    @Then("cart should contain {string}")
    public void cartShouldContain(String productName) {
        List<String> items = cartPage.getCartItemNames();
        Assert.assertTrue(items.contains(productName), productName + " not found in cart: " + items);
    }

    @When("user proceeds to checkout")
    public void userProceedsToCheckout() {
        cartPage.clickCheckout();
    }

    @When("user enters first name {string}, last name {string} and postal code {string}")
    public void userEntersCustomerDetails(String firstName, String lastName, String postalCode) {
        checkoutPage.enterCustomerDetails(firstName, lastName, postalCode);
    }

    @When("user finishes the order")
    public void userFinishesTheOrder() {
        checkoutPage.clickFinish();
    }

    @Then("order confirmation {string} should be displayed")
    public void orderConfirmationShouldBeDisplayed(String expectedMessage) {
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), expectedMessage);
    }

    @Then("checkout error message {string} should be displayed")
    public void checkoutErrorShouldBeDisplayed(String expectedMessage) {
        Assert.assertEquals(checkoutPage.getErrorMessage(), expectedMessage);
    }
}
