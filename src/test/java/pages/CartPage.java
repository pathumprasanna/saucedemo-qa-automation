package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

   private By cartIcon = By.className("shopping_cart_link");
   private By cartProductName = By.className("inventory_item_name");
   private By checkoutButton = By.xpath("//button[@id='checkout']");

    public CartPage(WebDriver driver,WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }
    public void openCart(){
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon))
                .click();
    }

    public String getCartProductName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductName))
                .getText();
    }
    // Click Checkout button
    public void openCheckoutPage(){
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton))
                .click();
    }
    // Verify Checkout Information page
    public boolean isCheckoutInformationDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")))
                .getText().equals("Checkout: Your Information");
    }

}
