package bta.tests;

import bta.BaseTest;
import bta.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void TC8_checkout(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("letmein123");
        loginPage.clickLogin();
        CatalogPage catalogPage = new CatalogPage(driver, wait);
        catalogPage.addToCart();
        catalogPage.openCart();
        CartPage cartPage = new CartPage(driver, wait);
        cartPage.proceedToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        checkoutPage.enterFullName("Ada Lovelace");
        checkoutPage.enterEmail("ada@example.com");
        checkoutPage.enterAddress("123 Main Street");
        checkoutPage.placeOrder();
        OrderConfirmationPage confirmationPage = new OrderConfirmationPage(driver, wait);
        String confirmationMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmationMessage.contains("Thank you for your order!"));
        String orderTotal = confirmationPage.getOrderTotal();
        Assert.assertEquals(orderTotal, "Total: $1.99");










    }

}