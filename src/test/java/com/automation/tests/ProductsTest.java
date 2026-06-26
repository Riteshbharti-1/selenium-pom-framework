package com.automation.tests;

import com.automation.pages.CartPage;
import com.automation.pages.ProductsPage;
import com.automation.utils.ExtentReportManager;
import com.automation.utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ProductsTest - TestNG tests for Products/Inventory page functionality.
 * Covers: Product listing, sorting, add-to-cart, cart badge, view cart.
 */
public class ProductsTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true)
    public void loginBeforeTest() {
        // Login before every test in this class
        productsPage = loginPage.login(
            config.getValidUsername(),
            config.getValidPassword()
        );
    }

    @Test(description = "Verify products page is displayed with correct title", priority = 1)
    public void testProductsPageTitle() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Products Page Title");

        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
            "Products page should be displayed.");
        Assert.assertEquals(productsPage.getPageTitle(), "Products",
            "Page title should be 'Products'.");

        ExtentReportManager.getTest().log(Status.PASS, "Products page title verified.");
    }

    @Test(description = "Verify product count is greater than zero", priority = 2)
    public void testProductCount() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Product Count");

        int productCount = productsPage.getProductCount();
        logger.info("Total products on page: " + productCount);

        Assert.assertTrue(productCount > 0, "Product count should be greater than 0.");
        ExtentReportManager.getTest().log(Status.PASS, "Product count: " + productCount);
    }

    @Test(description = "Verify adding a product to cart updates cart badge", priority = 3)
    public void testAddProductToCart() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Add Product to Cart");

        String productName = productsPage.getFirstProductName();
        productsPage.addFirstProductToCart();

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Product Added to Cart"
        );

        String badgeCount = productsPage.getCartBadgeCount();
        Assert.assertEquals(badgeCount, "1", "Cart badge should show '1' after adding a product.");

        ExtentReportManager.getTest().log(Status.PASS,
            "Product '" + productName + "' added. Cart badge: " + badgeCount);
    }

    @Test(description = "Verify multiple products can be added to cart", priority = 4)
    public void testAddMultipleProductsToCart() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Add Multiple Products to Cart");

        productsPage.addProductToCartByIndex(0);
        productsPage.addProductToCartByIndex(1);
        productsPage.addProductToCartByIndex(2);

        Assert.assertEquals(productsPage.getCartBadgeCount(), "3",
            "Cart badge should show '3' after adding 3 products.");

        ExtentReportManager.getTest().log(Status.PASS, "3 products added to cart successfully.");
    }

    @Test(description = "Verify product sorting by Price (low to high)", priority = 5)
    public void testSortProductsByPriceLowToHigh() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Sort by Price Low to High");

        productsPage.sortProducts("Price (low to high)");

        ExtentReportManager.getTest().addScreenCaptureFromBase64String(
            ScreenshotUtil.captureScreenshotAsBase64(), "Sorted Products"
        );

        // Validate the page still shows products after sorting
        Assert.assertTrue(productsPage.getProductCount() > 0,
            "Products should still be visible after sorting.");

        ExtentReportManager.getTest().log(Status.PASS, "Products sorted by Price (low to high).");
    }

    @Test(description = "Verify navigation to cart page", priority = 6)
    public void testNavigateToCart() {
        ExtentReportManager.getTest().log(Status.INFO, "Test: Navigate to Cart");

        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.goToCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(),
            "Cart page should be displayed after clicking cart icon.");

        ExtentReportManager.getTest().log(Status.PASS, "Successfully navigated to Cart page.");
    }
}
