package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageModels {

    WebDriver driver;

    private By loginLink = By.id("login2");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginButton = By.xpath("//button[text()='Log in']");
    private By welcomeUser = By.id("nameofuser");

    public LoginPageModels(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginLink).isDisplayed();
    }

    public void login(String username, String password) {

        driver.findElement(loginLink).click();

        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();
    }

    public String getWelcomeMessage() {
        return driver.findElement(welcomeUser).getText();
    }
}