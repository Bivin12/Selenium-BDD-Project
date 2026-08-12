package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import pageObjects.CustomerPage;
import resources.SendMailWithAttachedReport;
import resources.Utils;
import resources.base;

@RunWith(Cucumber.class)
public class CustomerStepDef extends base {

    CustomerPage customerPage;
    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public CustomerStepDef(){
        customerPage = new CustomerPage(driver);
    }

    @Given("^Click on the customer tab and click on the Create customer$")
    public void click_on_the_customer_tab_and_click_on_the_Create_customer() throws Throwable {
        try {
            customerPage.masterPlatformLinkCustomerPage().click();
            customerPage.createCustomerLog().click();
            customerPage.createCustomerBtn().click();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @When("^Enter values in customer(.+), (.+), (.+), (.+), (.+),(.+), (.+), (.+)$")
    public void Enter_values_in_customer(String customerName,String integrationCode, String companyName, String address, String panCard,
                                         String gstNumber, String phoneNumber, String emailId) throws Throwable {

        customerPage.customerNameTxt().sendKeys(customerName + Utils.Random());
        customerPage.customerIntegrationCode().sendKeys(integrationCode + Utils.Random());
        customerPage.customerCompanyNameTxt().sendKeys(companyName + Utils.Random());
        customerPage.customerAddressTxt().sendKeys(address + Utils.Random());
        customerPage.panCardTxt().sendKeys(panCard + Utils.Random() + "F");
        customerPage.gstNumberTxt().sendKeys(gstNumber + Utils.RandomValue());
        customerPage.phoneNumberTxt().sendKeys(phoneNumber);
        customerPage.emailIdTxt().sendKeys(emailId + Utils.RandomValue() + "@gmail.com");
    }

    @Then("^Now Click the Create button and verify that the customer is created with success message$")
    public void Now_Click_the_Create_button_and_verify_that_the_customer_is_created_with_success_message() throws Throwable  {

        try {
            customerPage.createBtn().click();

            Utils.waitForSeconds(driver, 3);
            Assert.assertTrue("Customer created successfully", customerPage.messageCreationTxt().isDisplayed());
            Utils.waitForSeconds(driver, 3);
            customerPage.popUpOkBtn().click();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        finally {
            Utils.waitForSeconds(driver, 3);
            getScreenshotPath("customerSc3", driver);
            SendMailWithAttachedReport.sendReportEmail();
        }}
    @And("^Send mail to the customer recipients")
    public void Send_mail_to_the_customer_recipients()  {
        SendMailWithAttachedReport.sendReportEmail();
    }
}


