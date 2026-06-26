package com.automation.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * ProductsPage - Page Object for the Products/Inventory page after login.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class ProductsPage extends BasePage {

    // ===================== Web Elements (Page Factory) =====================

    @FindBy(css = ".title")
    private WebElement pageTitle;

    @FindBy(css = ".inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(css = "button[id^='add-to-cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(css = "[data-test='product_sort_container']")
    private WebElement sortDropdown;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement hamburgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    // ===================== Page Actions =====================

    public boolean isProductsPageDisplayed() {
        return isDisplayed(pageTitle) && getPageTitle().equalsIgnoreCase("Products");
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void addFirstProductToCart() {
        logger.info("Adding first product to cart.");
        if (!addToCartButtons.isEmpty()) {
            click(addToCartButtons.get(0));
        }
    }

    public void addProductToCartByIndex(int index) {
        logger.info("Adding product at index " + index + " to cart.");
        click(addToCartButtons.get(index));
    }

    public String getCartBadgeCount() {
        if (isDisplayed(cartBadge)) {
            return getText(cartBadge);
        }
        return "0";
    }

    public CartPage goToCart() {
        logger.info("Navigating to Cart.");
        click(cartIcon);
        return new CartPage();
    }

    public void sortProducts(String sortOption) {
        logger.info("Sorting products by: " + sortOption);
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }

    public String getFirstProductName() {
        if (!productNames.isEmpty()) {
            return getText(productNames.get(0));
        }
        return "";
    }

    public LoginPage logout() {
        logger.info("Logging out.");
        click(hamburgerMenu);
        click(logoutLink);
        return new LoginPage();
    }
}
