package com.demo.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");

    public LoginPage open() {
        openUrl("/");
        return this;
    }

    /** Fills the form and submits. Doesn't care what happens next. */
    public void submitLogin(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }

    /** Happy path: logs in and hands you the page you land on. */
    public ProductsPage loginAs(String username, String password) {
        submitLogin(username, password);
        return new ProductsPage();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
