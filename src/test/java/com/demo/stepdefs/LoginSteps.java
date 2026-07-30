package com.demo.stepdefs;

import com.demo.pages.LoginPage;
import com.demo.pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage = new LoginPage().open();
    }

    @When("I log in as {string} with password {string}")
    public void iLogInAs(String username, String password) {
        loginPage.submitLogin(username, password);
    }

    @Then("I should see the products page")
    public void iShouldSeeTheProductsPage() {
        ProductsPage productsPage = new ProductsPage();
        assertThat(productsPage.isLoaded()).isTrue();
        assertThat(productsPage.getHeading()).isEqualTo("Products");
    }

    @Then("I should see the error {string}")
    public void iShouldSeeTheError(String expectedMessage) {
        assertThat(loginPage.getErrorMessage()).isEqualTo(expectedMessage);
    }
}
