package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By alertBtn        = By.id("alertButton");
    private By confirmBtn      = By.id("confirmButton");
    private By promptBtn       = By.id("promtButton");
    private By confirmResult   = By.id("confirmResult");
    private By promptResult    = By.id("promptResult");

    // Constructor
    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Simple alert
    public void triggerAlert() {
        driver.findElement(alertBtn).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    // Confirm alert - accept
    public void acceptConfirmAlert() {
        driver.findElement(confirmBtn).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    // Prompt alert - type text
    public void handlePromptAlert(String text) {
        driver.findElement(promptBtn).click();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().sendKeys(text);
        driver.switchTo().alert().accept();
    }

    public String getConfirmResult() {
        return driver.findElement(confirmResult).getText();
    }

    public String getPromptResult() {
        return driver.findElement(promptResult).getText();
    }
}