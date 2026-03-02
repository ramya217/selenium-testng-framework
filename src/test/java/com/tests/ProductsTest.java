package com.tests;

import com.framework.pages.LoginPage;
import com.framework.pages.ProductsPage;
import com.framework.utils.ConfigReader;
import com.framework.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class ProductsTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ProductsPage productsPage;

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver(ConfigReader.get("browser"));
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test(description = "Verify products page loads successfully")
    public void testProductsPageLoads() {
        Assert.assertTrue(productsPage.isOnProductsPage(), "Should be on Products page");
    }

    @Test(description = "Verify 6 products are displayed")
    public void testProductCount() {
        Assert.assertEquals(productsPage.getProductCount(), 6, "Should show 6 products");
    }

    @Test(description = "Add single item to cart")
    public void testAddSingleItemToCart() {
        productsPage.addFirstItemToCart();
        Assert.assertTrue(productsPage.isCartBadgeVisible(), "Cart badge should be visible");
        Assert.assertEquals(productsPage.getCartCount(), "1", "Cart should have 1 item");
    }

    @Test(description = "Add multiple items to cart")
    public void testAddMultipleItemsToCart() {
        productsPage.addMultipleItemsToCart(3);
        Assert.assertEquals(productsPage.getCartCount(), "3", "Cart should have 3 items");
    }

    @Test(description = "Sort products by Name A to Z")
    public void testSortByNameAZ() {
        productsPage.sortBy("Name (A to Z)");
        Assert.assertEquals(productsPage.getFirstProductName(), "Sauce Labs Backpack");
    }

    @Test(description = "Sort products by Name Z to A")
    public void testSortByNameZA() {
        productsPage.sortBy("Name (Z to A)");
        Assert.assertEquals(productsPage.getFirstProductName(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(description = "Logout from products page")
    public void testLogout() {
        productsPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "Should be back on login page");
    }
}
