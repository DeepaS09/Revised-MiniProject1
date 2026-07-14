package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Invalid {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://thinking-tester-contact-list.herokuapp.com/");
    }

    @Test
    public void checkErrorElementsAfterInvalidLogin() {
        // Enter invalid credentials
        WebElement emailField = driver.findElement(By.id("email"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login"));

        emailField.sendKeys("invalid@domain.com");
        passwordField.sendKeys("wrongPassword");
        loginButton.click();

        // Wait a bit to allow error message to appear
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Get all elements on the page
        List<WebElement> allElements = driver.findElements(By.xpath("//*"));
        System.out.println("====== Extracting All Visible Text After Invalid Login ======");
        for (WebElement el : allElements) {
            try {
                String text = el.getText().trim();
                if (!text.isEmpty()) {
                    System.out.println("Tag: " + el.getTagName() + " | Text: " + text);
                }
            } catch (Exception e) {
                // Ignore elements that cause issues
            }
        }
        System.out.println("=============================================================");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
