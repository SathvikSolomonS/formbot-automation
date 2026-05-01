package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextBoxPage {

    private WebDriver driver;

    // Locators
    private By fullName     = By.id("userName");
    private By email        = By.id("userEmail");
    private By currentAddr  = By.id("currentAddress");
    private By permanentAddr = By.id("permanentAddress");
    private By submitBtn    = By.id("submit");

    // Output locators
    private By outputName   = By.id("name");
    private By outputEmail  = By.id("email");

    // Constructor
    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void fillForm(String name, String emailId,
                         String currAddr, String permAddr) {
        driver.findElement(fullName).sendKeys(name);
        driver.findElement(email).sendKeys(emailId);
        driver.findElement(currentAddr).sendKeys(currAddr);
        driver.findElement(permanentAddr).sendKeys(permAddr);
    }

    public void submitForm() {
        driver.findElement(submitBtn).click();
    }

    public String getOutputName() {
        return driver.findElement(outputName).getText();
    }

    public String getOutputEmail() {
        return driver.findElement(outputEmail).getText();
    }
}