package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PlaceOrderPage {

    WebDriver driver;

    private By name = By.id("name");
    private By country = By.id("country");
    private By city = By.id("city");
    private By card = By.id("card");
    private By month = By.id("month");
    private By year = By.id("year");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");

    public PlaceOrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillDetails(String nameVal, String countryVal, String cityVal,
                            String cardVal, String monthVal, String yearVal) {

        driver.findElement(name).sendKeys(nameVal);
        driver.findElement(country).sendKeys(countryVal);
        driver.findElement(city).sendKeys(cityVal);
        driver.findElement(card).sendKeys(cardVal);
        driver.findElement(month).sendKeys(monthVal);
        driver.findElement(year).sendKeys(yearVal);
    }

    public void confirmPurchase() {
        driver.findElement(purchaseBtn).click();
    }

    public void placeOrder(String nameVal, String countryVal, String cityVal,
                           String cardVal, String monthVal, String yearVal) {

        fillDetails(nameVal, countryVal, cityVal,
                    cardVal, monthVal, yearVal);

        confirmPurchase();
    }
}