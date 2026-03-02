package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productTitle     = By.className("title");
    private By productItems     = By.className("inventory_item");
    private By addToCartButtons = By.cssSelector(".btn_inventory");
    private By cartIcon         = By.className("shopping_cart_link");
    private By cartBadge        = By.className("shopping_cart_badge");
    private By sortDropdown     = By.className("product_sort_container");
    private By productNames     = By.className("inventory_item_name");
    private By productPrices    = By.className("inventory_item_price");
    private By burgerMenu       = By.id("react-burger-menu-btn");
    private By logoutLink       = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOnProductsPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
            .getText().equals("Products");
    }

    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    public void addFirstItemToCart() {
        driver.findElements(addToCartButtons).get(0).click();
    }

    public void addMultipleItemsToCart(int count) {
        List<WebElement> buttons = driver.findElements(addToCartButtons);
        for (int i = 0; i < count && i < buttons.size(); i++) {
            buttons.get(i).click();
        }
    }

    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }

    public boolean isCartBadgeVisible() {
        return driver.findElements(cartBadge).size() > 0;
    }

    public void clickCart() {
        driver.findElement(cartIcon).click();
    }

    public void sortBy(String option) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(option);
    }

    public String getFirstProductName() {
        return driver.findElements(productNames).get(0).getText();
    }

    public void logout() {
        driver.findElement(burgerMenu).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink)).click();
    }
}
