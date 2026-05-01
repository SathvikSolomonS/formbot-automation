package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TextBoxPage;
import utils.basetest;

public class TextBoxTest extends basetest {

    @Test(priority = 1)
    public void testFillTextBox() {
        driver.get("https://demoqa.com/text-box");

        TextBoxPage textBoxPage = new TextBoxPage(driver);

        textBoxPage.fillForm(
            "Sathvik Solomon",
            "sathvik@gmail.com",
            "123 Main Street Bangalore",
            "456 Park Avenue Bangalore"
        );

        textBoxPage.submitForm();

        Assert.assertTrue(textBoxPage.getOutputName()
            .contains("Sathvik Solomon"));
        Assert.assertTrue(textBoxPage.getOutputEmail()
            .contains("sathvik@gmail.com"));
    }
}