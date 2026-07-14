package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;												
import org.testng.Assert;
import org.testng.annotations.*;

import pageobjects.LoginPageModels;
import utilities.BaseTest;

import java.time.Duration;
import java.util.NoSuchElementException;

public class MenuCategories extends BaseTest {

    WebDriverWait wait;
    LoginPageModels loginpage;

    @BeforeMethod
    public void setup() {
   initializeDriver(); 
   driver.get("https://www.demoblaze.com/");
   wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   loginpage = new LoginPageModels(driver);
        
       
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"carouselExampleIndicators\"]/a[1]")));
        

    }

  
    @Test
    public void verifyLoginAndHomepageElements() {
      
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));
        Assert.assertTrue(loginBtn.isDisplayed(), "Login button is not visible");
        loginBtn.click();

        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        usernameField.sendKeys("maildeepavijapurkar@gmail.com");  
        passwordField.sendKeys("1234");  

        WebElement loginModalBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='logInModal']/div/div/div[3]/button[2]")));
        loginModalBtn.click();

       
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));

       
        By welcomeMessageLocator = By.id("nameofuser");
        WebElement welcomeMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessageLocator));
        Assert.assertTrue(welcomeMessage.isDisplayed(), "Welcome user message is not displayed");

       
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nava")));
        Assert.assertTrue(logo.isDisplayed(), "Logo is not visible on the homepage");

       
        WebElement homeMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Home")));
        WebElement contactMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Contact")));
        WebElement aboutMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("About")));
        Assert.assertTrue(homeMenu.isDisplayed(), "Home menu is not visible");
        Assert.assertTrue(contactMenu.isDisplayed(), "Contact menu is not visible");
        Assert.assertTrue(aboutMenu.isDisplayed(), "About menu is not visible");

        WebElement categoryPhones = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Phones")));
        WebElement categoryLaptops = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Laptops")));
        WebElement categoryMonitors = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Monitors")));
        Assert.assertTrue(categoryPhones.isDisplayed(), "Phones category is not visible");
        Assert.assertTrue(categoryLaptops.isDisplayed(), "Laptops category is not visible");
        Assert.assertTrue(categoryMonitors.isDisplayed(), "Monitors category is not visible");
    }
    
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
