
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By cartIcon = By.className("shopping_cart_link");
    private By cartProductName = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");
    private By pageTitle = By.className("title");

    public CartPage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public void openCart() {
        waitUtils.waitForElementClickable(cartIcon);
        driver.findElement(cartIcon).click();
    }

    public String getCartProductName() {
        waitUtils.waitForElementVisible(cartProductName);

        return driver.findElement(cartProductName).getText();
    }

    // Click Checkout button
    public void openCheckoutPage() {
        waitUtils.waitForElementClickable(checkoutButton);
        driver.findElement(checkoutButton).click();
    }

    // Verify Checkout Information page
    public boolean isCheckoutInformationDisplayed() {
        waitUtils.waitForElementVisible(pageTitle);

        return driver.findElement(pageTitle)
                .getText().equals("Checkout: Your Information");
    }
}
