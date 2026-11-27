package bta.tests;

import bta.BaseTest;
import bta.pages.CartPage;
import bta.pages.CatalogPage;
import bta.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void TC7_addAndRemoveFromCart() {
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.login("standard_user", "letmein123");
        CatalogPage catalogPage = new CatalogPage(driver, wait);
        catalogPage.addToCart("avocado");
        catalogPage.openCart();
        CartPage cartPage = new CartPage(driver, wait);

        Assert.assertTrue(cartPage.isProductDisplayed());
        cartPage.removeProduct();
        cartPage.waitUntilCartIsEmpty();
    }
}
