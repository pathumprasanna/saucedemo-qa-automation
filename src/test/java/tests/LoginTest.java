package tests;


import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import org.testng.annotations.DataProvider;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class LoginTest extends BaseTest {
    String username;
    String password;
    Properties properties = new Properties();
    public LoginPage getLoginPage() {
        return new LoginPage(driver, wait);
    }
    public void verifyLoginError(LoginPage loginPage, String expectedMessage) {

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                expectedMessage,
                "Incorrect error message is displayed"
        );
    }

    @DataProvider(name = "validLoginData")
    public Object[][] getLoginData() {

        return new Object[][] {
                {"standard_user", "secret_sauce"},
                {"problem_user", "secret_sauce"}
        };
    }
    @Test(dataProvider = "validLoginData", groups = {"Positive"})
    public void dataDrivenLoginTest(String username, String password) {

        LoginPage loginPage = new LoginPage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);

        loginPage.login(username, password);

        Assert.assertTrue(
                productsPage.isDisplay(),
                "Products page is not displayed"
        );
    }
    @BeforeMethod(alwaysRun = true)
    public void checkSetup() throws  IOException {
        System.out.println("LOGIN TEST SETUP RUNNING");
        try (FileInputStream file =
                     new FileInputStream("src/test/resources/config.properties")) {

            properties.load(file);
             username = properties.getProperty("username");
             password = properties.getProperty("password");
        }
    }


    @Test(priority =  1,groups = {"Positive"})
    public void validLoginTest() {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver,wait);
        loginPage.login(username,password);
        // Step 2: Verify Products page
        ProductsPage productsPage = new ProductsPage(driver,wait);
        Assert.assertTrue(
                productsPage.isDisplay(),
                "Products page was not displayed"
                );
        System.out.println("PASS: Login successful");
        // Step 3: Select Sauce Labs Backpack
        productsPage.selectBackpack();
        // Step 4: Verify product name
        Assert.assertEquals(
                productsPage.getProductName(),
                "Sauce Labs Backpack",
                "Incorrect product was displayed"
        );
        System.out.println("PASS: Sauce Labs Backpack verified");
        // Step 5: Add product to cart
        productsPage.addToCart();
        System.out.println("PASS: Product added to cart");

        Assert.assertEquals(productsPage.getCartBadge(),
                "1",
                " Product was not added to cart"
        );
        System.out.println("PASS: Product added to cart and badge verified");
        // Step 6: Open Cart page
        CartPage cartPage = new CartPage(driver,wait);
        cartPage.openCart();

        // Step 7: Verify product in Cart
        Assert.assertEquals(
                cartPage.getCartProductName(),
                "Sauce Labs Backpack",
                "Incorrect product displayed in Cart"
        );
        System.out.println("PASS: Product verified in Cart");
        // Step 8: Click Checkout
        cartPage.openCheckoutPage();

        // Step 9: Verify checkout page title
        CheckoutPage checkoutPage = new CheckoutPage(driver,wait);
        Assert.assertTrue(
                checkoutPage.isCheckoutInformationDisplayed(),
                "Checkout Information page was not displayed"
        );
        System.out.println("PASS: Checkout Information page displayed");
        // Step 10:  Enter Customer Details
        checkoutPage.enterFirstName("Pathum");
        checkoutPage.enterLastName("Prasanna");
        checkoutPage.enterZipcode("1000");
        checkoutPage.clickContinueBtn();

        Assert.assertTrue(
                checkoutPage.isCheckoutOverviewDisplayed(),
                "Checkout overview page not displayed"
                );
        System.out.println("PASS: Checkout overview page displayed");
        Assert.assertEquals(
                checkoutPage.getOverviewProductName(),
                "Sauce Labs Backpack",
                "Incorrect product displayed on Checkout Overview"
                );
        System.out.println("PASS: Product verified on checkout overview");
        //  Step 11: Verify Payment Information
        Assert.assertEquals(
                checkoutPage.getPaymentInfo(),
                "SauceCard #31337",
                "Payment information is incorrect"
                );
        // Step 12: Verify Shipping Information
        System.out.println("PASS: Payment information verified");
        Assert.assertEquals(
                checkoutPage.getShippingInfo(),
                "Free Pony Express Delivery!",
                "Shipping information is incorrect"
        );
        // Step 13: Verify Total
        System.out.println("PASS: Shipping information verified");
        Assert.assertTrue(
                checkoutPage.getTotal().contains("Total:"),
                "Total amount was not displayed"
        );
        System.out.println("PASS: Total verified");
        // Step 14: Finish order
        checkoutPage.clickFinishBtn();

        // Step 15: Verify order Completion
        Assert.assertEquals(
                checkoutPage.getOrderCompleteMessage(),
                "Thank you for your order!",
                "Order completion message is incorrect"
        );
        System.out.println("Pass: order completed successfully");


    }
    @Test(priority = 2,groups = {"Negative"})
    public void invalidPasswordTest(){
        LoginPage loginPage = getLoginPage();
        loginPage.login("standard_user","1234");
        verifyLoginError(
                loginPage,
                "Epic sadface: Username and password do not match any user in this service"
        );
        System.out.println("PASS: Invalid password error verified");
    }
    @Test(priority = 3,groups = {"Negative"})
    public void emptyUsernameTest(){
        LoginPage loginPage = getLoginPage();
        loginPage.login("","secret_sauce");
        verifyLoginError(
                loginPage,
                "Epic sadface: Username is required"
        );
        System.out.println("PASS: Empty username error verified");
    }
    @Test(priority = 4,groups = {"Negative"})
    public void emptyPassword(){
        LoginPage loginPage = getLoginPage();
        loginPage.login("standard_user","");
        verifyLoginError(
                loginPage,
                "Epic sadface: Password is required"
        );

        System.out.println("PASS: Empty password error verified");
    }
}