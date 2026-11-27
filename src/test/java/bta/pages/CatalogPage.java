package bta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CatalogPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productName = By.cssSelector("[data-testid='product-name']");
    private By productPrice = By.cssSelector("[data-testid='product-price']");
    private By cartIcon = By.cssSelector("[data-testid='nav-cart']");

    public CatalogPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon))
                .click();
    }
    public void addToCart(String productName) {
        By addToCartButton = By.cssSelector("[data-test='add-to-cart-"+ productName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton))
                .click();
    }
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName))
                .getText();
    }
    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice))
                .getText();
    }
}
