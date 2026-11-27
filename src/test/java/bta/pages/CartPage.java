package bta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItem = By.cssSelector("[data-testid='cart-item-avocado']");
    private By removeButton = By.cssSelector("[data-test='remove-avocado']");
    private By quantityField = By.cssSelector("[data-test='quantity-avocado']");
    private By lineTotal = By.cssSelector("[data-testid='line-total-avocado']");
    private By checkoutButton = By.cssSelector("[data-test='checkout-button']");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }
    public void removeProduct() {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                wait.until(ExpectedConditions.visibilityOfElementLocated(removeButton))
        );
        wait.until(ExpectedConditions.elementToBeClickable(removeButton))
                .click();
    }
    public boolean isProductDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem))
                .isDisplayed();
    }
    public void waitUntilCartIsEmpty() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cartItem));
    }
    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton))
                .click();
    }

}
