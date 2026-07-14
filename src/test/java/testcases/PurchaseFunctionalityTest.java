package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageobjects.CartPage;
import pageobjects.HomePageProduct;
import pageobjects.LoginPageModels;
import pageobjects.PlaceOrderPage;
import pageobjects.ProductDetailsandCart;
import utilities.BaseTest;

public class PurchaseFunctionalityTest extends BaseTest {

WebDriverWait wait;

LoginPageModels loginPage;
HomePageProduct homePageProduct;
ProductDetailsandCart productPage;
CartPage cartPage;
PlaceOrderPage placeOrderPage;

@BeforeMethod
public void setup() {

    initializeDriver();

    driver.get("https://www.demoblaze.com/");

    wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    loginPage = new LoginPageModels(driver);
    homePageProduct = new HomePageProduct(driver);
    productPage = new ProductDetailsandCart(driver);
    cartPage = new CartPage(driver);
    placeOrderPage = new PlaceOrderPage(driver);

    loginPage.login("maildeepavijapurkar@gmail.com", "1234");

    wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("nameofuser")));

    homePageProduct.clickCategory("laptops");

    wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("tbodyid")));

    homePageProduct.clickProduct("Sony vaio i5");

    productPage.addToCart();

    acceptAlert();

    cartPage.openCart();
}

@Test
public void verifyPurchaseProcess() {

    cartPage.clickPlaceOrder();

    wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("name")));

    placeOrderPage.placeOrder(
            "Test User",
            "India",
            "Pune",
            "1234567890123456",
            "April",
            "2025");

    WebElement confirmationPopup =
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("sweet-alert")));

    Assert.assertTrue(
            confirmationPopup.isDisplayed(),
            "Confirmation popup not displayed");

    Assert.assertTrue(
            confirmationPopup.getText()
                    .contains("Thank you for your purchase!"),
            "Purchase success message not found");

    WebElement okButton =
            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[text()='OK']")));

    okButton.click();
}

@AfterMethod
public void tearDownTest() {

    if (driver != null) {
        driver.quit();
    }
}

private void acceptAlert() {

    wait.until(ExpectedConditions.alertIsPresent());

    driver.switchTo().alert().accept();

}


}
