package com.qa.stepdefinitions;

import com.qa.factory.DriverFactory;
import com.qa.pages.LoginPage;
import com.qa.pages.ProductsPage;
import com.qa.utils.ConfigReader;
import com.qa.utils.ExcelReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private final ProductsPage productsPage = new ProductsPage(DriverFactory.getDriver());
    private Map<String, String> excelRow;

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login page is not displayed");
    }

    @Given("user is logged in as {string}")
    public void userIsLoggedInAs(String username) {
        loginPage.login(username, ConfigReader.get("password"));
        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWith(String username, String password) {
        loginPage.login(username, password);
    }

    @When("user logs in with row {int} of sheet {string}")
    public void userLogsInWithExcelRow(int rowNumber, String sheetName) {
        excelRow = ExcelReader.getRowData(sheetName, rowNumber);
        loginPage.login(excelRow.get("username"), excelRow.get("password"));
    }

    @Then("products page should be displayed")
    public void productsPageShouldBeDisplayed() {
        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    @Then("login error message {string} should be displayed")
    public void loginErrorMessageShouldBeDisplayed(String expectedMessage) {
        Assert.assertEquals(loginPage.getErrorMessage(), expectedMessage);
    }

    @Then("the result should match the expected result in the sheet")
    public void resultShouldMatchExcel() {
        String expected = excelRow.get("expectedResult");
        if ("success".equalsIgnoreCase(expected)) {
            Assert.assertEquals(productsPage.getPageTitle(), "Products");
        } else {
            Assert.assertEquals(loginPage.getErrorMessage(), expected);
        }
    }

    @When("user logs out")
    public void userLogsOut() {
        productsPage.logout();
    }

    @Then("login page should be displayed")
    public void loginPageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login page is not displayed after logout");
    }
}
