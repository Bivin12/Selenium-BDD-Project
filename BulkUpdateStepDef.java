package stepDefinitions;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class BulkUpdateStepDef extends base {

    BulkUploadPage bulkUploadPage;
    String orderCode;

    String baseChargeUpdate;

    String loadingChargeUpdate;


    @Given("Click on Procurement and Go to Contract in that Click on Three Dot")
    public void click_on_procurement_and_go_to_contract_in_that_click_on_three_dot() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if(base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            }
            else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.procurement().click();
        bulkUploadPage.threeDot().click();
    }

    @Given("Click on Bulk Update and Upload the Updated File and Track the file and verif the completed status")
    public void click_on_bulk_update_and_upload_the_updated_file_and_track_the_file_and_verif_the_completed_status() throws IOException, CsvException, InterruptedException {
        Thread.sleep(4000);
        driver.findElements(By.cssSelector("ul[class*='MuiMenu']>li[role='menuitem']")).get(4).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - contarct bulk update.csv")));
            List<String[]> allData = csvReader.readAll();
            String baseCharge = allData.get(1)[8];
            orderCode = allData.get(1)[0];
            int bsCharge = Integer.valueOf(baseCharge);
            bsCharge = bsCharge + 10;
            baseChargeUpdate = String.valueOf(bsCharge);

            String loadingCharge=allData.get(3)[8];
            int loCharge=Integer.valueOf(loadingCharge);
            loCharge=loCharge+10;
            loadingChargeUpdate=String.valueOf(loCharge);

            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for(int i=1;i<=10;i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - contarct bulk update.csv",i,2,date);
            }

            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - contarct bulk update.csv", 1, 8, baseChargeUpdate);
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - contarct bulk update.csv", 3, 8, loadingChargeUpdate);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - contarct bulk update.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.fileTrackBtn().click();
            Utils.waitForSeconds(driver, 20);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
        } else if (driver.getCurrentUrl().contains("site")) {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site contract update.csv")));
            List<String[]> allData = csvReader.readAll();
            String baseCharge = allData.get(1)[8];
            orderCode = allData.get(1)[0];
            int bsCharge = Integer.valueOf(baseCharge);
            bsCharge = bsCharge + 10;
            baseChargeUpdate = String.valueOf(bsCharge);

            String loadingCharge=allData.get(3)[8];
            int loCharge=Integer.valueOf(loadingCharge);
            loCharge=loCharge+10;
            loadingChargeUpdate=String.valueOf(loCharge);

            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for(int i=1;i<=10;i++) {
                base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site contract update.csv",i,2,date);
            }

            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site contract update.csv", 1, 8, baseChargeUpdate);
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - site contract update.csv", 3, 8, loadingChargeUpdate);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site contract update.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.fileTrackBtn().click();
            Utils.waitForSeconds(driver, 20);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
        }
        else if (driver.getCurrentUrl().contains("tech")){
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - site contract update.csv")));
            List<String[]> allData = csvReader.readAll();
            String baseCharge = allData.get(1)[8];
            orderCode = allData.get(1)[0];
            int bsCharge = Integer.valueOf(baseCharge);
            bsCharge = bsCharge + 10;
            baseChargeUpdate = String.valueOf(bsCharge);

            String loadingCharge=allData.get(3)[8];
            int loCharge=Integer.valueOf(loadingCharge);
            loCharge=loCharge+10;
            loadingChargeUpdate=String.valueOf(loCharge);

            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for(int i=1;i<=10;i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Contract update.csv",i,2,date);
            }

            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Contract update.csv", 1, 8, baseChargeUpdate);
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Contract update.csv", 3, 8, loadingChargeUpdate);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Contract update.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.fileTrackBtn().click();
            Utils.waitForSeconds(driver, 20);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
        }else {
            WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - contarct prod bulk update.csv")));
            List<String[]> allData = csvReader.readAll();
            String baseCharge = allData.get(1)[8];
            orderCode = allData.get(1)[0];
            int bsCharge = Integer.valueOf(baseCharge);
            bsCharge = bsCharge + 10;
            baseChargeUpdate = String.valueOf(bsCharge);

            String loadingCharge=allData.get(3)[8];
            int loCharge=Integer.valueOf(loadingCharge);
            loCharge=loCharge+10;
            loadingChargeUpdate=String.valueOf(loCharge);

            String dateAndTime = allData.get(1)[2];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date +" "+ dateAndTime.split(" ")[1];

            for(int i=1;i<=10;i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - contarct prod bulk update.csv",i,2,date);
            }

            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - contarct prod bulk update.csv", 1, 8, baseChargeUpdate);
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - contarct prod bulk update.csv", 3, 8, loadingChargeUpdate);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - contarct prod bulk update.csv");
            bulkUploadPage.getSubmitBtn().click();
            Utils.waitForSeconds(driver, 3);
            bulkUploadPage.fileTrackBtn().click();
            Utils.waitForSeconds(driver, 20);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
        }
    }

    @When("Click on Back and Filter the Contract ID Present in the file")
    public void click_on_back_and_filter_the_contract_id_present_in_the_file() throws InterruptedException {

        Thread.sleep(4000);
        driver.findElement(By.cssSelector("button.btn.btn-detail")).click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("//span[text()='Filter']")).click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("input[placeholder='Enter Contract ID']")).sendKeys(orderCode);
        driver.findElement(By.cssSelector("span.word-wrap")).click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
    }

    @When("view the contract details in that verify the Updated thing")
    public void view_the_contract_details_in_that_verify_the_updated_thing() throws InterruptedException {

        String text = bulkUploadPage.verifyPending().getText();
        if (text.equalsIgnoreCase("Pending")) {
            Thread.sleep(5000);
            bulkUploadPage.verifyViewBtn().get(0).click();
            Thread.sleep(9000);
            driver.findElements(By.cssSelector("label[class*='orange-text m']")).get(9).click();
            Thread.sleep(3000);
            WebElement baseChargeOnUI = driver.findElement(By.xpath("(//div[@class='media-body text-truncate'])[last()]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView()", baseChargeOnUI);
            Thread.sleep(3000);
            Assert.assertEquals(baseChargeOnUI.getText(), baseChargeUpdate, "BaseChargeUpdated Status Verified Successfully");
            if(driver.getCurrentUrl().contains("live")) {
                driver.findElements(By.cssSelector("label[class*='orange-text m']")).get(7).click();
                Thread.sleep(3000);
            }
            else{
                driver.findElements(By.cssSelector("label[class*='orange-text m']")).get(7).click();
                Thread.sleep(3000);
            }
            WebElement loadingChargeOnUI = driver.findElement(By.xpath("(//div[@class='media-body text-truncate'])[last()-3]"));
            js.executeScript("arguments[0].scrollIntoView()", loadingChargeOnUI);
            Thread.sleep(3000);
            Assert.assertEquals(loadingChargeOnUI.getText(),loadingChargeUpdate,"loadingChargeUpdated Status Verified Successfully");
        }
    }

    @Then("Approve the Contract")
    public void approve_the_contract_and_terminate_it() throws InterruptedException {
        bulkUploadPage.approveBtn().click();
        Thread.sleep(3000);
        bulkUploadPage.approveOk().click();
    }
}