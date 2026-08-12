package stepDefinitions;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageObjects.BulkUploadPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class BulkSTOPOStepDef extends base {
    String newSourceNo;
    BulkUploadPage bulkUploadPage;

    @Given("Click FO and Click STO")
    public void click_fo_and_click_sto() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else browser("firefox", Constant.userSite, Constant.passSite);
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.freightOrder().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='STO']")).click();
    }

    @When("Click ThreeDot and Click Bulk Upload STO")
    public void click_three_dot_and_click_bulk_upload_sto() throws InterruptedException, IOException, CsvException {
        bulkUploadPage.threeDot().click();
        Thread.sleep(3000);
        bulkUploadPage.bulkUpload().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - STO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - STO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - STO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - STO.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Prod STO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Prod STO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Prod STO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Prod STO.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech STO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech STO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech STO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech STO.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site STO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site STO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site STO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site STO.csv");
        }
        bulkUploadPage.submit().click();
        Thread.sleep(4000);
        bulkUploadPage.trackBtn().get(2).click();
        Thread.sleep(22000);
        driver.navigate().refresh();
        Thread.sleep(5000);
    }

    @Then("Verify the STO Created or Not")
    public void verify_the_sto_created_or_not() throws InterruptedException {
        bulkUploadPage.freightOrder().click();
        driver.findElement(By.xpath("//*[text()='STO']")).click();
        Thread.sleep(4000);
        bulkUploadPage.SOFilter().click();
        Thread.sleep(4000);
        bulkUploadPage.SOSource().click();
        Thread.sleep(4000);
        bulkUploadPage.SOSearch().sendKeys(newSourceNo);
        Thread.sleep(4000);
        bulkUploadPage.SOSearchIcon().click();
        Thread.sleep(4000);
        driver.quit();
    }

    /* Bulk PO */

    @Given("Click FO and Click PO")
    public void click_fo_and_click_po() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else browser("chrome", Constant.userSite, Constant.passSite);
        } catch (Exception e) {
            e.printStackTrace();
        }
        bulkUploadPage = new BulkUploadPage(driver);
        bulkUploadPage.freightOrder().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='PO']")).click();
    }

    @When("Click ThreeDot and Click Bulk Upload PO")
    public void click_three_dot_and_click_bulk_upload_po() throws InterruptedException, IOException, CsvException {

        bulkUploadPage.threeDot().click();
        Thread.sleep(3000);
        bulkUploadPage.bulkUpload().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - PO.csv")));
            List<String[]> allData = csvReader.readAll();
            System.out.println(allData.size());
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - PO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload CSV/Bulk upload. - PO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload CSV/Bulk upload. - PO.csv");
        } else if (driver.getCurrentUrl().contains("ai")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Prod PO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Prod PO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Prod CSV/Bulk upload. - Prod PO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Prod CSV/Bulk upload. - Prod PO.csv");
        } else if (driver.getCurrentUrl().contains("tech")) {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech PO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech PO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Tech/Bulk upload. - Tech PO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Tech/Bulk upload. - Tech PO.csv");
        } else {
            WebElement upload = bulkUploadPage.uploadBtn();
            CSVReader csvReader = new CSVReader(new FileReader(new File(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site PO.csv")));
            List<String[]> allData = csvReader.readAll();
            String sourceNo = allData.get(1)[0];
            System.out.println(sourceNo);
            String[] values = sourceNo.split("-");
            System.out.println(values);
            int no = Integer.valueOf(values[1]) + 1;
            String n = String.valueOf(no);
            newSourceNo = values[0] + "-" + n;
            String dateAndTime = allData.get(1)[14];
            String date = dateAndTime.split(" ")[0];
            date = date();
            date = date + " " + dateAndTime.split(" ")[1];
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site PO.csv", 1, 0, newSourceNo);
            base.writeCSV("/resources/Bulk Upload Site/Bulk upload. - Site PO.csv", 1, 14, date);
            upload.sendKeys(System.getProperty("user.dir") + "/resources/Bulk Upload Site/Bulk upload. - Site PO.csv");
        }
        bulkUploadPage.submit().click();
        Thread.sleep(4000);
        bulkUploadPage.trackBtn().get(2).click();
        Thread.sleep(27000);
        driver.navigate().refresh();
        Thread.sleep(5000);
    }

    @Then("Verify the PO Created or Not")
    public void verify_the_po_created_or_not() throws InterruptedException {
        bulkUploadPage.freightOrder().click();
        driver.findElement(By.xpath("//*[text()='PO']")).click();
        Thread.sleep(4000);
        bulkUploadPage.SOFilter().click();
        Thread.sleep(4000);
        bulkUploadPage.SOSource().click();
        Thread.sleep(4000);
        bulkUploadPage.SOSearch().sendKeys(newSourceNo);
        Thread.sleep(4000);
        bulkUploadPage.SOSearchIcon().click();
        Thread.sleep(4000);
        driver.quit();
    }
}