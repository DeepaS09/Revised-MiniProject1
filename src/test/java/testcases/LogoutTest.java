package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import pageobjects.LoginPageModels;
import utilities.BaseTest;

import java.time.Duration;

public class LogoutTest extends BaseTest {

    WebDriverWait wait;
    LoginPageModels loginpagemodel;

    @BeforeMethod
    public void setUp() {
    	initializeDriver(); 
        driver.get("https://www.demoblaze.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        loginpagemodel = new LoginPageModels(driver);
        
       
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));
        loginBtn.click();
        
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        usernameField.sendKeys("maildeepavijapurkar@gmail.com");  
        passwordField.sendKeys("1234");  

        WebElement loginModalBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='logInModal']/div/div/div[3]/button[2]")));
        loginModalBtn.click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
    }

    @Test
    public void verifyLogoutFunctionality() {
        
        WebElement logoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout2")));
        Assert.assertTrue(logoutBtn.isDisplayed(), "Logout button is not visible");
        
        
        logoutBtn.click();
        
        
        wait.until(ExpectedConditions.urlToBe("https://www.demoblaze.com/index.html"));
        
        
        WebElement homeLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));
        Assert.assertTrue(homeLogo.isDisplayed(), "Home page did not load after logout");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
