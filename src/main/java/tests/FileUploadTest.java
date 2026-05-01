package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;
import utils.basetest;

public class FileUploadTest extends basetest {

    @Test(priority = 1)
    public void testFileUpload() {
        driver.get("https://demoqa.com/upload-download");

        FileUploadPage uploadPage = new FileUploadPage(driver);

        // Use the file we created on Desktop
        String filePath = "C:\\Users\\Sparshitha\\testfile.txt";
        uploadPage.uploadFile(filePath);

        Assert.assertTrue(uploadPage.isFileUploaded());
        Assert.assertTrue(uploadPage.getUploadedFileName()
            .contains("testfile.txt"));
    }
}