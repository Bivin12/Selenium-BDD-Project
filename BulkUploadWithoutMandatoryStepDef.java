package stepDefinitions;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import io.cucumber.java.en.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class BulkUploadWithoutMandatoryStepDef extends base {
    BulkUploadPage bulkUploadPage;
    String csValue;

    Actions actions;
    String value[][];

    String CNT;


    /*Shipment*/
    @Given("Click on Freight Order's Order Listing tab")
    public void click_on_freight_order_s_order_listing_tab() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.userSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        Thread.sleep(3000);
        bulkUploadPage.freightOrder().click();
        bulkUploadPage.orderListing().click();
        Thread.sleep(3000);

    }

    @When("Click Three dots and Click Upload Shipment button and Upload Shipment File")
    public void click_three_dots_and_click_upload_shipment_button_and_upload_shipment_file() throws InterruptedException, IOException, CsvException {
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button.btn.btn-orange.icon-list")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[.='Upload Shipment File']")).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Shipment.csv");
            bulkUploadPage.submitBtn().click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Shipment.csv");
            bulkUploadPage.submitBtn().click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Shipment.csv");
            driver.findElement(By.xpath("//button[@class='btn btn-blue']")).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Shipment.csv");
            driver.findElement(By.xpath("//button[@class='btn btn-blue']")).click();
        }
    }

    @Then("Track the Status and Capture the Error Details")
    public void track_the_status_and_capture_the_error_details() throws InterruptedException, IOException {
        Utils.waitForSeconds(driver, 3);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(2).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Shipment.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /*Indent*/
    @Given("Click on the Indent Management tab")
    public void click_on_the_indent_management_tab() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userTwoProd, Constant.passTwoProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.clickIndent().click();
        bulkUploadPage.clickIndentListTab().click();
    }

    @When("Click on Indent Listing in that Click on threeDots")
    public void click_on_indent_listing_in_that_click_on_three_dots() throws InterruptedException {
        Thread.sleep(5000);
        bulkUploadPage.indentThreeDot().click();
        Thread.sleep(3000);
        bulkUploadPage.indentUploadFile().click();
    }

    @Then("Click indent upload CSV file and choose file")
    public void click_indent_upload_csv_file_and_choose_file() throws InterruptedException, IOException, CsvException {

        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Indent.csv");
            Thread.sleep(5000);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Indent.csv");
            Thread.sleep(5000);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Indent.csv");
            Thread.sleep(5000);
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Indent.csv");
            Thread.sleep(5000);
        }
        bulkUploadPage.indentSubmitBtn().get(1).click();
        Thread.sleep(4000);
    }

    @Then("Track and Capture the Error Details")
    public void track_and_capture_the_error_details() throws IOException, InterruptedException {
        bulkUploadPage.indentTrackBtn().get(2).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Indent.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /*FreightOrder*/
    @Given("Click on the Freight Orders tab and Click On ThreeDots")
    public void click_on_the_freight_orders_tab_and_click_on_three_dots() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev2, Constant.passDev2);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userThreeProd, Constant.passThreeProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.freightOrder().click();
    }

    @When("Click on upload order file and Choose the file to Upload")
    public void click_on_upload_order_file_and_choose_the_file_to_upload() throws InterruptedException, IOException, CsvException {

        actions = new Actions(driver);
        actions.moveToElement(bulkUploadPage.threeDots());
        actions.click(bulkUploadPage.threeDots()).build().perform();
        Thread.sleep(4000);
        bulkUploadPage.uploadFileBtn().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live FO.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live FO.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live FO.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live FO.csv");
        }
        bulkUploadPage.submitBtn().click();
    }

    @Then("Track the File and Capture Error details and Back to Freight")
    public void track_the_file_and_capture_error_details_and_back_to_freight() throws InterruptedException, IOException {

        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.freightTrack().click();
        Utils.waitForSeconds(driver, 22);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Freight.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /*Auction*/

    @Given("Click on Auction Management tab in that Click on threeDots")
    public void click_on_auction_management_tab_in_that_click_on_three_dots() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userFourProd, Constant.passFourProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.clickAuction().click();
        Utils.waitForSeconds(driver, 5);
        bulkUploadPage.auctionThreeDot().click();

    }

    @When("Upload file in Auction Listing and Track the File")
    public void upload_file_in_auction_listing_and_track_the_file() throws IOException, CsvException {

        bulkUploadPage.auctionUpload().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        }
    }

    @Then("Capture the error details on Auction File")
    public void capture_the_error_details_on_auction_file() throws InterruptedException, IOException {

        Thread.sleep(3000);
        bulkUploadPage.auctionTrack().get(2).click();
        Thread.sleep(22000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Auction.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /* Customer */

    @Given("Click on Master and Click Customer")
    public void Click_on_Master_and_Click_Customer() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev4, Constant.passDev4);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userFiveProd, Constant.passFiveProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.customerTab().click();
    }

    @When("Click ThreeDot and Upload Customer CSV File")
    public void Click_ThreeDot_and_Upload_Customer_CSV_File() throws Throwable {

        bulkUploadPage.masterThreeDot().click();
        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.masterUploadCSV().click();
        Utils.waitForSeconds(driver, 2);
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @Then("Track the status and capture the error details")
    public void Track_the_status_and_capture_the_error_details() throws Throwable {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Customer.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /*Consignee*/

    @Given("Click on Master and Click Consignee")
    public void click_on_master_and_click_consignee() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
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
        bulkUploadPage.consigneesTab().click();
    }

    @When("Click ThreeDot and Upload Consignee CSV File")
    public void click_three_dot_and_upload_consignee_csv_file() throws IOException, CsvException, InterruptedException {

        bulkUploadPage.consigneeThreeDot().click();
        Thread.sleep(3000);
        bulkUploadPage.consigneeUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        }
    }

    @Then("Track the status and capture the error details on Consignee")
    public void track_the_status_and_capture_the_error_details_on_consignee() throws InterruptedException, IOException {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.consigneeTrack()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.consigneeTrack())).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Consignee.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }


    /*Driver*/
    @Given("Click on Master and Click Driver")
    public void click_on_master_and_click_driver() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userTwoProd, Constant.passTwoProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        Thread.sleep(5000);
        bulkUploadPage.masterPlatFormBtn().click();
        WebElement driverMaster = driver.findElement(By.xpath("//span[.='Driver Master']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", driverMaster);
        driverMaster.click();
        bulkUploadPage.driverThreeDot().click();
        bulkUploadPage.driverUploadCSV().click();
    }

    @When("Click ThreeDot and Upload Driver CSV File")
    public void click_three_dot_and_upload_driver_csv_file() throws IOException, CsvException {

        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Driver.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Driver.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Driver.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Driver.csv");
        }
        bulkUploadPage.driverSubmit().get(1).click();
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.driverTrack()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.driverTrack())).click();
    }

    @Then("Track the status and capture the error details on Driver")
    public void track_the_status_and_capture_the_error_details_on_driver() throws InterruptedException, IOException {

        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Driver.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }


    /*LocationLaneServiceability*/
    @Given("Upload File On Master PlatForm's Location and Track and capture the error")
    public void upload_file_on_master_plat_form_s_location_and_track_and_capture_the_error() throws InterruptedException, IOException, CsvException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev2, Constant.passDev2);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userThreeProd, Constant.passThreeProd);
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
        bulkUploadPage.masterThreeDot().click();
        if (driver.getCurrentUrl().contains("live")) {
            bulkUploadPage.uploadCSVLocation().click();
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Locations.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            bulkUploadPage.uploadCSVLocation().click();
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Locations.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            bulkUploadPage.uploadCSVLocation().click();
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Locations.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            bulkUploadPage.uploadCSVLocation().click();
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Locations.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Location.png");
        FileUtils.copyFile(src, dest);
    }

    @When("Back to Location and enters the lane")
    public void back_to_location_and_enters_the_lane() {

        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.laneTab().click();
        bulkUploadPage.masterThreeDot().click();
        driver.findElement(By.xpath("//span[.='Bulk Upload with Lane']")).click();
    }

    @When("Upload the File and Track it and Capture the error")
    public void upload_the_file_and_track_it_and_capture_the_error() throws InterruptedException, IOException, CsvException {

        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Lane.png");
        FileUtils.copyFile(src, dest);
    }

    @When("Back To Lane and Enters On Serviceability")
    public void back_to_lane_and_enters_on_serviceability() throws InterruptedException {

        Thread.sleep(5000);
        bulkUploadPage.masterPlatFormBtn().click();
        Thread.sleep(3000);
        bulkUploadPage.serviceabilityTab().click();
    }

    @Then("Upload the File and Track the Status")
    public void upload_the_file_and_track_the_status() throws InterruptedException, IOException, CsvException {

        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Serviceabilty.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Serviceabilty.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Serviceabilty.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Serviceabilty.cs");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Serviceability.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /*ProductMaterial*/
    @Given("Click master platform and click On product and Upload File")
    public void click_master_platform_and_click_on_product_and_upload_file() throws IOException, CsvException, InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userFourProd, Constant.passFourProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        Thread.sleep(5000);
        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.=' Product']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @When("Track the file Status and Capture the Error Detail and Back to Product")
    public void track_the_file_status_and_capture_the_error_detail_and_back_to_product() throws InterruptedException, IOException {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Product.png");
        FileUtils.copyFile(src, dest);
    }

    @When("Click Material On Master and Upload File")
    public void click_material_on_master_and_upload_file() throws IOException, CsvException {

        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.='Material Master']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Material.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Material.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Material.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Material.csv");
        }
        bulkUploadPage.fileSubmitBtn().get(1).click();
    }

    @Then("Track The File Status and Capture Error Details")
    public void track_the_file_status_and_capture_error_details() throws InterruptedException, IOException {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Material.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }


    /*VehicleTypeList*/
    @Given("On Master Platform Click on VehicleType and Upload a File")
    public void on_master_platform_click_on_vehicle_type_and_upload_a_file() throws IOException, CsvException {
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
        driver.findElement(By.xpath("//span[.='Vehicle Type']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @When("Track it and Capture the error details and Back to VehicleType")
    public void track_it_and_capture_the_error_details_and_back_to_vehicle_type() throws InterruptedException, IOException {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Vehicle Type.png");
        FileUtils.copyFile(src, dest);
    }

    @When("Enter on VehicleList and Upload a File")
    public void enter_on_vehicle_list_and_upload_a_file() throws IOException, CsvException {

        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.='Vehicle List']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @Then("Track it and Capture the Error Details")
    public void track_it_and_capture_the_error_details() throws InterruptedException, IOException {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Vehicle List.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /* Contract */

    @Given("On Procurement Clicks On Contract")
    public void on_procurement_clicks_on_contract() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev2, Constant.passDev2);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userThreeProd, Constant.passThreeProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.procurement().click();
        Thread.sleep(3000);
    }

    @When("Upload a Contract File and Track the File")
    public void upload_a_contract_file_and_track_the_file() throws InterruptedException, IOException, CsvException {
        bulkUploadPage.threeDot().click();
        bulkUploadPage.bulkUpload().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for (int i = 1; i <12; i++) {
                base.writeCSV("/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv", i, 5, date);
            }

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for (int i = 1; i <12; i++) {
                base.writeCSV("/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv", i, 5, date);
            }

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for (int i = 1; i <12; i++) {
                base.writeCSV("/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv", i, 5, date);
            }

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for (int i = 1; i <12; i++) {
                base.writeCSV("/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv", i, 5, date);
            }

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. - Live Contract.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @Then("Capture the Error Details")
    public void capture_the_error_details() throws InterruptedException, IOException {
        bulkUploadPage.fileTrackBtn().click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/Contract.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }

    /* SO */

    @Given("Click FO and Click SO")
    public void click_fo_and_click_so() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.freightOrder().click();
        bulkUploadPage.SO().click();
    }

    @When("Upload a File and Track the File")
    public void upload_a_file_and_track_the_file() {
        bulkUploadPage.threeDot().click();
        bulkUploadPage.bulkUpload().click();
    }

    @Then("Verify the Error Status of SO")
    public void verify_the_error_status_of_so() throws InterruptedException, IOException {
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live SO.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live SO.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live SO.csv");
        } else  {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Error CSV/Bulk Upload Error. -Live SO.csv");
        }
        bulkUploadPage.submit().click();
        Thread.sleep(3000);
        bulkUploadPage.trackBtn().get(2).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/resources/SO.png");
        FileUtils.copyFile(src, dest);
        driver.quit();
    }
}