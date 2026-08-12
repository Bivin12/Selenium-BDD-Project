package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.time.Duration;


public class BulkTaggedLocationStepDef extends base {
    BulkUploadPage bulkUploadPage;

    @Given("Click Masters and Click Location")
    public void click_masters_and_click_location() throws InterruptedException {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev4, Constant.passDev4);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userFiveProd, Constant.passFiveProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.masterLocationTab().click();
        Thread.sleep(3000);
    }

    @When("Click ThreeDot and Upload Tagged Locations")
    public void click_three_dot_and_upload_tagged_locations() {
        bulkUploadPage.masterThreeDot().click();
        driver.findElement(By.xpath("//*[text()='Upload Tagged Locations']")).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - tagged location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Tagged Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Tagged Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            bulkUploadPage.uploadCSVLocation().click();
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Tagged Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @Then("Verify the File is Created or Not")
    public void verify_the_file_is_created_or_not() throws InterruptedException {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 33);
        driver.navigate().refresh();
        Thread.sleep(10000);
        bulkUploadPage.masterBackBtn().click();
        driver.quit();
    }
}