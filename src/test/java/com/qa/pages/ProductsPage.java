package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By productNames = By.cssSelector(".inventory_item_name");
    private final By productPrices = By.cssSelector(".inventory_item_price");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    private By addToCartButtonFor(String productName) {
        return By.xpath("//div[normalize-space()='" + productName + "']"
                + "/ancestor::div[contains(concat(' ', normalize-space(@class), ' '), ' inventory_item ')]//button");
    }

    public void addProductToCart(String productName) {
        click(addToCartButtonFor(productName));
    }

    public void removeProductFromCart(String productName) {
        click(addToCartButtonFor(productName));
    }

    public int getCartCount() {
        List<WebElement> badge = findAll(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText().trim());
    }

    public void sortBy(String visibleText) {
        new Select(waitForVisible(sortDropdown)).selectByVisibleText(visibleText);
    }

    public List<String> getProductNames() {
        waitForVisible(productNames);
        return findAll(productNames).stream().map(e -> e.getText().trim()).collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        waitForVisible(productPrices);
        return findAll(productPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public void openCart() {
        click(cartLink);
    }

    public void logout() {
        click(menuButton);
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}
