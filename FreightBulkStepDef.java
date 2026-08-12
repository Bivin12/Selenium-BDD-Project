package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class FreightBulkStepDef extends base {

    BulkUploadPage bulkUploadPage;
    Actions actions;

    @Given("Click Freight Orders Tab")
    public void click_freight_orders_tab() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("chrome", Constant.userOneProd, Constant.passOneProd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);

    }


    @When("Uploading CSV Files in loop")
    public void uploading_csv_files_in_loop() throws InterruptedException {
        for(int i=0;i<=100;i++) {
            bulkUploadPage.freightOrder().click();
            actions = new Actions(driver);
            actions.moveToElement(bulkUploadPage.threeDots());
            Thread.sleep(3000);
            actions.click(bulkUploadPage.threeDots()).build().perform();
            Thread.sleep(4000);
            bulkUploadPage.uploadFileBtn().click();
            if (driver.getCurrentUrl().contains("live")) {
                WebElement upload = bulkUploadPage.uploadBtn();
                Utils.waitForSeconds(driver, 3);
                upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Freight Order.csv");
            } else {
                WebElement upload = bulkUploadPage.uploadBtn();
                Utils.waitForSeconds(driver, 3);
                upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Freight Order.csv");
            }
            bulkUploadPage.submitBtn().click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.freightTrack().click();
            Utils.waitForSeconds(driver, 200);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
            System.out.println(i);
        }

    }

    @Then("Verify the File Upload Status")
    public void verify_the_file_upload_status() throws InterruptedException {
        Thread.sleep(3000);
        bulkUploadPage.freightOrder().click();
        bulkUploadPage.orderListing().click();
        driver.quit();

    }
}

