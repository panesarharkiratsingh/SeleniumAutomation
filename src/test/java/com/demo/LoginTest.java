package com.demo;

import com.demo.framework.driver.DriverFactory;
import com.demo.framework.driver.DriverManager;
import com.demo.pages.LoginPage;
import com.demo.pages.ProductsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest {

    @BeforeEach
    void openBrowser() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    @Test
    void standardUserCanLogIn() {
        ProductsPage products = new LoginPage()
                .open()
                .loginAs("standard_user", "secret_sauce");

        assertThat(products.isLoaded()).isTrue();
        assertThat(products.getHeading()).isEqualTo("Products");
    }

    @Test
    void userCanAddItemToCart() {
        ProductsPage products = new LoginPage()
                .open()
                .loginAs("standard_user", "secret_sauce")
                .addToCart("Sauce Labs Backpack");

        assertThat(products.getCartCount()).isEqualTo(1);
    }

    @AfterEach
    void closeBrowser() {
        DriverManager.quitDriver();
    }
}
