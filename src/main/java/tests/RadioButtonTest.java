package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RadioButtonPage;
import utils.basetest;

public class RadioButtonTest extends basetest {

    @Test(priority = 1)
    public void testYesRadioButton() {
        driver.get("https://demoqa.com/radio-button");

        RadioButtonPage radioPage = new RadioButtonPage(driver);
        radioPage.clickYes();

        Assert.assertTrue(radioPage.getSelectedText()
            .contains("Yes"));
    }

    @Test(priority = 2)
    public void testImpressiveRadioButton() {
        driver.get("https://demoqa.com/radio-button");

        RadioButtonPage radioPage = new RadioButtonPage(driver);
        radioPage.clickImpressive();

        Assert.assertTrue(radioPage.getSelectedText()
            .contains("Impressive"));
    }
}