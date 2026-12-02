
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

import utils.WaitUtils;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

import org.testng.annotations.Listeners;
import listeners.TestListener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(LoginTest.class);

    String username;
    String password;

    Properties properties = new Properties();
    private WaitUtils waitUtils;

    public LoginPage getLoginPage() {
        return new LoginPage(driver, waitUtils);
    }

    public void verifyLoginError(LoginPage loginPage, String expectedMessage) {

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                expectedMessage,
                "Incorrect error message is displayed"
        );
    }

    @DataProvider(name = "validLoginData")
    public Object[][] getLoginData() throws IOException {

        Properties testData = new Properties();

        try (FileInputStream file =
                     new FileInputStream("src/test/resources/testdata.properties")) {

            testData.load(file);
        }

        return new Object[][] {
                {
                        testData.getProperty("valid.username"),
                        testData.getProperty("valid.password")
                },
                {
                        testData.getProperty("valid.username2"),
                        testData.getProperty("valid.password2")
                }
        };
    }

    @Test(dataProvider = "validLoginData", groups = {"Positive"})
    public void dataDrivenLoginTest(String username, String password) {

        LoginPage loginPage = getLoginPage();
        ProductsPage productsPage = new ProductsPage(driver, waitUtils);

        loginPage.login(username, password);

        Assert.assertTrue(
                productsPage.isDisplay(),
                "Products page is not displayed"
        );
    }

    @BeforeMethod(alwaysRun = true)
    public void checkSetup() throws IOException {

        logger.info("LOGIN TEST SETUP RUNNING");
        waitUtils = new WaitUtils(driver);

        try (FileInputStream file =
                     new FileInputStream("src/test/resources/config.properties")) {

            properties.load(file);

            username = properties.getProperty("username");
            password = properties.getProperty("password");
        }

        try (FileInputStream file =
                     new FileInputStream("src/test/resources/testdata.properties")) {

            properties.load(file);
        }
    }

    @Test(priority = 1, groups = {"Positive"})
    public void validLoginTest() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver, waitUtils);

        loginPage.login(username, password);

        logger.info("Valid login test executed successfully");

        // Step 2: Verify Products page
        ProductsPage productsPage = new ProductsPage(driver, waitUtils);

        Assert.assertTrue(
                productsPage.isDisplay(),
                "Products page was not displayed"
        );

        logger.info("Products page verified successfully");
        logger.info("PASS: Login successful");

        // Step 3: Select Sauce Labs Backpack
        productsPage.selectBackpack();

        // Step 4: Verify product name
        Assert.assertEquals(
                productsPage.getProductName(),
                "Sauce Labs Backpack",
                "Incorrect product was displayed"
        );

        logger.info("PASS: Sauce Labs Backpack verified");

        // Step 5: Add product to cart
        productsPage.addToCart();

        logger.info("PASS: Product added to cart");

        Assert.assertEquals(
                productsPage.getCartBadge(),
                "1",
                "Product was not added to cart"
        );

        logger.info("PASS: Product added to cart and badge verified");

        // Step 6: Open Cart page
        CartPage cartPage = new CartPage(driver, waitUtils);
        cartPage.openCart();

        // Step 7: Verify product in Cart
        Assert.assertEquals(
                cartPage.getCartProductName(),
                "Sauce Labs Backpack",
                "Incorrect product displayed in Cart"
        );

        logger.info("PASS: Product verified in Cart");

        // Step 8: Click Checkout
        cartPage.openCheckoutPage();

        // Step 9: Verify checkout page title
        CheckoutPage checkoutPage = new CheckoutPage(driver, waitUtils);

        Assert.assertTrue(
                checkoutPage.isCheckoutInformationDisplayed(),
                "Checkout Information page was not displayed"
        );

        logger.info("PASS: Checkout Information page displayed");

        // Step 10: Enter Customer Details
        checkoutPage.enterFirstName(
                properties.getProperty("checkout.firstname")
        );

        checkoutPage.enterLastName(
                properties.getProperty("checkout.lastname")
        );

        checkoutPage.enterZipcode(
                properties.getProperty("checkout.zipcode")
        );

        checkoutPage.clickContinueBtn();

        Assert.assertTrue(
                checkoutPage.isCheckoutOverviewDisplayed(),
                "Checkout overview page not displayed"
        );

        logger.info("PASS: Checkout overview page displayed");

        Assert.assertEquals(
                checkoutPage.getOverviewProductName(),
                "Sauce Labs Backpack",
                "Incorrect product displayed on Checkout Overview"
        );

        logger.info("PASS: Product verified on checkout overview");

        // Step 11: Verify Payment Information
        Assert.assertEquals(
                checkoutPage.getPaymentInfo(),
                "SauceCard #31337",
                "Payment information is incorrect"
        );

        logger.info("PASS: Payment information verified");

        // Step 12: Verify Shipping Information
        Assert.assertEquals(
                checkoutPage.getShippingInfo(),
                "Free Pony Express Delivery!",
                "Shipping information is incorrect"
        );

        logger.info("PASS: Shipping information verified");

        // Step 13: Verify Total
        Assert.assertTrue(
                checkoutPage.getTotal().contains("Total:"),
                "Total amount was not displayed"
        );

        logger.info("PASS: Total verified");

        // Step 14: Finish order
        checkoutPage.clickFinishBtn();
        logger.info("Current URL after Finish: {}", driver.getCurrentUrl());

        // Step 15: Verify order Completion
        Assert.assertEquals(
                checkoutPage.getOrderCompleteMessage(),
                "Thank you for your order!",
                "Order completion message is incorrect"
        );

        logger.info("PASS: Order completed successfully");
    }

    @Test(priority = 2, groups = {"Negative"})
    public void invalidPasswordTest() {

        LoginPage loginPage = getLoginPage();

        loginPage.login(
                properties.getProperty("invalid.username"),
                properties.getProperty("invalid.password")
        );

        verifyLoginError(
                loginPage,
                "Epic sadface: Username and password do not match any user in this service"
        );

        logger.info("PASS: Invalid password error verified");
    }

    @Test(priority = 3, groups = {"Negative"})
    public void emptyUsernameTest() {

        LoginPage loginPage = getLoginPage();

        loginPage.login(
                properties.getProperty("empty.username"),
                properties.getProperty("valid.password")
        );

        verifyLoginError(
                loginPage,
                "Epic sadface: Username is required"
        );

        logger.info("PASS: Empty username error verified");
    }

    @Test(priority = 4, groups = {"Negative"})
    public void emptyPassword() {

        LoginPage loginPage = getLoginPage();

        loginPage.login(
                properties.getProperty("valid.username"),
                properties.getProperty("empty.password")
        );

        verifyLoginError(
                loginPage,
                "Epic sadface: Password is required"
        );

        logger.info("PASS: Empty password error verified");
    }

}
