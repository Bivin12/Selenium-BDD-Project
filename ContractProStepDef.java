package stepDefinitions;


import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import pageObjects.ContractProPage;
import pageObjects.TmsIntegrationPage;
import resources.*;

import java.io.IOException;
import java.util.List;

@RunWith(Cucumber.class)
public class ContractProStepDef extends base {

    ContractProPage contractProPage;

    public static String orderCodeCon;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public ContractProStepDef() throws IOException, InterruptedException {

    }

    @Given("^Click on procurement btn$")
    public void click_on_procurement_btn() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^click the contract creation$")
    public void click_the_contract_creation() throws Throwable {

        contractProPage = new ContractProPage(driver);
        Utils.waitForSeconds(driver, 10);
        contractProPage.procurementTab().click();
        Utils.waitForSeconds(driver, 3);
        contractProPage.contractCreationBtn().click();
        Utils.waitForSeconds(driver, 10);
    }

    @And("^passing the values (.+), (.+), (.+), (.+), (.+),(.+), (.+), (.+), (.+)$")
    public void passing_the_values(String freightType, String enterLane, String transporter, String transportMode, String vehicleTy, String validityFrom, String validityTo, String detentionThreshold, String referenceId) throws Throwable {

        contractProPage.freightType().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.laneTab().sendKeys(enterLane);
        List<WebElement> opt = contractProPage.laneSuggest();
        for (WebElement op : opt) {
            String txt = op.getText();
            if (txt.equals("amritsar1-Noida1")) {
                op.click();
                break;
            }
        }
        contractProPage.transporterNameForFtl().sendKeys(transporter);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.vehicleType().sendKeys(vehicleTy, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 5);
        contractProPage.validityFrom().click();
        List<WebElement> allDates = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement ele : allDates) {
            String date = ele.getText();
            if (date.equalsIgnoreCase("30")) {
                ele.click();
                break;
            }
        }
        Utils.waitForSeconds(driver, 2);
        contractProPage.dateOk().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.validity2ForContract().click();
        List<WebElement> allDate2 = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement elt : allDate2) {
            String dt = elt.getText();
            if (dt.equalsIgnoreCase("31")) {
                elt.click();
                break;
            }
        }
        contractProPage.okDate2().click();
        contractProPage.detentionThreshold().sendKeys(detentionThreshold);
        contractProPage.referenceId().sendKeys(referenceId + Utils.RandomValue());
    }


    @And("^Click Creation button and click the ok button$")
    public void click_creation_button_and_click_the_ok_button() throws Throwable {

        Utils.waitForSeconds(driver, 2);
        contractProPage.createButtonForContract().click();
        Utils.waitForSeconds(driver, 2);
        Assert.assertTrue("Success!", contractProPage.messageCreationForContract().isDisplayed());
        contractProPage.popUpOkButs().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click upload pdf button and close the file upload button$")
    public void click_upload_pdf_button_and_close_the_file_upload_button() throws Throwable {

        contractProPage.uploadPdf().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.closePdfBtn().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click the view pdf button and close the pdf button$")
    public void click_the_view_pdf_button_and_close_the_pdf_button() throws Throwable {

        contractProPage.viewPdfForFtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.closeViewBtn().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click the add charges button and enter the charges (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void click_the_add_charges_button_and_enter_the_charges(String charges, String operation, String variables, String value, String charges2, String operation2, String variables2, String value2, String charges3, String operation3, String variables3, String value3, String charges4, String operation4, String variables4, String value4) throws Throwable {

        contractProPage.addChargesBtn().click();
        contractProPage.chargesBtn().sendKeys(charges, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract().sendKeys(value);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges2, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation2, Keys.TAB, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables2, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract2().sendKeys(value2);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges3, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation3, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables3, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract3().sendKeys(value3);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges4, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation4, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables4, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract4().sendKeys(value4);
        Utils.waitForSeconds(driver, 2);


    }

    @And("^Goto charges again pass the values(.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void goto_charges_again_pass_the_values(String charges5, String operation5, String variables5, String contribution, String limit, String charges6, String operation6, String variables6, String value6, String charges7, String operation7, String variables7, String value7, String charges8, String operation8, String variables8, String value8) throws Throwable {

        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges5, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation5, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables5, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.mileageForContract().sendKeys(contribution);
        Utils.waitForSeconds(driver, 2);
        contractProPage.absorptionLimit().sendKeys(limit);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges6, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation6, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables6, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract6().sendKeys(value6);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges7, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation7, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables7, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract7().sendKeys(value7);
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys(charges8, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys(operation8, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys(variables8, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract8().sendKeys(value8);
        Utils.waitForSeconds(driver, 2);


    }


    @And("^Click on the done button and click success ok button$")
    public void click_on_the_Done_and_click_success_ok_button() throws Throwable {

        contractProPage.doneButtonForContract().click();
        Utils.waitForSeconds(driver, 5);
        Assert.assertTrue("Contract created successfully!", contractProPage.messageCreationForContract2().isDisplayed());
        Utils.waitForSeconds(driver, 5);
        contractProPage.successOkButton1().click();
        Utils.waitForSeconds(driver, 5);
    }

    @And("^Click on the view button and click approve button$")
    public void click_on_the_view_button_and_click_approve_button() throws Throwable {

        contractProPage.contractViewButn().click();
        Utils.waitForSeconds(driver, 5);
        contractProPage.contractApproveButton().click();
        Utils.waitForSeconds(driver, 5);
        Assert.assertTrue("Contract Approved", contractProPage.messageCreationForContractApproved().isDisplayed());
        Utils.waitForSeconds(driver, 7);
        contractProPage.contractSuccessOkButton().click();
        Utils.waitForSeconds(driver, 5);
    }

    @When("^Click on the contract filter button and apply the filter values (.+)$")
    public void click_on_the_contract_filter_button_and_apply_the_filter_values(String filterTransporterName) throws Throwable {

        contractProPage.contractFilterButton().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.filterTransportName().sendKeys(filterTransporterName);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);

    }

    @And("^Click on apply filter button and click on icon button$")
    public void click_on_apply_filter_button_and_click_on_icon_button() throws Throwable {

        contractProPage.applyFilterButton().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.iconButton().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on bulk approve button and back button and click on icon button$")
    public void click_on_bulk_approve_button_and_back_button_and_click_on_icon_button() throws Throwable {

        contractProPage.bulkApproveButton().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.bulkApproveBackButton().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.iconButton2().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on bulk upload button and close the bulk upload button$")
    public void click_on_bulk_update_button_and_download_CSV_sample_and_close_the_bulk_update_button() throws Throwable {

        contractProPage.bulkUploadButton().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.bulkUploadClose().click();
        Utils.waitForSeconds(driver, 5);
    }

    @And("^Click on the view button and click on the terminate button$")
    public void click_on_the_view_button_and_click_on_the_terminate_button() throws Throwable {

        contractProPage.viewButtonForTerminate().click();
        Utils.waitForSeconds(driver, 7);
        contractProPage.contractTerminateButton().click();
        Utils.waitForSeconds(driver, 3);
        contractProPage.terminateContractPopUpOkButton().click();
        Utils.waitForSeconds(driver, 3);
        contractProPage.contractTerminatedSuccessOkBtn().click();
        Utils.waitForSeconds(driver, 3);
    }

    @Given("^Click the procurement bttn$")
    public void click_the_procurement_bttn() throws Throwable {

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
        contractProPage = new ContractProPage(driver);
        Utils.waitForSeconds(driver, 10);
        contractProPage.procurementPtl().click();

    }

    @When("^contract creation for ptl$")
    public void contract_creation_for_ptl() throws Throwable {

        contractProPage.contractCreationBtnPtl().click();

    }

    @And("^pass the values (.+), (.+), (.+), (.+), (.+),(.+), (.+)$")
    public void pass_the_values(String freightType, String transporter, String transportMode, String validityFrom, String validityTo, String referenceId, String volumetricWeightPtl) throws Throwable {

        Utils.waitForSeconds(driver, 5);
        contractProPage.freightTypePtl().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.transporterNamePtl().sendKeys(transporter);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.transportModePtl().sendKeys(transportMode, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 5);
        contractProPage.validityFromPtl().click();
        List<WebElement> allDatesPtl = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement level : allDatesPtl) {
            String dates = level.getText();
            if (dates.equalsIgnoreCase("30")) {
                level.click();
                break;
            }
        }
        Utils.waitForSeconds(driver, 2);
        contractProPage.dateOkPtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.validityToPtl().click();
        List<WebElement> allDatePtl2 = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement pelt : allDatePtl2) {
            String tmpl = pelt.getText();
            if (tmpl.equalsIgnoreCase("31")) {
                pelt.click();
                break;
            }
        }
        contractProPage.dateOkPtl2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.referenceIdForPtl().sendKeys(referenceId + Utils.RandomValue());
        Utils.waitForSeconds(driver, 2);
        contractProPage.volumetricWeightPtl().sendKeys(volumetricWeightPtl + Utils.RandomValue());
        Utils.waitForSeconds(driver, 2);

    }

    @And("^click on create contract button for ptl$")
    public void click_on_create_contract_button_for_ptl() throws Throwable {

        contractProPage.createButtonPtl().click();
        Utils.waitForSeconds(driver, 7);
        Assert.assertTrue("Success!", contractProPage.messageCreationForPtl().isDisplayed());
        contractProPage.popUpOkForPtl().click();
        Utils.waitForSeconds(driver, 2);

    }

    @When("^Click on add charges button and pass the values (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void click_on_add_charges_button_and_pass_the_values(String enterLane, String charges, String operation, String rateType, String variables, String value, String enterLane2, String charges2, String operation2, String variables2, String value2, String enterLane3, String charges3, String operation3, String variables3, String value3) throws Throwable {

        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesButtonPtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.laneForPtl().sendKeys("amritsar1-Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesPtl().sendKeys("Base Service Charge", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationsPtl().sendKeys("CREDIT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.rateTypePtl().sendKeys("FLAT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesPtl().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valuePtl().sendKeys("100");
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.lane2().sendKeys("Air Temple-Gurgaon");
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn2().sendKeys("Differential Fulfillment Debit Charge", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys("DEBIT", Keys.TAB, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.rateTypePtl().sendKeys("FLAT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesPtl().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valuePtl2().sendKeys("200");
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.lane3().sendKeys("Noida-amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn3().sendKeys("Door Delivery Charge", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys("CREDIT", Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 2);
        contractProPage.rateTypePtl().sendKeys("FLAT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valuePtl3().sendKeys("300");
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.lane4().sendKeys("Noida-amritsar");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys("Loading Charge", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys("CREDIT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.rateTypePtl().sendKeys("FLAT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract4().sendKeys("400");
        Utils.waitForSeconds(driver, 2);
        contractProPage.addChargesBtn2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.lane5().sendKeys("Air Temple-Noida1-Lucknow 2");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.chargesBtn().sendKeys("Non Compliance Charge", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.operationBtn().sendKeys("DEBIT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.rateTypePtl().sendKeys("FLAT", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.variablesButtonForContract().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        contractProPage.valueButtonForContract5().sendKeys("500");
        Utils.waitForSeconds(driver, 2);

    }



    @And("^Filter the contract with contract name values (.+)$")
    public void filter_the_contract_with_contract_name_values(String filterTransporterName) throws Throwable {

        Utils.waitForSeconds(driver, 2);
        contractProPage.donePtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.messageCreationForPtl2().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.successButtonPtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.contractButton().click();
        Utils.waitForSeconds(driver, 2);;
        contractProPage.filterButtonPtl().click();
        Utils.waitForSeconds(driver, 2);
        contractProPage.filterTransportNamePtl().sendKeys(filterTransporterName);
        Utils.waitForSeconds(driver, 5);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        contractProPage.applyFilterButtonPtl().click();

    }

    @And("^Approve the contract and verify that the contract is Approved successfully$")
    public void approve_the_contract_and_verify_that_the_contract_is_approved_successfully() throws Throwable {

        contractProPage.viewButtonPtl().click();
        Utils.waitForSeconds(driver, 1);
        contractProPage.approveButtonPtl().click();
        Utils.waitForSeconds(driver, 5);
        contractProPage.messageCreationForApprovedPtl().click();
        Utils.waitForSeconds(driver, 1);
        contractProPage.successOkPtl().click();
        Utils.waitForSeconds(driver, 1);
    }

    @Then("^Click on view button for terminate ptl and click on terminate ptl button to terminate$")
    public void click_On_View_Button_For_Terminate_Ptl_And_Click_On_Terminate_Ptl_Button_To_Terminate() throws Throwable {

        contractProPage.viewButtonForTerminatePtl().click();
        Utils.waitForSeconds(driver, 1);
        contractProPage.terminateButtonPtl().click();
        Utils.waitForSeconds(driver, 5);
        contractProPage.terminatePopUpOkButtonPtl().click();
        Utils.waitForSeconds(driver, 5);
        contractProPage.terminatedSuccessOkBtnPtl().click();
        Utils.waitForSeconds(driver, 1);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(3000);
        contractProPage.clearButtonForCon().click();
        Thread.sleep(2000);
        contractProPage.transporterNameForCon().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.enterLaneForCon().sendKeys("amritsar1-Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.vehicleTypeForCon().sendKeys("Tanker", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.freightTypeForCon().sendKeys("FTL", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.selectStatus().sendKeys("PENDING", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.transportationMode().sendKeys("Surface", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.applyFilterForCon().click();
        Thread.sleep(2000);
        contractProPage.threeDotButtonForCon().click();
        Thread.sleep(2000);
        contractProPage.downloadExcelFile().click();
        Thread.sleep(3000);
        contractProPage.successOkButton1().click();
        Thread.sleep(3000);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(3000);
        contractProPage.clearButtonForCon().click();
        Thread.sleep(2000);
        contractProPage.transporterNameForCon().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.enterLaneForCon().sendKeys("amritsar1-Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.vehicleTypeForCon().sendKeys("Tanker", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.freightTypeForCon().sendKeys("FTL", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.selectStatus().sendKeys("ACTIVE", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.transportationMode().sendKeys("Surface", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.applyFilterForCon().click();
        Thread.sleep(2000);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(3000);
        contractProPage.clearButtonForCon().click();
        Thread.sleep(2000);
        contractProPage.transporterNameForCon().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.enterLaneForCon().sendKeys("amritsar1-Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.vehicleTypeForCon().sendKeys("Tanker", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.freightTypeForCon().sendKeys("PTL", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.selectStatus().sendKeys("TERMINATED", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.transportationMode().sendKeys("Surface", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.applyFilterForCon().click();
        Thread.sleep(2000);
        contractProPage.sobButton().click();
        Thread.sleep(2000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.previousButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(2000);
        contractProPage.enterLaneForCon().sendKeys("Air Temple-Lucknow 2");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.vehicleTypeForCon().sendKeys("TATA-407", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        contractProPage.transporterNameForCon().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.applyFilterForCon().click();
        Thread.sleep(2000);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(2000);
        contractProPage.clearButtonForCon().click();
        contractProPage.closeViewBtn().click();
        contractProPage.monthlyDieselRate().click();
        Thread.sleep(2000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.previousButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.filterButtonPtl().click();
        Thread.sleep(2000);
        contractProPage.searchLaneForMonthlyDie().sendKeys("Noida-amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.transporterNameForCon().sendKeys("Safexpress");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        contractProPage.applyFilterForCon().click();
        Thread.sleep(2000);
        contractProPage.contractButton().click();
        Thread.sleep(3000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.nextButtonForCon().click();
        Thread.sleep(5000);
        contractProPage.previousButtonForCon().click();
        Thread.sleep(5000);
    }
}