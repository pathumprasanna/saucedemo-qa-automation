
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductsPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By pageTitle = By.className("title");
    private By backpackProduct = By.linkText("Sauce Labs Backpack");
    private By productDetailsName = By.className("inventory_details_name");
    private By addToCartButton = By.id("add-to-cart");
    private By cartBadge = By.xpath("//a[@aria-label='Cart, 1 items']");

    public ProductsPage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public boolean isDisplay() {
        waitUtils.waitForElementVisible(pageTitle);

        return driver.findElement(pageTitle)
                .getText().equals("Products");
    }

    public void selectBackpack() {
        waitUtils.waitForElementClickable(backpackProduct);
        driver.findElement(backpackProduct).click();
    }

    public String getProductName() {
        waitUtils.waitForElementVisible(productDetailsName);

        return driver.findElement(productDetailsName).getText();
    }

    public void addToCart() {
        waitUtils.waitForElementClickable(addToCartButton);
        driver.findElement(addToCartButton).click();
    }

    public String getCartBadge() {
        waitUtils.waitForElementVisible(cartBadge);

        return driver.findElement(cartBadge).getText();
    }
}
