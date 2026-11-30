package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
  private WebDriver driver;
  private WebDriverWait wait;

  private By pageTitle = By.className("title");
  private By backpackProduct = By.linkText("Sauce Labs Backpack");
  private By productDetailsName = By.className("inventory_details_name");
  private By addToCartButton = By.xpath("//button[@id='add-to-cart']");
  private By cartBadge = By.xpath("//a[@aria-label='Cart, 1 items']");

public ProductsPage(WebDriver driver,WebDriverWait wait){
    this.driver = driver;
    this.wait = wait;
}
public boolean isDisplay(){
    return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle))
            .getText().equals("Products");

}
public void selectBackpack(){
    wait.until(ExpectedConditions.elementToBeClickable(backpackProduct))
            .click();
}
public String getProductName(){
    return wait.until(ExpectedConditions.visibilityOfElementLocated(productDetailsName))
            .getText();
}
public void addToCart(){
    wait.until(ExpectedConditions.elementToBeClickable(addToCartButton))
            .click();
}

public String getCartBadge(){
   return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge))
            .getText();
}
}
