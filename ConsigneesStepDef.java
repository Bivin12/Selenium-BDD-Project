package stepDefinitions;


import cucumber.api.junit.Cucumber;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.junit.runner.RunWith;
import pageObjects.ConsigneePage;
import resources.SendMailWithAttachedReport;
import resources.Utils;
import resources.base;

@RunWith(Cucumber.class)
public class ConsigneesStepDef extends base {

    ConsigneePage consigneePage;
    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public ConsigneesStepDef() {
        consigneePage = new ConsigneePage(driver);
    }

    @Given("^Click on the Consignee tab and click on the Create consignee and send to recepit$")
    public void click_on_the_Consignee_tab_and_click_on_the_Create_consignee() throws Throwable {
        try {
            consigneePage.masterPlatformLink().click();
            consigneePage.consigneeTab().click();
            consigneePage.createConsigneeBtn().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Enter data in consignee popup (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)  click on the Create User checkbox$")
    public void enter_data_in_consignee_popup_consignee_test_name_code_test_company_name_consignee_test_Address_BKOPT_DL_consigneetestemail_click_on_the_Create_User_checkbox
            (String consigneename, String integrationcode, String consicompanyname, String consiaddress, String consipancard,
             String consigstnumber, String consiphonenumber, String consiemailid) throws Throwable {
        try {
            consigneePage.consigneeNameField().sendKeys(consigneename + Utils.Random());
            consigneePage.consigneeIntegrationCode().sendKeys(integrationcode + Utils.Random());
            consigneePage.companyNameField().sendKeys(consicompanyname + Utils.Random());
            consigneePage.addressField().sendKeys(consiaddress + Utils.Random());
            consigneePage.panCardField().sendKeys(consipancard + Utils.Random() + "F");
            consigneePage.gstNumberField().sendKeys(consigstnumber + Utils.RandomValue());
            consigneePage.phoneNumberField().sendKeys(consiphonenumber);
            consigneePage.emailIdField().sendKeys(consiemailid + Utils.RandomValue() + "@gmail.com");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Then("^Click the Create button and verify that the consignee is created with success message and send to recepit$")
    public void click_the_Create_button_and_verify_that_the_consignee_is_created_with_success_message() throws Throwable {
        try {
            consigneePage.createClickBtn().click();

            Utils.waitForSeconds(driver, 5);
            Assert.assertTrue("Consignee created successfully", consigneePage.messageCreationTxt().isDisplayed());
            Utils.waitForSeconds(driver, 2);
            consigneePage.popUpOkBtn().click();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @And("Sent mail to the recipients")
    public void Sent_mail_to_the_recipients() {
    }
}
