package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * CartPage - Page Object for the Shopping Cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    // ===================== Web Elements (Page Factory) =====================

    @FindBy(css = ".title")
    private WebElement pageTitle;

    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> cartItemNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> cartItemPrices;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(css = "button[id^='remove']")
    private List<WebElement> removeButtons;

    // ===================== Page Actions =====================

    public boolean isCartPageDisplayed() {
        return isDisplayed(pageTitle) && getPageTitle().equalsIgnoreCase("Your Cart");
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public String getCartItemName(int index) {
        return getText(cartItemNames.get(index));
    }

    public void removeItemFromCart(int index) {
        logger.info("Removing item at index " + index + " from cart.");
        click(removeButtons.get(index));
    }

    public CheckoutPage proceedToCheckout() {
        logger.info("Proceeding to checkout.");
        click(checkoutButton);
        return new CheckoutPage();
    }

    public ProductsPage continueShopping() {
        logger.info("Continuing shopping.");
        click(continueShoppingButton);
        return new ProductsPage();
    }
}
