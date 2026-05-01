package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;
import utils.basetest;

public class AlertsTest extends basetest {

    @Test(priority = 1)
    public void testSimpleAlert() {
        driver.get("https://demoqa.com/alerts");

        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.triggerAlert();

        // If we reach here without exception alert was handled
        Assert.assertTrue(true);
    }

    @Test(priority = 2)
    public void testConfirmAlert() {
        driver.get("https://demoqa.com/alerts");

        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.acceptConfirmAlert();

        Assert.assertTrue(alertsPage.getConfirmResult()
            .contains("Ok"));
    }

    @Test(priority = 3)
    public void testPromptAlert() {
        driver.get("https://demoqa.com/alerts");

        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.handlePromptAlert("Sathvik");

        Assert.assertTrue(alertsPage.getPromptResult()
            .contains("Sathvik"));
    }
}