package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import pageObjects.ContractPage;
import pageObjects.MasterPlatformPages;
import resources.Utils;
import resources.base;

import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.Keys;

@RunWith(Cucumber.class)
public class contractStepDef extends base {

	ContractPage contractPage;
	String getTransportName;
	MasterPlatformPages masterPlatform;
	String laneNameTxt;
	String contractCreateMsg;
	String contractNumber;

	public contractStepDef() {
		contractPage = new ContractPage(driver);
		masterPlatform = new MasterPlatformPages(driver);

	}

	@Given("^Create a lane and transporter, Click on procurement and click on Create contract button$")
	public void create_a_lane_and_transporter_click_on_procurement_and_click_on_create_contract_button()
			throws Throwable {
		try {
			getTransportName = contractPage.createTransporter(driver);
			laneNameTxt = masterPlatform.laneCreation(driver);
			Utils.waitForSeconds(driver, 2);
			System.out.println(getTransportName);
			Utils.waitForSeconds(driver, 2);
			contractPage.procurementTab().click();
			contractPage.createContractBtn().click();
			Utils.waitForSeconds(driver, 65);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@When("^Enter (.+), (.+), (.+), (.+), (.+), create contract$")
	public void enter_create_contract(String freighttype, String modeoftransport, String vehicletype, String detention,
									  String referenceid) throws Throwable {
		try {
			contractPage.selectFreightType().sendKeys(freighttype, Keys.ARROW_DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 2);
			contractPage.enterLane().sendKeys(laneNameTxt);
			Utils.waitForSeconds(driver, 2);
			contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterTransporterName().sendKeys(getTransportName);
			Utils.waitForSeconds(driver, 2);
			contractPage.enterTransporterName().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 2);
			contractPage.selectVehicleType().sendKeys(vehicletype, Keys.ARROW_DOWN, Keys.ENTER);
			contractPage.validityFromDate().click();
			contractPage.dateTimeOkBtn().click();
			contractPage.validityToDate().click();
			contractPage.calendarArrowBtn().click();

			contractPage.dateTimeOkBtn().click();
			contractPage.enterDetention().sendKeys(detention);
			contractPage.refId().sendKeys(referenceid + Utils.RandomValue());

			contractPage.gstCheckbox().click();

			contractPage.createContractBtn().click();
			Utils.waitForSeconds(driver, 2);

			contractCreateMsg = contractPage.msgText().getText();

			contractNumber = contractCreateMsg.substring(19, contractCreateMsg.length() - 22);

			System.out.println(contractNumber);

			contractPage.okBtn().click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Then("^Add all the charges (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
	public void add_all_the_charges_(String bsc, String operation, String variable, String amount1, String vsc,
									 String variablevsc, String lc, String uc, String dc, String variabledc, String ncc, String operationdebit,
									 String amount2, String dfc, String ddc, String oc) throws Throwable {

		try {
			contractPage.addChargesBtn().click();

			contractPage.selectCharges().sendKeys(bsc, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount1);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(vsc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variablevsc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(lc, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount1);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(uc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount1);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(dc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variabledc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(ncc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operationdebit, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(dfc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operationdebit, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(ddc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			Utils.waitForSeconds(driver, 2);

			contractPage.addChargesBtnInContract().click();

			contractPage.selectCharges().sendKeys(oc, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

			contractPage.enterAmount().sendKeys(amount2);

			contractPage.doneBtn().click();

			Utils.waitForSeconds(driver, 5);

			System.out.println(contractPage.contractSuccessMsg().getText());

			Assert.assertEquals("Contract created successfully!", contractPage.contractSuccessMsg().getText());

			contractPage.okBtn().click();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	@And("^Filter the contract with contract id, Approve the contract and verify that the contract is Approved successfully$")
	public void filter_the_contract_with_contract_id_approve_the_contract_and_verify_that_the_contract_is_approved_successfully()
			throws Throwable {
		try {
			contractPage.filterBtn().click();
			contractPage.enterContractId().sendKeys(contractNumber);
			Utils.waitForSeconds(driver, 5);

			contractPage.enterContractId().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 2);

			contractPage.applyBtn().click();
			Utils.waitForSeconds(driver, 2);
			if (contractPage.contractStatus().getText().contains("PENDING")) {
				contractPage.contractViewBtn().click();
				contractPage.contractApproveBtn().click();

				Assert.assertEquals("Contract Approved", contractPage.msgText().getText());

				contractPage.okBtn().click();
			}

			Assert.assertEquals("ACTIVE", contractPage.contractStatus().getText());

			System.out.println("Contract is marked as " + contractPage.contractStatus().getText());

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	@When("^Enter contract data (.+), (.+), (.+), create the contract$")
	public void enter_contract_data_create_the_contract(String freighttype, String modeoftransport, String referenceid)
			throws Throwable {

		try {
			contractPage.selectFreightType().sendKeys(freighttype, Keys.ARROW_DOWN, Keys.ENTER);
			contractPage.enterTransporterName().sendKeys(getTransportName);
			Utils.waitForSeconds(driver, 2);
			contractPage.enterTransporterName().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.enterModeOfTransport().sendKeys(modeoftransport, Keys.ARROW_DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			contractPage.validityFromDate().click();
			contractPage.dateTimeOkBtn().click();
			contractPage.validityToDate().click();
			contractPage.calendarArrowBtn().click();

			contractPage.dateTimeOkBtn().click();
			contractPage.refId().sendKeys(referenceid + Utils.RandomValue());

			contractPage.gstCheckbox().click();

			contractPage.createContractBtn().click();
			Utils.waitForSeconds(driver, 2);

			contractCreateMsg = contractPage.msgText().getText();

			contractNumber = contractCreateMsg.substring(19, contractCreateMsg.length() - 22);

			System.out.println(contractNumber);

			contractPage.okBtn().click();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Then("^Add charges into the PTL contract lane, (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+) (.+), (.+), (.+), (.+)$")
	public void add_charges_into_the_ptl_contract_lane_(String bsc, String operation, String ratetypevsc,
														String ratetype, String variable, String valueamount1, String vsc, String variablevsc, String lc, String uc,
														String oda, String osp, String owp, String ras, String ncc, String operationdebit, String valueamount2,
														String dfc, String ddc, String oc, String slabmin, String slabmax, String valueamount3, String valuelength,
														String constraintweight, String constraintlength, String operatorweight, String operatorlength)
			throws Throwable {

		String laneNameTxt = "Delhi Airport-Jammu";

		contractPage.addChargesBtn().click();
		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(bsc, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount1);

		contractPage.rulesBtn().click();

		contractPage.enterConstraint().sendKeys(constraintweight, Keys.ARROW_DOWN, Keys.ENTER);
		contractPage.enterOperator().sendKeys(operatorweight, Keys.ARROW_DOWN, Keys.ENTER);
		contractPage.enterRulesSlabValue().sendKeys(valueamount3);

		contractPage.andBtn().click();

		contractPage.enterConstraint().sendKeys(constraintlength, Keys.ARROW_DOWN, Keys.ENTER);
		contractPage.enterOperator().sendKeys(operatorlength, Keys.ARROW_DOWN, Keys.ENTER);
		contractPage.enterRulesSlabValue().sendKeys(valuelength);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(vsc, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetypevsc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.addSlabBtn().click();

		contractPage.selectVariable().sendKeys(variablevsc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.slabMin().sendKeys(slabmin);

		contractPage.slabMax().sendKeys(slabmax);

		contractPage.enterRulesSlabValue().sendKeys(valueamount1);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(lc, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(uc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount1);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(oda, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.selectCharges().sendKeys(osp, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(owp, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.selectCharges().sendKeys(ras, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(dfc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operationdebit, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.selectCharges().sendKeys(ddc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		Utils.waitForSeconds(driver, 2);

		contractPage.addChargesBtnInContract().click();

		contractPage.enterLane().sendKeys(laneNameTxt);
		Utils.waitForSeconds(driver, 2);
		contractPage.enterLane().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectCharges().sendKeys(oc, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectOperation().sendKeys(operation, Keys.ARROW_DOWN, Keys.ENTER);

		Utils.waitForSeconds(driver, 2);

		contractPage.selectRate().sendKeys(ratetype, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.selectVariable().sendKeys(variable, Keys.ARROW_DOWN, Keys.ENTER);

		contractPage.enterValueAmt().sendKeys(valueamount2);

		contractPage.doneBtn().click();

		Utils.waitForSeconds(driver, 5);

		System.out.println(contractPage.contractSuccessMsg().getText());

		Assert.assertEquals("Contract created successfully!", contractPage.contractSuccessMsg().getText());

		contractPage.okBtn().click();

	}

}

