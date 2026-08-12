package stepDefinitions;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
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

public class BulkUploadStep extends base {
    String locationCode;
    String location;
    BulkUploadPage bulkUploadPage;
    Actions actions;
    String CNT;
    String value[][];
    String integrationId;
    String sku;
    String skuCode;
    String vehicleType;

    @Given("Click on the Indent Management tab and Click Indent Listing")
    public void click_on_the_indent_management_tab_and_click_indent_listing() throws IOException, InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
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
        bulkUploadPage.clickIndent().click();
        Thread.sleep(3000);
        bulkUploadPage.clickIndentListTab().click();
    }

    @When("Click on threeDots and click indent upload CSV file and choose file")
    public void click_on_three_dots_and_click_indent_upload_csv_file_and_choose_file() throws InterruptedException, IOException, CsvException {
        bulkUploadPage.indentThreeDot().click();
        bulkUploadPage.indentUploadFile().click();
        if (driver.getCurrentUrl().contains("live")) {
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - indent .csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i < 2; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - indent .csv", i, 2, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - indent .csv");
            Thread.sleep(5000);
        } else if (driver.getCurrentUrl().contains("ai")) {

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i < 2; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent.csv", i, 2, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent.csv");
            Thread.sleep(5000);
        } else if (driver.getCurrentUrl().contains("tech")) {

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Indent.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i < 2; i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Indent.csv", i, 2, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Indent.csv");
            Thread.sleep(5000);
        } else {
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site indent.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i < 2; i++) {
                base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site indent.csv", i, 2, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site indent.csv");
            Thread.sleep(5000);
        }
        bulkUploadPage.indentSubmitBtn().get(1).click();
        Thread.sleep(4000);
    }

    @Then("File upload successfully")
    public void file_upload_successfully() throws InterruptedException {
        bulkUploadPage.indentTrackBtn().get(2).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        bulkUploadPage.clickIndent().click();
        bulkUploadPage.clickIndentListTab().click();
        Thread.sleep(10000);
        bulkUploadPage.indentDetails().get(0).click();
        driver.quit();
    }

    /*FreightOrder*/
    @Given("Click on the Freight Orders tab")
    public void click_on_the_freight_orders_tab() throws IOException, InterruptedException {
        try {
            System.out.println(date());
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userTwoProd, Constant.passTwoProd);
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
        Thread.sleep(3000);
    }

    @When("Click on threeDots and Click on upload order file and Choose file")
    public void click_on_three_dots_and_click_on_upload_order_file_and_choose_file() throws InterruptedException, IOException, CsvException {
        actions = new Actions(driver);
        actions.moveToElement(bulkUploadPage.threeDots());
        actions.click(bulkUploadPage.threeDots()).build().perform();
        Thread.sleep(3000);
        bulkUploadPage.uploadFileBtn().click();

        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Freight Order.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Freight Order.csv", i, 14, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Freight Order.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod of FO (10).csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[16];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 3; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - prod of FO (10).csv", i, 16, date);
            }

            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod of FO (10).csv");
        } else if (driver.getCurrentUrl().contains("tech")) {

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech FO.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[16];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 3; i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech FO.csv", i, 16, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech FO.csv");
        } else {

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site FO.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site FO.csv", i, 14, date);
            }

            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site FO.csv");
        }
        bulkUploadPage.submitBtn().click();
        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.freightTrack().click();
        Utils.waitForSeconds(driver, 25);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
    }

    @Then("File upload Successfully and Click order listing and also save the shipment details")
    public void file_upload_successfully_and_click_order_listing_and_also_save_the_shipment_details() throws InterruptedException {
        bulkUploadPage.freightOrder().click();
        bulkUploadPage.orderListing().click();
        Thread.sleep(9000);
        bulkUploadPage.detailsBtn().get(0).click();
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.shipmentBtn())).click();
        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.saveBtn().click();
        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.okkBtn().click();
        driver.quit();
    }

    /*MasterPlatFormCustomer*/
    @Given("^On MasterPlatform Click On Customer$")
    public void on_MasterPlatform_Click_On_Customer() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev2, Constant.passDev2);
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
        Thread.sleep(3000);
        bulkUploadPage.customerTab().click();
    }

    @When("^Upload a file on Customer and Submit$")
    public void upload_a_file_on_Customer_and_Submit() throws Throwable {

        bulkUploadPage.masterThreeDot().click();
        Utils.waitForSeconds(driver, 3);
        bulkUploadPage.masterUploadCSV().click();
        Utils.waitForSeconds(driver, 2);
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            value = new String[][]{{"Tamizh" + Utils.Random(), "Tamizh Corp" + Utils.Random(), "tamizh" + Utils.Random() + "@gmail.com", "29AWQWA" + Utils.Random() + "H1ZF", "AWHPT" + Utils.Random() + "N", "910052" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 6; j++) {
                    base.writeCSV("/resources/Bulk Upload CSV/Bulk upload.Customer.csv", i, j, value[i - 1][j]);
                }
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload.Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();

        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            value = new String[][]{{"Tamizh" + Utils.Random(), "Tamizh Corp" + Utils.Random(), "tamil" + Utils.Random() + "@gmail.com", "29AWQWA" + Utils.Random() + "H1ZF", "AWHPT" + Utils.Random() + "N", "910052" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 6; j++) {
                    base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload.Customer.csv", i, j, value[i - 1][j]);
                }
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload.Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            value = new String[][]{{"Tamizh" + Utils.Random(), "Tamizh Corp" + Utils.Random(), "tamil" + Utils.Random() + "@gmail.com", "29AWQWA" + Utils.Random() + "H1ZF", "AWHPT" + Utils.Random() + "N", "910052" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 6; j++) {
                    base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Customer.csv", i, j, value[i - 1][j]);
                }
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            value = new String[][]{{"Tamizh" + Utils.Random(), "Tamizh Corp" + Utils.Random(), "tamil" + Utils.Random() + "@gmail.com", "29AWQWA" + Utils.Random() + "H1ZF", "AWHPT" + Utils.Random() + "N", "910052" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 6; j++) {
                    base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Customer.csv", i, j, value[i - 1][j]);
                }
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Customer.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @Then("^Track the File on Customer$")
    public void track_the_File_on_Customer() throws Throwable {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        bulkUploadPage.masterFilterBtn().get(0).click();
        bulkUploadPage.fieldSearchBox().sendKeys(value[0][0]);
        bulkUploadPage.selectField().click();
        bulkUploadPage.masterApplyFilter().click();
        driver.quit();

    }

    /* Consignee */
    @Given("On MaterPlatform Click On consignees")
    public void On_MaterPlatform_Click_On_consignees() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userFourProd, Constant.passFourProd);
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
        Thread.sleep(3000);
        bulkUploadPage.consigneesTab().click();
        Thread.sleep(3000);
    }

    @When("Upload a file and Submit")
    public void Upload_a_file_and_Submit() throws InterruptedException {
        bulkUploadPage.consigneeThreeDot().click();
        Thread.sleep(3000);
        bulkUploadPage.consigneeUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload.Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload.Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Consigne.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Consignee.csv");
            bulkUploadPage.consigneeSubmit().get(1).click();
        }
    }

    @Then("Track the Upload File On Consignees")
    public void Track_the_Upload_File_On_Consignees() throws InterruptedException {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.consigneeTrack()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.consigneeTrack())).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter Consignee name']")).sendKeys("selvan");
        driver.findElement(By.cssSelector("ul[role='listbox']>li:first-of-type")).click();
        driver.findElement(By.cssSelector("button[class^='btn btn-blue w']")).click();
        driver.quit();
    }

    /* Driver */
    @Given("Enter Master Platform's Driver Master")
    public void Enter_Master_Platform_s_Driver_Master() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userOneProd, Constant.passOneProd);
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
        WebElement driverMaster = driver.findElement(By.xpath("//span[.='Driver Master']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", driverMaster);
        driverMaster.click();
        bulkUploadPage.driverThreeDot().click();
        bulkUploadPage.driverUploadCSV().click();
    }

    @When("Upload a File on it")
    public void Upload_a_File_on_it() throws InterruptedException {
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Driver.csv", 1, 4, "gt-90-" + Utils.Random());
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Driver.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Driver.csv", 1, 4, "gt-90-" + Utils.Random());
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Driver.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Driver.csv", 1, 4, "gt-90-" + Utils.Random());
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Driver.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Driver.csv", 1, 4, "gt-90-" + Utils.Random());
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Driver.csv");
        }
        bulkUploadPage.driverSubmit().get(1).click();
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.driverTrack()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.driverTrack())).click();
    }

    @Then("Track a File Status")
    public void Track_a_File_Status() throws InterruptedException {
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        driver.quit();
    }

    /*Auction Steps*/

    @Given("^Click on Auction Management tab$")
    public void click_on_Auction_Management_tab() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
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
        bulkUploadPage.clickAuction().click();
    }

    @When("^Click on threeDots and Upload file in Auction Listing$")
    public void click_on_threeDots_and_Upload_file_in_Auction_Listing() throws Throwable {

        bulkUploadPage.auctionThreeDot().click();
        bulkUploadPage.auctionUpload().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. auction.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[8];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. auction.csv", i, 8, date);
            }

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod auction (1).csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[8];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - prod auction (1).csv", i, 8, date);
            }
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod auction (1).csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Auction.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[8];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Auction.csv", i, 8, date);
            }
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        } else {
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. auction.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[8];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 2; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. auction.csv", i, 8, date);
            }
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site auction.csv");
            bulkUploadPage.auctionSubmit().get(1).click();
        }
    }

    @Then("^Track the File and Verify the Live Status of Auction$")
    public void track_the_File_and_Verify_the_Live_Status_of_Auction() throws Throwable {

        Thread.sleep(3000);
        bulkUploadPage.auctionTrack().get(2).click();
        Thread.sleep(20000);
        driver.navigate().refresh();
        Thread.sleep(10000);
        bulkUploadPage.clickAuction().click();
        String verifyStatus = bulkUploadPage.liveStatus().getText();
        if (verifyStatus.equals("Live")) {
            bulkUploadPage.auctionViewBtn().get(0).click();
            driver.quit();
        }
    }

    /*ProductMaterialTest*/
    @Given("^On master Platform Click On Product and Upload File$")
    public void on_master_Platform_Click_On_Product_and_Upload_File() throws Throwable {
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
        Thread.sleep(5000);
        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.=' Product']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Product.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[0];
            System.out.println(csValue);

            String value = csValue.split(" ")[1];
            sku = allData.get(1)[1] + " ";
            sku += Integer.valueOf(value) + 1;
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Product.csv", 1, 0, sku);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Product.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[0];
            System.out.println(csValue);

            String value = csValue.split(" ")[1];
            sku = allData.get(1)[1] + " ";
            sku += Integer.valueOf(value) + 1;
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Product.csv", 1, 0, sku);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Product.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[0];
            System.out.println(csValue);

            String value = csValue.split(" ")[1];
            sku = allData.get(1)[1] + " ";
            sku += Integer.valueOf(value) + 1;
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Product.csv", 1, 0, sku);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Product.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[0];
            System.out.println(csValue);

            String value = csValue.split(" ")[1];
            sku = allData.get(1)[1] + " ";
            sku += Integer.valueOf(value) + 1;
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Product.csv", 1, 0, sku);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Product.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @When("^Track the file Status and Back to Product$")
    public void track_the_file_Status_and_Back_to_Product() throws Throwable {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        bulkUploadPage.masterBackBtn().click();
        Thread.sleep(5000);
        skuCode = driver.findElement(By.xpath("(//div[contains(@style,'white-space:')])[3]")).getText();
    }

    @When("^Enters On Material On Master Platform and Upload File$")
    public void enters_On_Material_On_Master_Platform_and_Upload_File() throws Throwable {

        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.='Material Master']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            String withOrWithout = null;
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - materialWithBulk.csv", 1, 1, null);
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - materialWithBulk.csv", 1, 2, "" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - materialWithBulk.csv", 1, 4, skuCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - materialWithBulk.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            String withOrWithout = null;
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - materialWithBulk.csv", 1, 1, null);
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - materialWithBulk.csv", 1, 2, "" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - materialWithBulk.csv", 1, 4, skuCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - materialWithBulk.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            String withOrWithout = null;
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Material With Bulk.csv", 1, 1, null);
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Material With Bulk.csv", 1, 2, "" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Material With Bulk.csv", 1, 4, skuCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Material With Bulk.csv");
        } else {
            String withOrWithout = null;
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Material With Bulk.csv", 1, 1, null);
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Material With Bulk.csv", 1, 2, "" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Material With Bulk.csv", 1, 4, skuCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Material With Bulk.csv");
        }
        bulkUploadPage.fileSubmitBtn().get(1).click();
    }

    @Then("^Track The File Status$")
    public void track_The_File_Status() throws Throwable {

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        driver.quit();
    }

    /* ContractAndMonthlyDieselTest*/

    @Given("Go to Procurement and Clicks On Contract")
    public void go_to_Procurement_and_Clicks_On_Contract() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev2, Constant.passDev2);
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

    @When("Upload a Contract File and Track the Contract File")
    public void upload_a_Contract_File_and_Track_the_Contract_File() throws Throwable {

        bulkUploadPage.threeDot().click();
        bulkUploadPage.bulkUpload().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - contact bulk upload (1).csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[8];
            System.out.println(csValue);
            int referId = Integer.valueOf(csValue);
            referId = referId + 1;
            String referenceId = String.valueOf(referId);

            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - contact bulk upload (1).csv", i, 5, date);
            }
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - contact bulk upload (1).csv", 1, 8, referenceId);

            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - contact bulk upload (1).csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[8];
            System.out.println(csValue);
            int referId = Integer.valueOf(csValue);
            referId = referId + 1;
            String referenceId = String.valueOf(referId);

            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - contract.csv", i, 5, date);
            }

            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - contract.csv", 1, 8, referenceId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - contract.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Contract upload.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[8];
            System.out.println(csValue);
            int referId = Integer.valueOf(csValue);
            referId = referId + 1;
            String referenceId = String.valueOf(referId);

            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Contract upload.csv", i, 5, date);
            }

            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Contract upload.csv", 1, 8, referenceId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Contract upload.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        } else {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site contract upload.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[8];
            System.out.println(csValue);
            int referId = Integer.valueOf(csValue);
            referId = referId + 1;
            String referenceId = String.valueOf(referId);

            String dateAndTime = allData.get(1)[5];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site contract upload.csv", i, 5, date);
            }

            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site contract upload.csv", 1, 8, referenceId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site contract upload.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
        }

        bulkUploadPage.fileTrackBtn().click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
    }

    @When("Verify the File Status Pending and Get the CNT and Approve the File To Active")
    public void verify_the_File_Status_Pending_and_Get_the_CNT_and_Approve_the_File_To_Active() throws Throwable {

        bulkUploadPage.procurement().click();
        String text = bulkUploadPage.verifyPending().getText();
        if (text.equalsIgnoreCase("Pending")) {
            Thread.sleep(7000);
            CNT = driver.findElement(By.xpath("(//div[contains(.,'CNT')])[11]")).getText();
            bulkUploadPage.verifyViewBtn().get(0).click();
            Thread.sleep(5000);
            bulkUploadPage.approveBtn().click();
            Thread.sleep(5000);
            bulkUploadPage.approveOk().click();
        }
    }

    @When("Go to MonthlyDieselRate and upload the File With same CNT on Contract")
    public void go_to_MonthlyDieselRate_and_upload_the_File_With_same_CNT_on_Contract() throws Throwable {

        bulkUploadPage.procurement().click();
        Thread.sleep(3000);
        bulkUploadPage.mdr().click();
        Utils.waitForSeconds(driver, 5);
        bulkUploadPage.clickThreeDot().click();
        bulkUploadPage.uploadCSVFile().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            base.writeCSV("/resources/Bulk Upload CSV/monthlydieselrates. - diesel rate.csv", 1, 0, CNT);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/monthlydieselrates. - diesel rate.csv");
            bulkUploadPage.submit().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            base.writeCSV("/resources/Bulk Upload Prod CSV/monthlydieselrates. - diesel rate.csv", 1, 0, CNT);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/monthlydieselrates. - diesel rate.csv");
            bulkUploadPage.submit().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            base.writeCSV("/resources/Bulk Upload Tech/monthlydieselrates. - diesel rate.csv", 1, 0, CNT);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/monthlydieselrates. - diesel rate.csv");
            bulkUploadPage.submit().click();
            Utils.waitForSeconds(driver, 3);
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            base.writeCSV("/resources/Bulk Upload Site/monthlydieselrates. - diesel rate.csv", 1, 0, CNT);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/monthlydieselrates. - diesel rate.csv");
            bulkUploadPage.submit().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @Then("Track the File after Terminate the File Status On Contract")
    public void track_the_File_after_Terminate_the_File_Status_On_Contract() throws Throwable {

        bulkUploadPage.trackBtn().get(2).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 10);
        bulkUploadPage.procurement().click();
        String text_One = bulkUploadPage.verifyActive().get(0).getText();
        if (text_One.equalsIgnoreCase("Active")) {
            bulkUploadPage.verifyViewBtn().get(0).click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.terminateBtn().get(0).click();
            Thread.sleep(3000);
            bulkUploadPage.confirmTerminateBtn().get(2).click();
            Thread.sleep(3000);
            bulkUploadPage.okTerminate().click();
            driver.quit();
        }
    }

    /* Vehicle Type and List */

    @Given("On Master Platform Clicks on VehicleType and Upload a File")
    public void On_Master_Platform_Clicks_on_VehicleType_and_Upload_a_File() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userFourProd, Constant.passFourProd);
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
        Thread.sleep(3000);
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            vehicleType = "LargeTruck" + Utils.Random();
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Vehicle Type.csv", 1, 0, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Vehicle Type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            vehicleType = "LargeTruck" + Utils.Random();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Vehicle Type.csv", 1, 0, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Vehicle Type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            vehicleType = "LargeTruck" + Utils.Random();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Vehicle Type.csv", 1, 0, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Vehicle Type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            vehicleType = "LargeTruck" + Utils.Random();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Vehicle Type.csv", 1, 0, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Vehicle Type.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @When("Track it and Back to VehicleType and Get the VehicleType")
    public void Track_it_and_Back_to_VehicleType_and_Get_the_VehicleType() throws Throwable {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
    }

    @When("Enters on VehicleList and Upload a File")
    public void Enters_on_VehicleList_and_Upload_a_File() throws Throwable {
        bulkUploadPage.masterPlatFormBtn().click();
        driver.findElement(By.xpath("//span[.='Vehicle List']")).click();
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Vehicle List.csv", 1, 0, "TN-03AB-" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Vehicle List.csv", 1, 1, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Vehicle List.csv", 1, 0, "TN-03AB-" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Vehicle List.csv", 1, 1, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Vehicle List.csv", 1, 0, "TN-03AB-" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Vehicle List.csv", 1, 1, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Vehicle List.csv", 1, 0, "TN-03AB-" + Utils.Random());
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Vehicle List.csv", 1, 1, vehicleType);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Vehicle List.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
    }

    @Then("Track it and verify the status and Back To VehicleList")
    public void Track_it_and_verify_the_status_and_Back_To_VehicleList() throws Throwable {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        driver.quit();
    }

    /* Location Lane Serviceability */

    @Given("Upload File On Master PlatForm's Location and Track it")
    public void Upload_File_On_Master_PlatForm_s_Location_and_Track_it() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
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
        bulkUploadPage.masterThreeDot().click();
        if (driver.getCurrentUrl().contains("live")) {
            bulkUploadPage.uploadCSVLocation().click();
            value = new String[][]{{"karnal sec" + Utils.Random(), "Sector" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Location.csv", i, j, value[i - 1][j]);
                }
            }
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Location.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[15];
            System.out.println(csValue);
            int integrateId = Integer.valueOf(csValue);
            integrateId = integrateId + 1;
            String integrate = String.valueOf(integrateId);
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Location.csv", 1, 15, integrate);

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            bulkUploadPage.uploadCSVLocation().click();
            value = new String[][]{{"karnal sec" + Utils.Random(), "Sector" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Location.csv", i, j, value[i - 1][j]);
                }
            }
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Location.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[15];
            System.out.println(csValue);
            int integrateId = Integer.valueOf(csValue);
            integrateId = integrateId + 1;
            String integrate = String.valueOf(integrateId);
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Location.csv", 1, 15, integrate);

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            bulkUploadPage.uploadCSVLocation().click();
            value = new String[][]{{"karnal sec" + Utils.Random(), "Sector" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Location.csv", i, j, value[i - 1][j]);
                }
            }

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Location.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[15];
            System.out.println(csValue);
            int integrateId = Integer.valueOf(csValue);
            integrateId = integrateId + 1;
            String integrate = String.valueOf(integrateId);
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Location.csv", 1, 15, integrate);
            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            bulkUploadPage.uploadCSVLocation().click();
            value = new String[][]{{"karnal sec" + Utils.Random(), "Sector" + Utils.Random()}};
            for (int i = 1; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    base.writeCSV("/", i, j, value[i - 1][j]);
                }
            }

            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Location.csv")));
            List<String[]> allData = csvReader.readAll();
            String csValue = allData.get(1)[15];
            System.out.println(csValue);
            int integrateId = Integer.valueOf(csValue);
            integrateId = integrateId + 1;
            String integrate = String.valueOf(integrateId);
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Location.csv", 1, 15, integrate);

            WebElement upload = bulkUploadPage.uploadBtn();
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Location.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(20000);
        bulkUploadPage.masterBackBtn().click();
        Thread.sleep(15000);
    }

    @When("Back to Location and Get the Location Code")
    public void Back_to_Location_and_Get_the_Location_Code() throws Throwable {
        location = driver.findElement(By.xpath("//div[.=" + "'" + value[0][1] + "'" + "]")).getText();
        System.out.println(location);
        locationCode = driver.findElements(By.xpath("//div[.=" + "'" + location + "'" + "]//following::div")).get(0).getText();
        System.out.println(locationCode);
    }

    @When("Enters Lane and Upload the Location Updated File and Track it")
    public void Enters_Lane_and_Upload_the_Location_Updated_File_and_Track_it() throws Throwable {
        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.laneTab().click();
        bulkUploadPage.masterThreeDot().click();
        driver.findElement(By.xpath("//span[.='Bulk Upload with Lane']")).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Lane.csv", 1, 1, locationCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Lane.csv", 1, 1, locationCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Lane.csv", 1, 1, locationCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site - Lane.csv", 1, 1, locationCode);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site - Lane.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(15000);
        bulkUploadPage.masterBackBtn().click();
    }

    @When("Back To Lane and Get the IntegrationId and Enters On Serviceability")
    public void Back_To_Lane_and_Get_the_IntegrationId_and_Enters_On_Serviceability() throws Throwable {
        Thread.sleep(3000);
        integrationId = driver.findElements(By.xpath("//div[text()=" + "'" + location + "'" + "]//following::div")).get(0).getText();
        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.serviceabilityTab().click();
    }

    @Then("Upload the Updated File and Track the Status")
    public void Upload_the_Updated_File_and_Track_the_Status() throws Throwable {
        bulkUploadPage.masterThreeDot().click();
        bulkUploadPage.masterUploadCSV().click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Serviceability.csv", 1, 0, integrationId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Serviceability.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Serviceability.csv", 1, 0, integrationId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Serviceability.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. -Tech Serviceability.csv", 1, 0, integrationId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. -Tech Serviceability.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site Serviceability.csv", 1, 0, integrationId);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site Serviceability.csv");
            bulkUploadPage.fileSubmitBtn().get(1).click();
        }
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(bulkUploadPage.fileTrackBtn()));
        w.until(ExpectedConditions.elementToBeClickable(bulkUploadPage.fileTrackBtn())).click();
        Utils.waitForSeconds(driver, 20);
        driver.navigate().refresh();
        Thread.sleep(5000);
        bulkUploadPage.masterPlatFormBtn().click();
        bulkUploadPage.serviceabilityTab().click();
        driver.navigate().refresh();
        driver.quit();
    }
}