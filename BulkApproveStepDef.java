package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.junit.Cucumber;
import org.checkerframework.checker.units.qual.K;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import pageObjects.BulkApprovePage;
import resources.*;

import java.io.IOException;
import java.util.List;
import java.util.Random;

@RunWith(Cucumber.class)
public class BulkApproveStepDef extends base {

    BulkApprovePage bulkApprovePage;
    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public BulkApproveStepDef() throws IOException, InterruptedException {
        bulkApprovePage = new BulkApprovePage(driver);

    }

    @Given("^Goto procurement button in tms$")
    public void goto_procurement_button_in_tms() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        bulkApprovePage = new BulkApprovePage(driver);
        Utils.waitForSeconds(driver, 20);
        bulkApprovePage.procurementTab().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Goto contract creation button$")
    public void goto_contract_creation_button() throws Throwable {

        try {
            bulkApprovePage.contractCreationButton().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on freight type and pass the value(.+), (.+)$")
    public void click_on_freight_type_and_pass_the_value(String freightType, String enterLane) throws Throwable {

        try {

            Utils.waitForSeconds(driver, 5);
            bulkApprovePage.freightTypeForApprove().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            bulkApprovePage.laneForApprove().sendKeys(enterLane);
            List<WebElement> opt = bulkApprovePage.laneSuggestApprove();
            for (WebElement op : opt) {
                String txt = op.getText();
                if (txt.equals("Noida1-amritsar1")) {
                    op.click();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Goto transporter and send the values(.+)$")
    public void goto_transporter_and_send_the_values(String transporter) throws Throwable {

        try {

            bulkApprovePage.transporterForApprove().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//span[text()='Priyanka test Transporter']/ancestor::li")).click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on vehicle type and pass the value(.+)$")
    public void click_on_vehicle_type_and_pass_the_value(String vehicleType) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.vehicleTypeForApprove().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto from date and pass the values (.+)$")
    public void goto_from_date_and_pass_the_values(String validityFrom) throws Throwable {

        try {
            bulkApprovePage.fromDateForApprove().click();
            List<WebElement> allDates = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
            for (WebElement ele : allDates) {
                String date = ele.getText();
                if (date.equalsIgnoreCase("30")) {
                    ele.click();
                    break;
                }
            }

            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.okButtonDate().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on to date and send the values(.+)$")
    public void click_on_to_date_and_send_the_values(String validityTo) throws Throwable {

        try {
            bulkApprovePage.toDateForApprove().click();
            List<WebElement> allDate2 = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
            for (WebElement elt : allDate2) {
                String dt = elt.getText();
                if (dt.equalsIgnoreCase("31")) {
                    elt.click();
                    break;
                }
            }

            bulkApprovePage.okButtonDate2().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Send the values for bulk approve (.+), (.+)$")
    public void send_the_values_for_bulk_approve(String detentionThreshold, String referenceId) throws Throwable {

        try {

            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.detentionForApprove().sendKeys(detentionThreshold);
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.refIdForApprove().sendKeys(referenceId + Utils.RandomValue());
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto Creation button and click the ok button$")
    public void goto_creation_button_and_click_the_ok_button() throws Throwable {

        try {
            bulkApprovePage.createButtonForApprove().click();
            Utils.waitForSeconds(driver, 2);
            Assert.assertTrue("successfully!", bulkApprovePage.messageForApprove().isDisplayed());
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.okButtonForApprove().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto icon button and click on bulk approve$")
    public void goto_icon_button_and_click_on_bulk_approve() throws Throwable {

        try {
            bulkApprovePage.contractButtonForApprove().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.iconButtonForApprove().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.bulkApproveButton1().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on filter and pass the value(.+)$")
    public void click_on_filter_and_pass_the_value(String transporter) throws Throwable {

        try {
            bulkApprovePage.filterButtonForApprove().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.transportForFilterApprove().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//span[text()='Priyanka test Transporter']/ancestor::li")).click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.applyFilterForApprove().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click the box to select bulk approve and click on approve button and popup ok button$")
    public void click_the_box_to_select_bulk_approve_and_click_on_approve_button_and_popup_ok_button() throws Throwable {

        try {
            bulkApprovePage.checkBoxForApprove().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.approveButton2().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.popUpOkButton().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @Given("^Click on procurement button$")
    public void click_on_procurement_button() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        bulkApprovePage = new BulkApprovePage(driver);
        Utils.waitForSeconds(driver, 10);
        bulkApprovePage.procurementTabPTL().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on contract creation$")
    public void click_on_contract_creation() throws Throwable {

        try {
            bulkApprovePage.contractCreationButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on freight type and pass the value for Ptl(.+)$")
    public void click_on_freight_type_and_pass_the_value_for_ptl(String freightType2)throws Throwable{

        try {
            bulkApprovePage.freightTypeForApprovePTL().sendKeys(freightType2, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Goto transporter name and send the values for ptl(.+)$")
    public void goto_transporter_name_and_send_the_values_for_ptl(String transporter2)throws Throwable{

        try {
            bulkApprovePage.transporterForApprovePTL().sendKeys(transporter2);
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//span[text()='Priyanka test Transporter']/ancestor::li")).click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Goto mode of transport(.+)$")
    public void goto_mode_of_transport(String transportMode2)throws Throwable{

        try {
            bulkApprovePage.transportModeApprovePTL().sendKeys(transportMode2, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on from date for ptl(.+)$")
    public void click_on_from_date_for_ptl(String validityFromPTL)throws Throwable{

        try {
            bulkApprovePage.fromDateForApprovePTL().click();
            List<WebElement> allDates = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
            for (WebElement ele : allDates) {
                String date = ele.getText();
                if (date.equalsIgnoreCase("30")) {
                    ele.click();
                    break;
                }
            }
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.okButtonDatePTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Goto to date for ptl(.+)$")
    public void goto_to_date_for_ptl(String validityToPTL)throws Throwable{

        try {
            bulkApprovePage.toDateForApprovePTL().click();
            List<WebElement> allDate2 = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
            for (WebElement elt : allDate2) {
                String dt = elt.getText();
                if (dt.equalsIgnoreCase("31")) {
                    elt.click();
                    break;
                }
            }
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.okButtonDate2PTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Pass the values for reference id ptl (.+)$")
    public void pass_the_values(String referenceIdPTL) throws Throwable {

        try {
            bulkApprovePage.refIdForApprovePTL().sendKeys(referenceIdPTL + Utils.RandomValue());
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on create button and click on success ok button$")
    public void click_on_create_button_and_click_on_success_ok_button() throws Throwable {

        try {
            bulkApprovePage.createButtonForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
            Assert.assertTrue("successfully!", bulkApprovePage.messageForApprovePTL().isDisplayed());
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.okButtonForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on contract button and click on icon button and click on bulk approve$")
    public void click_on_contract_button_and_click_on_icon_button_and_click_on_bulk_approve() throws Throwable {

        try {
            bulkApprovePage.contractButtonForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.iconButtonForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.bulkApproveButton1PTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto filter button and send the value(.+)$")
    public void goto_filter_button_and_send_the_value(String transporter2) throws Throwable {

        try {
            bulkApprovePage.filterButtonForApprovePTL().click();
            bulkApprovePage.transportForFilterApprovePTL().sendKeys(transporter2);
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//span[text()='Priyanka test Transporter']/ancestor::li")).click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^click on apply filter button and select the box button to approve$")
    public void click_on_apply_filter_button_and_select_the_box_button_to_approve() throws Throwable {

        try {
            bulkApprovePage.applyFilterForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.checkBoxForApprovePTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Goto approve button and popup ok button$")
    public void goto_approve_button_and_popup_ok_button() throws Throwable {

        try {
            bulkApprovePage.approveButton2PTL().click();
            Utils.waitForSeconds(driver, 2);
            bulkApprovePage.finalOkButtonPTL().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}