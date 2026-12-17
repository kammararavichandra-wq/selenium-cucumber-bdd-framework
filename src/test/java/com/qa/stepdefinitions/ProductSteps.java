package com.qa.stepdefinitions;

import com.qa.factory.DriverFactory;
import com.qa.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductSteps {

    private final ProductsPage productsPage = new ProductsPage(DriverFactory.getDriver());

    @When("user sorts products by {string}")
    public void userSortsProductsBy(String option) {
        productsPage.sortBy(option);
    }

    @Then("product prices should be in ascending order")
    public void pricesShouldBeAscending() {
        List<Double> actual = productsPage.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Prices are not sorted low to high");
    }

    @Then("product prices should be in descending order")
    public void pricesShouldBeDescending() {
        List<Double> actual = productsPage.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());
        Assert.assertEquals(actual, expected, "Prices are not sorted high to low");
    }

    @Then("product names should be in descending order")
    public void namesShouldBeDescending() {
        List<String> actual = productsPage.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());
        Assert.assertEquals(actual, expected, "Names are not sorted Z to A");
    }

    @When("user adds {string} to the cart")
    public void userAddsToTheCart(String productName) {
        productsPage.addProductToCart(productName);
    }

    @When("user removes {string} from the products page")
    public void userRemovesFromProductsPage(String productName) {
        productsPage.removeProductFromCart(productName);
    }

    @Then("cart badge should show {int}")
    public void cartBadgeShouldShow(int expectedCount) {
        Assert.assertEquals(productsPage.getCartCount(), expectedCount);
    }

    @When("user opens the cart")
    public void userOpensTheCart() {
        productsPage.openCart();
    }
}
