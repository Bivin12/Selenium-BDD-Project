package stepDefinitions;

import java.io.IOException;
import java.util.Calendar;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;


import pageObjects.MasterBayListYMSPage;
import resources.Utils;
import resources.base;

public class MasterBayStepDef extends base {

	MasterBayListYMSPage masterBay;
	String nodeCode;
	Logger log = LogManager.getLogger(freightOrderStepDef.class.getName());

	public MasterBayStepDef() {
		masterBay = new MasterBayListYMSPage(driver);
	}

	@Given("^Go to Master, bay listing and click on Edit button$")
	public void go_to_master_bay_listing_and_click_on_edit_button() throws Throwable {

		try {
			masterBay.masterYms().click();
			masterBay.nodeDetailEditBtn().click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@When("^Update (.+), (.+), Click on update button$")
	public void update_click_on_update_button(String waitingtime, String slotinterval) throws Throwable {

		try {
			masterBay.nodeWaitingTime().sendKeys(waitingtime);
			masterBay.nodeSlotInterval().sendKeys(slotinterval);
			Utils.waitForSeconds(driver, 2);
			masterBay.updateBtn().click();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Then("^Verify that the node details are updated successfully$")
	public void verify_that_the_node_details_are_updated_successfully() throws Throwable {

		try {
			String msgTxt = masterBay.messageTxt().getText();

			Assert.assertEquals("Node Details Updated Successfully", msgTxt);

			log.info("Node Details Updated Successfully");

			masterBay.okBtn().click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Given("^Go to Master$")
	public void go_to_master() throws Throwable {
		masterBay.masterYms().click();
		Utils.waitForSeconds(driver, 2);

	}

	@When("^Click on Bay create, Enter (.+), (.+), (.+), select bay timings, select bay costraints (.+), (.+), (.+), (.+), click on createBay$")
	public void click_on_bay_create_enter_select_bay_timings_select_bay_costraints_click_on_createbay(String baycode,
																									  String avgloadingtime, String avgunloadingtime, String vehicletype, String producttype, String loadingtime,
																									  String unloadingtime) throws Throwable {

		masterBay.createBay().click();
		Utils.waitForSeconds(driver, 2);
		masterBay.enterBayCode().sendKeys(baycode + Utils.RandomValue());
		masterBay.enterAvgLoadingTime().sendKeys(avgloadingtime);
		masterBay.enterAvgUnloadingTime().sendKeys(avgunloadingtime);
		masterBay.enterStartTime().click();

		Calendar cal = Calendar.getInstance();
		int currentHour = cal.get(cal.HOUR_OF_DAY) % 12;
		Utils.waitForSeconds(driver, 2);
		Actions action = new Actions(driver);
		action.moveToElement(masterBay.placeNextHour(Integer.toString(currentHour > 11 ? 1 : currentHour + 1), driver))
				.click().perform();
		Utils.waitForSeconds(driver, 2);
		masterBay.dateTimeOkBtn().click();

		masterBay.enterEndTime().click();
		action.moveToElement(masterBay.placeNextHour(Integer.toString(currentHour > 11 ? 1 : currentHour + 2), driver))
				.click().perform();

		masterBay.dateTimeOkBtn().click();

		Utils.waitForSeconds(driver, 2);

		masterBay.vehicleTypeDrpdwn().sendKeys(vehicletype, Keys.DOWN, Keys.ENTER);

		masterBay.selectProductType().sendKeys(producttype);

		Utils.waitForSeconds(driver, 2);

		masterBay.selectProductType().sendKeys(Keys.DOWN, Keys.ENTER);
		masterBay.selectLoadingTime().sendKeys(loadingtime);
		masterBay.selectUnloadingTime().sendKeys(unloadingtime);
		masterBay.createBayDataBtn().click();
	}

	@Then("^Verify that the bay is created successfully$")
	public void verify_that_the_bay_is_created_successfully() throws Throwable {

		try {
			String msgTxt = masterBay.messageTxt().getText();

			Assert.assertEquals("Bay created successfully", msgTxt);

			log.info("Bay created successfully");

			masterBay.okBtn().click();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Given("^Get the Node code from created bay, click on view button$")
	public void get_the_node_code_from_created_bay_click_on_view_button() throws Throwable {

		try {
			String nodeCode = masterBay.ymsCreateBay(driver);
			masterBay.viewBtn().click();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@When("^Click on Edit, add another node contraints (.+), (.+), (.+), (.+), click on UpdateBay$")
	public void click_on_edit_add_another_node_contraints_click_on_updatebay(String vehicletype, String producttype,
																			 String loadingtime, String unloadingtime) throws Throwable {
		try {
			masterBay.bayEditBtn().click();

			masterBay.bayConsAddBtn().click();

			masterBay.vehicleTypeDrpdwn().sendKeys(vehicletype, Keys.DOWN, Keys.ENTER);

			masterBay.selectProductType().sendKeys(producttype);

			Utils.waitForSeconds(driver, 2);

			masterBay.selectProductType().sendKeys(Keys.DOWN, Keys.ENTER);
			masterBay.selectLoadingTime().sendKeys(loadingtime);
			masterBay.selectUnloadingTime().sendKeys(unloadingtime);

			log.info(nodeCode + " Bay Details Updated Successfully");

			masterBay.bayUpdateBtn().click();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Then("^Verify that the bay is updated successfully$")
	public void verify_that_the_bay_is_updated_successfully() throws Throwable {

		try {
			String msgTxt = masterBay.messageTxt().getText();

			Assert.assertEquals("Bay Details updated Successfully", msgTxt);

			masterBay.okBtn().click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

