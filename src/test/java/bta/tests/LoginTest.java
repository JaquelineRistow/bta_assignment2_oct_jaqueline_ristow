package bta.tests;

import bta.BaseTest;
import bta.pages.CatalogPage;
import bta.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void TC1_noUsername(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("");
        loginPage.enterPassword("letmein123");
        loginPage.clickLogin();

        String errorMessage = loginPage.getUsernameError();
        Assert.assertEquals(errorMessage, "Username is required.");
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"));
    }

    @Test
    public void TC2_noPassword(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        String errorMessage = loginPage.getPasswordError();
        Assert.assertEquals(errorMessage, "Password is required.");
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"));
    }

    @Test
    public void TC3_wrongPassword(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("letmein1234");
        loginPage.clickLogin();

        String errorMessage = loginPage.getLoginError();
        Assert.assertEquals(errorMessage,
                "Username and password do not match any user in this service");
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"));
    }

    @Test
    public void TC4_lockedOutUser(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("locked_out_user");
        loginPage.enterPassword("letmein123");
        loginPage.clickLogin();

        String errorMessage = loginPage.getLoginError();
        Assert.assertEquals(errorMessage,
                "Epic sadface: Sorry, this user has been locked out.");
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"));
    }
    @Test
    public void TC5_successfulLogin(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("letmein123");
        loginPage.clickLogin();

        CatalogPage catalogPage = new CatalogPage(driver, wait);
        String productName = catalogPage.getProductName();
        Assert.assertEquals(productName, "Avocado");
    }
    @Test
    public void TC6_slow_Login(){
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.openLogin();
        loginPage.enterUsername("performance_user");
        loginPage.enterPassword("letmein123");
        loginPage.clickLogin();

        CatalogPage catalogPage = new CatalogPage(driver, wait);
        String productName = catalogPage.getProductName();
        Assert.assertEquals(productName, "Avocado");
    }
}
