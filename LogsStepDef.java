package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.LogsPage;
import resources.*;

import java.util.Arrays;
import java.util.List;

public class LogsStepDef extends base {
    LogsPage logsPage;

    public LogsStepDef() {
        logsPage = new LogsPage(driver);
    }

    @Given("^Click on logs click on bulk upload and filter the vaules (.+), (.+)$")
    public void click_on_logs_click_on_bulk_upload_and_filter_the_vaules(String job, String status) throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userLogs, Constant.passLogs);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userNineProd, Constant.passNineProd);
            } else {
                browser("firefox", Constant.userTech, Constant.passTech);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        logsPage = new LogsPage(driver);
        logsPage.logsIcon().click();
        logsPage.bulkUpload().click();
        logsPage.filterTab().click();
        if (driver.getCurrentUrl().contains("live")) {
            logsPage.reqId().sendKeys("35eb5a559cd541d6b5f76f6fc96e219a");
        } else {
            logsPage.reqId().sendKeys("773fca16a7604fd9826aee39a8b1646b");
        }
        logsPage.jobEntity().sendKeys(job, Keys.ARROW_DOWN, Keys.ENTER);
        logsPage.selectStatus().sendKeys(status, Keys.ARROW_DOWN, Keys.ENTER);
        logsPage.fromDate().click();
        logsPage.dateOkBtn().click();
        logsPage.toDate().click();
        logsPage.dateOkBtn().click();
        logsPage.applyFilter().click();
        Thread.sleep(2000);
        logsPage.filterTab().click();
        Thread.sleep(2000);
        logsPage.clearBtn().click();

        List<String> li2 = Arrays.asList("Pending", "In Progress");

        for (int i = 0; i < li2.size(); i++) {
            String orderStatus2 = li2.get(i);
            Thread.sleep(3000);
            driver.findElement(By.xpath("//label[.='Status']//following-sibling::div")).click();
            WebElement status2 = driver.findElement(By.xpath("//div[text()=" + "'" + orderStatus2 + "'" + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", status2);
            Thread.sleep(2000);
            status2.click();
            Thread.sleep(2000);
            logsPage.applyFilter().click();
            logsPage.filterTab().click();
            Thread.sleep(1000);
        }
        Thread.sleep(1000);
        logsPage.clearBtn().click();

        if (driver.getCurrentUrl().contains("live")) {

            List<String> li = Arrays.asList("test", "SOB", "Locations", "FreightOrders", "Articles", "FreightShipments", "LocationTag", "Products", "Serviceability", "MonthlyDieselRates");

            for (int i = 0; i < li.size(); i++) {
                String orderStatus1 = li.get(i);
                Thread.sleep(1000);
                driver.findElement(By.xpath("//label[.='Job Entity']//following-sibling::div")).click();
                WebElement status1 = driver.findElement(By.xpath("//div[text()=" + "'" + orderStatus1 + "'" + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", status1);
                Thread.sleep(3000);
                status1.click();
                Thread.sleep(3000);
                logsPage.applyFilter().click();
                logsPage.filterTab().click();
                Thread.sleep(1000);
            }
            Thread.sleep(1000);
            logsPage.clearBtn().click();
            logsPage.closeFilter().click();

        } else {

            List<String> li = Arrays.asList("test", "Locations", "FreightOrders", "Articles", "FreightShipments", "LocationTag", "Products", "Serviceability", "MonthlyDieselRates", "SalesOrder");

            for (int i = 0; i < li.size(); i++) {
                String orderStatus1 = li.get(i);
                Thread.sleep(1000);
                driver.findElement(By.xpath("//label[.='Job Entity']//following-sibling::div")).click();
                WebElement status1 = driver.findElement(By.xpath("//div[text()=" + "'" + orderStatus1 + "'" + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", status1);
                Thread.sleep(3000);
                status1.click();
                Thread.sleep(3000);
                logsPage.applyFilter().click();
                logsPage.filterTab().click();
                Thread.sleep(1000);
            }
            Thread.sleep(1000);
            logsPage.clearBtn().click();
            logsPage.closeFilter().click();
        }
    }

    @When("^Click on sim tracking logs and filter the vaules (.+)$")
    public void click_on_sim_tracking_logs_and_filter_the_vaules(String period) throws Throwable {

        try {
            logsPage.simTrack().click();
            logsPage.filterTab().click();
            Thread.sleep(4000);
            logsPage.clearBtn().click();

            List<String> li3 = Arrays.asList("Last Week", "Last Month", "Last Year", "Custom");

            for (int i = 0; i < li3.size(); i++) {
                String periodSelect = li3.get(i);
                Thread.sleep(1000);
                driver.findElement(By.xpath("//label[.='Period']//following-sibling::div")).click();
                WebElement status3 = driver.findElement(By.xpath("//div[text()=" + "'" + periodSelect + "'" + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", status3);
                Thread.sleep(4000);
                status3.click();
                Thread.sleep(4000);
                logsPage.applyFilter().click();
                logsPage.filterTab().click();
                Thread.sleep(4000);
            }
            Thread.sleep(1000);
            logsPage.clearBtn().click();
            Thread.sleep(1000);
            logsPage.period().sendKeys(period, Keys.ARROW_DOWN, Keys.ENTER);
            logsPage.vehiNo().sendKeys("WWW00RA0008");
            Thread.sleep(1000);
            logsPage.suggOk().click();
            logsPage.applyFilter().click();
            logsPage.dotTrans().click();
            logsPage.exportFile().click();
            Thread.sleep(5000);
            logsPage.popUpOk().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on export module data select all icons and export file$")
    public void click_on_export_module_data_select_all_icons_and_export_file() throws Throwable {

        try {
            logsPage.exportModule().click();
            logsPage.masterPlatIcon().click();
            logsPage.procurementIcon().click();
            logsPage.exportFile().click();
            Thread.sleep(5000);
            logsPage.popUpOk().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on shipment tracking logs and filter the values (.+)$")
    public void click_on_shipment_tracking_logs_and_filter_the_values(String period2) throws Throwable {

        try {
            logsPage.shipmentTrackLog().click();
            logsPage.filterTab().click();
            logsPage.period().sendKeys(period2, Keys.ARROW_DOWN, Keys.ENTER);
            logsPage.applyFilter().click();
            Thread.sleep(7000);
            logsPage.filterTab().click();

            List<String> li4 = Arrays.asList("Last Week", "Last Month", "Last Year", "Custom");

            for (int i = 0; i < li4.size(); i++) {
                String periodSele2 = li4.get(i);
                Thread.sleep(2000);
                driver.findElement(By.xpath("//label[.='Period']//following-sibling::div")).click();
                WebElement status4 = driver.findElement(By.xpath("//div[text()=" + "'" + periodSele2 + "'" + "]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", status4);
                Thread.sleep(4000);
                status4.click();
                Thread.sleep(3000);
                logsPage.applyFilter().click();
                Thread.sleep(6000);
                logsPage.filterTab().click();
                Thread.sleep(1000);
            }
            Thread.sleep(6000);
            logsPage.closeFilter().click();
            logsPage.dotTrans().click();
            logsPage.exportFile().click();
            Thread.sleep(5000);
            logsPage.popUpOk().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on filter for shipment tracking field and choose different field and search$")
    public void click_on_filter_for_shipment_tracking_field_and_choose_different_field_and_search() throws Throwable {

        try {
            if (driver.getCurrentUrl().contains("live")) {
                logsPage.shipmentTrackLog().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.selectOrderCode().click();
                logsPage.searchBox().sendKeys("ORD-1669-957208-7189451");
                logsPage.searchBtn().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.shipmentCode().click();
                logsPage.searchBox().sendKeys("SHP-1669-957972-2354534");
                logsPage.searchBtn().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.waybillNo().click();
                logsPage.searchBox().sendKeys("NA");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.lrNo().click();
                logsPage.searchBox().sendKeys("23456");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.shipRefId().click();
                logsPage.searchBox().sendKeys("23456");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.orderRefId().click();
                logsPage.searchBox().sendKeys("1234");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.dotTrans().click();
                logsPage.exportFile().click();
                Thread.sleep(5000);
                logsPage.popUpOk().click();
            } else {
                logsPage.shipmentTrackLog().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.selectOrderCode().click();
                logsPage.searchBox().sendKeys("ORD-1669-637013-6385649");
                logsPage.searchBtn().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.shipmentCode().click();
                logsPage.searchBox().sendKeys("SHP-1669-637013-6387345");
                logsPage.searchBtn().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.waybillNo().click();
                logsPage.searchBox().sendKeys("NA");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.lrNo().click();
                logsPage.searchBox().sendKeys("LR-16696370136389722");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.shipRefId().click();
                logsPage.searchBox().sendKeys("23456");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.popUpOk().click();
                Thread.sleep(8000);
                logsPage.clearBtn().click();
                Thread.sleep(7000);
                logsPage.selectField().click();
                logsPage.orderRefId().click();
                logsPage.searchBox().sendKeys("1234");
                logsPage.searchBtn().click();
                Thread.sleep(3000);
                logsPage.dotTrans().click();
                logsPage.exportFile().click();
                Thread.sleep(5000);
                logsPage.popUpOk().click();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Then("^Pass the url for mail and download the csv file$")
    public void pass_the_url_for_mail_and_download_the_csv_file() throws Throwable {

        driver.navigate().to("https://yopmail.com/en/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']")).sendKeys("testautomation");
        driver.findElement(By.cssSelector(".material-icons-outlined.f36")).click();
        Thread.sleep(10000);
        driver.findElement(By.xpath("//a[text()='Click here to download file']")).click();
    }
}