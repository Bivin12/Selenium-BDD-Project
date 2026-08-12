package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.Keys;
import pageObjects.DriverPage;
import resources.SendMailWithAttachedReport;
import resources.Utils;
import resources.base;

@RunWith(Cucumber.class)
public class DriverStep<avascriptExecutor> extends base {

    DriverPage driverPage;
    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public DriverStep(){
        driverPage = new DriverPage(driver);
    }
    @Given("^Click on master for driver master$")
    public void Click_on_master_for_driver_master() throws Throwable {
        try {
            driverPage.masterPlatFormLinkDriverPage().click();
            driver.manage().window().fullscreen();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @And("^Click on the driver tab and create a new driver$")
    public void Click_on_the_driver_tab_and_create_a_new_driver() throws Throwable {
        try {
            driverPage.driverButton().click();
            driverPage.addDriverBtn().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @When("^Apply the values to driver (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void Apply_the_values_to_driver (String driverDrv, String driverMblNo, String idName,
                                            String idNumber1, String idIssueDate1, String idExpiryDate1) throws Throwable {

        driverPage.enterDrrName().sendKeys(driverDrv);
        Utils.waitForSeconds(driver, 2);

        driverPage.driverMbl().sendKeys(driverMblNo);
        Utils.waitForSeconds(driver, 2);

        driverPage.idNam().sendKeys(idName);
        Utils.waitForSeconds(driver, 3);
        driverPage.enterIdNumber1().sendKeys(idNumber1);
        Utils.waitForSeconds(driver, 2);

        driverPage.idIssueDate1().sendKeys(idIssueDate1,Keys.ENTER,Keys.ENTER);
        Utils.waitForSeconds(driver, 2);

        driverPage.idExpiryDate1().sendKeys(idExpiryDate1);
        Utils.waitForSeconds(driver, 2);

    }
    @Then("^Check the driver master is created successful$")
    public void Check_the_driver_master_is_created_successful() throws Throwable  {
        try {
            driverPage.createDriver().click();
            Utils.waitForSeconds(driver, 3);
            Assert.assertEquals("Driver page is created successfully", driverPage.messageCreationDrv().getText());
            Utils.waitForSeconds(driver, 3);
            driverPage.popUpOkDrv().click();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        finally {
            Utils.waitForSeconds(driver, 3);
            getScreenshotPath("ServiceSc1", driver);
            SendMailWithAttachedReport.sendReportEmail();
        }}
    @And("^Send mail to the driver master recipients")
    public void Send_mail_to_the_driver_master_recipients() {
        SendMailWithAttachedReport.sendReportEmail();
    }
}







