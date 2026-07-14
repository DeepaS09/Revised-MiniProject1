package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageProduct {

    WebDriver driver;

    private By categoryPhones = By.linkText("Phones");
    private By categoryLaptops = By.linkText("Laptops");
    private By categoryMonitors = By.linkText("Monitors");

    public HomePageProduct(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCategory(String category) {

        switch (category.toLowerCase()) {

            case "phones":
                driver.findElement(categoryPhones).click();
                break;

            case "laptops":
                driver.findElement(categoryLaptops).click();
                break;

            case "monitors":
                driver.findElement(categoryMonitors).click();
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid category: " + category);
        }
    }

    public void clickProduct(String productName) {
        driver.findElement(By.linkText(productName)).click();
    }
}