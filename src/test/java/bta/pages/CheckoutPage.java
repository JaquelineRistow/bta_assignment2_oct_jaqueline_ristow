package bta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By fullNameField = By.cssSelector("[data-test='full-name']");
    private By emailField = By.cssSelector("[data-test='email']");
    private By addressField = By.cssSelector("[data-test='address']");
    private By placeOrderButton = By.cssSelector("[data-test='place-order-button']");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    public void enterFullName(String fullName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameField))
                .sendKeys(fullName);
    }
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
                .sendKeys(email);
    }
    public void enterAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressField))
                .sendKeys(address);
    }
    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton))
                .click();
    }
}
