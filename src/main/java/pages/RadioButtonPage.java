package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RadioButtonPage {

    private WebDriver driver;

    // Locators
    private By yesRadio       = By.cssSelector("label[for='yesRadio']");
    private By impressiveRadio = By.cssSelector("label[for='impressiveRadio']");
    private By successText    = By.className("mt-3");

    // Constructor
    public RadioButtonPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickYes() {
        driver.findElement(yesRadio).click();
    }

    public void clickImpressive() {
        driver.findElement(impressiveRadio).click();
    }

    public String getSelectedText() {
        return driver.findElement(successText).getText();
    }
}