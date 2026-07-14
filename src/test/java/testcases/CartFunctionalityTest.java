package testcases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;
import pageobjects.CartPage;
import utilities.BaseTest;

import java.util.List;

public class CartFunctionalityTest extends BaseTest {

    CartPage cartPage;

    @BeforeMethod
    public void setUp() {
    	
    	initializeDriver();
        driver.get("https://www.demoblaze.com/");
        cartPage = new CartPage(driver);

      
        driver.findElement(By.id("login2")).click();
        waitForVisibility(By.id("loginusername")).sendKeys("maildeepavijapurkar@gmail.com");
        waitForVisibility(By.id("loginpassword")).sendKeys("1234");
        waitForClickability(By.xpath("//*[@id='logInModal']//button[text()='Log in']")).click();

        waitForVisibility(By.id("nameofuser"));

      
        driver.findElement(By.linkText("Laptops")).click();
        waitForClickability(By.linkText("Sony vaio i5")).click();
        waitForClickability(By.linkText("Add to cart")).click();
        acceptAlert();

        driver.get("https://www.demoblaze.com/");
        waitForClickability(By.linkText("Laptops")).click();
        waitForClickability(By.linkText("Dell i7 8gb")).click();
        waitForClickability(By.linkText("Add to cart")).click();
        acceptAlert();
    }

    @Test
    public void verifyCartModificationAndClearing() throws InterruptedException {
        cartPage.openCart();
        Thread.sleep(2000); 

        List<WebElement> rowsBefore = driver.findElements(By.xpath("//tr[@class='success']"));
        Assert.assertTrue(rowsBefore.size() >= 2, "Not enough items in the cart to perform test.");

       
        int totalBefore = Integer.parseInt(driver.findElement(By.id("totalp")).getText());

    
        WebElement deleteButton = rowsBefore.get(0).findElement(By.linkText("Delete"));
        deleteButton.click();
        Thread.sleep(2000); 

        List<WebElement> rowsAfter = driver.findElements(By.xpath("//tr[@class='success']"));
        Assert.assertEquals(rowsAfter.size(), rowsBefore.size() - 1, "Item not deleted successfully.");

       
        int totalAfter = Integer.parseInt(driver.findElement(By.id("totalp")).getText());
        Assert.assertTrue(totalAfter < totalBefore, "Total not updated after item deletion.");

       
        for (WebElement row : rowsAfter) {
            row.findElement(By.linkText("Delete")).click();
            Thread.sleep(2000);
        }

        List<WebElement> finalRows = driver.findElements(By.xpath("//tr[@class='success']"));
        Assert.assertTrue(finalRows.size() == 0, "Cart is not empty after deleting all items.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    private WebElement waitForVisibility(By locator) {
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitForClickability(By locator) {
        return new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(locator));
    }

    private void acceptAlert() {
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                .until(org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}



