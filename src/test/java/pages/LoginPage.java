
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver, WaitUtils waitUtils) {
        this.driver = driver;
        this.waitUtils = waitUtils;
    }

    public void enterUsername(String username) {
        waitUtils.waitForElementVisible(usernameField);
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitUtils.waitForElementVisible(passwordField);
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {
        waitUtils.waitForElementClickable(loginButton);
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        waitUtils.waitForElementVisible(errorMessage);
        return driver.findElement(errorMessage).getText();
    }
}
