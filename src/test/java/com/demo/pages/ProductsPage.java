package com.demo.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private final By pageHeading        = By.className("title");
    private final By inventoryContainer = By.id("inventory_container");
    private final By cartBadge          = By.className("shopping_cart_badge");

    public boolean isLoaded() {
        return isVisible(inventoryContainer);
    }

    public String getHeading() {
        return getText(pageHeading);
    }

    /** "Sauce Labs Backpack" -> clicks id="add-to-cart-sauce-labs-backpack" */
    public ProductsPage addToCart(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        return this;
    }

    public int getCartCount() {
        // Short timeout: an empty cart shows no badge at all, and we don't
        // want to wait the full 10 seconds to learn that.
        if (!isVisible(cartBadge, 2)) {
            return 0;
        }
        return Integer.parseInt(getText(cartBadge));
    }
}
