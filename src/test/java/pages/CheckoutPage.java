package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By pageTitle = By.className("title");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By overviewProductName = By.className("inventory_item_name");
    private By paymentInfo = By.className("summary_value_label");
    private By shippingInfo = By.className("summary_value_label");
    private By totalLabel = By.className("summary_total_label");
    private By finishBtn = By.xpath("//button[@id='finish']");
    private By completeHeader = By.xpath("//h2[normalize-space()='Thank you for your order!']");


    public CheckoutPage(WebDriver driver,WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isCheckoutInformationDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle))
                .getText().equals("Checkout: Your Information");
    }
    public void enterFirstName(String firstName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField))
                .sendKeys(firstName);
    }
    public void enterLastName(String lastName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField))
                .sendKeys(lastName);
    }
    public void enterZipcode(String zipCode){
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCodeField))
                .sendKeys(zipCode);
    }
    public void clickContinueBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn))
                .click();

        System.out.println("Continue button clicked");
    }
    public boolean isCheckoutOverviewDisplayed(){
       return wait.until(
               ExpectedConditions.visibilityOfElementLocated(pageTitle)
               )
                .getText().equals("Checkout: Overview");
    }
    public String getOverviewProductName(){
       return  wait.until(ExpectedConditions.visibilityOfElementLocated(overviewProductName))
               .getText();
    }
    public String getPaymentInfo() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[@class='summary_value_label'])[1]")
                )
        ).getText();
    }

    public String getShippingInfo() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//div[@class='summary_value_label'])[2]")
                )
        ).getText();
    }

    public String getTotal() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(totalLabel)
        ).getText();
    }

    public void clickFinishBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn))
                .click();

        System.out.println("PASS: Finish button clicked");
    }
    public String getOrderCompleteMessage(){
      return   wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader))
                .getText();
    }



}
