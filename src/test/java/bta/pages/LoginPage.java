package bta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameField = By.cssSelector("[data-test='username']");
    private By passwordField = By.cssSelector("[data-test='password']");
    private By loginButton = By.cssSelector("[data-test='login-button']");
    private By usernameError = By.cssSelector("[data-testid='username-error']");
    private By passwordError = By.cssSelector("[data-testid='password-error']");
    private By loginError = By.cssSelector("[data-testid='login-error']");


    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField))
                .sendKeys(username);
    }
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField))
                .sendKeys(password);
    }
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    public String getUsernameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError))
                .getText();
    }
    public String getPasswordError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError))
                .getText();
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    public void openLogin() {
        driver.findElement(By.cssSelector("[data-testid='nav-login']")).click();
    }
    public String getLoginError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginError))
                .getText();
    }


}
