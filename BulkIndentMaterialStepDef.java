package stepDefinitions;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class BulkIndentMaterialStepDef extends base {
    BulkUploadPage bulkUploadPage;

    @Given("Click Indent and Click Indent Listing")
    public void click_indent_and_click_indent_listing() {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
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
        bulkUploadPage.clickIndent().click();
        bulkUploadPage.clickIndentListTab().click();
    }

    @When("Click ThreeDot and Click Indent Material and Upload CSV")
    public void click_three_dot_and_click_indent_material_and_upload_csv() throws InterruptedException, IOException, CsvException {
        bulkUploadPage.indentThreeDot().click();
        driver.findElement(By.xpath("//span[text()='Indent Material Upload']")).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Live Indent Material.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Live Indent Material.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Live Indent Material.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent material.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent material.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - prod indent material.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Indent Material.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 10; i++) {
                base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech Indent Material.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech Indent Material.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. Prod Indent Material.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[8];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 4; i++) {
                base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. Prod Indent Material.csv", i, 8, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. Prod Indent Material.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        }
    }

    @Then("Track the Status Indent Material Created or Not")
    public void track_the_status_indent_material_created_or_not() throws InterruptedException {
        bulkUploadPage.indentTrackBtn().get(2).click();
        Thread.sleep(80000);
        driver.navigate().refresh();
        Thread.sleep(15000);
        bulkUploadPage.clickIndent().click();
        bulkUploadPage.clickIndentListTab().click();
        Thread.sleep(10000);
        bulkUploadPage.indentDetails().get(0).click();
        Thread.sleep(5000);
        driver.quit();
    }
}