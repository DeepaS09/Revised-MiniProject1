package testcases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageobjects.LoginPageModels;
import utilities.BaseTest;
import utilities.DataProviderClass;

public class LoginTests extends BaseTest {

    WebDriverWait wait;
    LoginPageModels loginPage;

    @BeforeMethod
    public void setup() {

        initializeDriver();

        driver.get("https://www.demoblaze.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        loginPage = new LoginPageModels(driver);
    }

    @Test(dataProvider = "LoginData",
          dataProviderClass = DataProviderClass.class)
    public void testLogin(String username, String password) {

        Assert.assertTrue(
                loginPage.isLoginButtonDisplayed(),
                "Login button is not visible");

        loginPage.login(username, password);

        wait.until(driver ->
                loginPage.getWelcomeMessage().contains("Welcome"));

        Assert.assertTrue(
                loginPage.getWelcomeMessage().contains("Welcome"),
                "Login failed");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}