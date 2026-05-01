package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {

    private WebDriver driver;

    // Locators
    private By uploadInput  = By.id("uploadFile");
    private By uploadedPath = By.id("uploadedFilePath");

    // Constructor
    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void uploadFile(String filePath) {
        driver.findElement(uploadInput).sendKeys(filePath);
    }

    public String getUploadedFileName() {
        return driver.findElement(uploadedPath).getText();
    }

    public boolean isFileUploaded() {
        return driver.findElements(uploadedPath).size() > 0;
    }
}