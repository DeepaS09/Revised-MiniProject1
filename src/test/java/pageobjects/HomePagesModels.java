package pageobjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePagesModels {
	WebDriver driver;

	    
	    private By loginLink = By.id("login2");
	    private By signUpLink = By.id("signin2");
	    private By cartLink = By.id("cartur");

	    
	    public HomePagesModels(WebDriver driver) {
	        this.driver = driver;
	    }

	    
	    public void openLoginModal() {
	        driver.findElement(loginLink).click();
	    }

	    public void openSignUpModal() {
	        driver.findElement(signUpLink).click();
	    }

	    public void goToCart() {
	        driver.findElement(cartLink).click();
	    }
	}


