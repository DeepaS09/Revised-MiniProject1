package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class AddContactPage {

    WebDriver driver;

    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By birthdateField = By.id("birthdate");
    private By saveButton = By.xpath("//button[text()='Save']");
    private By errorMessage = By.cssSelector(".error");

    public AddContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillContactForm(String firstName,
                                String lastName,
                                String email,
                                String phone,
                                String birthdate) {

        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);

        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        if (!phone.isEmpty()) {
            driver.findElement(phoneField).clear();
            driver.findElement(phoneField).sendKeys(phone);
        }

        if (!birthdate.isEmpty()) {
            driver.findElement(birthdateField).clear();
            driver.findElement(birthdateField).sendKeys(birthdate);
        }
    }

    public void submit() {
        driver.findElement(saveButton).click();
    }

    public boolean isAnyErrorVisible() {
        return driver.findElements(errorMessage).size() > 0;
    }

    public boolean isDuplicateErrorShown() {
        return driver.getPageSource().toLowerCase().contains("duplicate");
    }

    public boolean isDateErrorShown() {
        return driver.getPageSource().toLowerCase().contains("invalid")
                || driver.getPageSource().toLowerCase().contains("date");
    }

    public boolean isContactPresent(String fullName) {

        try {
            return driver.findElement(
                    By.xpath("//h2[text()='" + fullName + "']"))
                    .isDisplayed();

        } catch (NoSuchElementException e) {
            return false;
        }
    }
}