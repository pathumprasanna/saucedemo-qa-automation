
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By pageTitle = By.className("title");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By continueBtn = By.id("continue");

    private By overviewProductName = By.className("inventory_item_name");

    private By paymentInfo =
            By.xpath("(//div[@class='summary_value_label'])[1]");

    private By shippingInfo =
            By.xpath("(//div[@class='summary_value_label'])[2]");

    private By totalLabel = By.className("summary_total_label");

    private By finishBtn = By.id("finish");

    private By completeHeader =
            By.xpath("//h2[normalize-space()='Thank you for your order!']");

    public CheckoutPage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public boolean isCheckoutInformationDisplayed() {
        waitUtils.waitForElementVisible(pageTitle);

        return driver.findElement(pageTitle)
                .getText().equals("Checkout: Your Information");
    }

    public void enterFirstName(String firstName) {
        waitUtils.waitForElementVisible(firstNameField);
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        waitUtils.waitForElementVisible(lastNameField);
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterZipcode(String zipCode) {
        waitUtils.waitForElementVisible(zipCodeField);
        driver.findElement(zipCodeField).sendKeys(zipCode);
    }

    public void clickContinueBtn() {
        waitUtils.waitForElementClickable(continueBtn);
        driver.findElement(continueBtn).click();

        System.out.println("Continue button clicked");
    }

    public boolean isCheckoutOverviewDisplayed() {
        waitUtils.waitForElementVisible(pageTitle);

        return driver.findElement(pageTitle)
                .getText().equals("Checkout: Overview");
    }

    public String getOverviewProductName() {
        waitUtils.waitForElementVisible(overviewProductName);

        return driver.findElement(overviewProductName).getText();
    }

    public String getPaymentInfo() {
        waitUtils.waitForElementVisible(paymentInfo);

        return driver.findElement(paymentInfo).getText();
    }

    public String getShippingInfo() {
        waitUtils.waitForElementVisible(shippingInfo);

        return driver.findElement(shippingInfo).getText();
    }

    public String getTotal() {
        waitUtils.waitForElementVisible(totalLabel);

        return driver.findElement(totalLabel).getText();
    }

    public void clickFinishBtn() {
        waitUtils.waitForElementClickable(finishBtn);
        driver.findElement(finishBtn).click();

        System.out.println("PASS: Finish button clicked");
    }

    public String getOrderCompleteMessage() {
        waitUtils.waitForElementVisible(completeHeader);

        return driver.findElement(completeHeader).getText();
    }
}
