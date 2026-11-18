package bta.tests;

import bta.BaseTest;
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
}
