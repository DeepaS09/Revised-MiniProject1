package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsandCart {
	

	
	    WebDriver driver;

	    private By addToCartButton = By.linkText("Add to cart");

	    public ProductDetailsandCart(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void addToCart() {
	        driver.findElement(addToCartButton).click();
	    }
	}


