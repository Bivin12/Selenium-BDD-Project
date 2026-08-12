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

public class IndentMaterialWithContractStepDef extends base {
    BulkUploadPage bulkUploadPage;

    @Given("Click Indent TMS and Click Indent Listing")
    public void click_indent_tms_and_click_indent_listing() {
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

    @When("Click ThreeDot and Click Indent Material Upload and Upload File")
    public void click_three_dot_and_click_indent_material_upload_and_upload_file() throws InterruptedException, IOException, CsvException {
        bulkUploadPage.indentThreeDot().click();
        driver.findElement(By.xpath("//span[text()='Indent Material Upload']")).click();
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 12; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 12; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 12; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            Utils.waitForSeconds(driver, 3);
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv")));
            List<String[]> allData = csvReader.readAll();
            String dateAndTime = allData.get(1)[11];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];

            for (int i = 1; i <= 12; i++) {
                base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv", i, 11, date);
            }
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - Indent Material Contract.csv");
            bulkUploadPage.indentSubmitBtn().get(1).click();
            Thread.sleep(4000);
        }
    }

    @Then("Verify the Indent Material Upload Successfully Created or Not")
    public void verify_the_indent_material_upload_successfully_created_or_not() throws InterruptedException {
        bulkUploadPage.indentTrackBtn().get(2).click();
        Thread.sleep(70000);
        driver.navigate().refresh();
        Thread.sleep(20000);
        bulkUploadPage.clickIndent().click();
        bulkUploadPage.clickIndentListTab().click();
        Thread.sleep(15000);
        bulkUploadPage.indentDetails().get(0).click();
        Thread.sleep(5000);
    }
}