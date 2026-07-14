package testcases;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class ProductDetailsAndCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();  
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
    }

    @Test
    public void testProductDetailsAndAddToCart() {
       
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Samsung galaxy s6")));
        product.click();

 
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("name")));

       
        String title = driver.findElement(By.className("name")).getText();
        Assert.assertEquals(title, "Samsung galaxy s6", "Product title mismatch");

       
        String price = driver.findElement(By.className("price-container")).getText();
        Assert.assertTrue(price.contains("$360"), "Price mismatch or not found");

      
        String description = driver.findElement(By.id("more-information")).getText();
        Assert.assertTrue(description.toLowerCase().contains("samsung"), "Description missing or incorrect");

        
        driver.findElement(By.linkText("Add to cart")).click();

     
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

      
        driver.findElement(By.id("cartur")).click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("success")));
        List<WebElement> cartRows = driver.findElements(By.xpath("//tr[@class='success']"));
        Assert.assertEquals(cartRows.size(), 1, "Cart should have 1 product");
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}


