package testcases;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class SignUptests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com");
    }

    @Test
    public void testSignUpIsDisplayedAndCanSignUp() {
       
        By signUpBtnLocator = By.id("signin2");
        WebElement signUpBtn = wait.until(ExpectedConditions.elementToBeClickable(signUpBtnLocator));
        Assert.assertTrue(signUpBtn.isDisplayed(), "Sign up button is not displayed");

       
        signUpBtn.click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signInModal")));

        
        driver.findElement(By.id("sign-username")).sendKeys("mail1234demo@gmail.com");
        driver.findElement(By.id("sign-password")).sendKeys("Test@123"); 

        
        driver.findElement(By.xpath("//button[text()='Sign up']")).click();

       
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert says: " + alert.getText());
        alert.accept();
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
