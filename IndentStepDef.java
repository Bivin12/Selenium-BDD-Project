package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import pageObjects.FODMStatusPage;
import pageObjects.FreightOrderPage;
import pageObjects.IndentPage;
import pageObjects.ShipmentTracking;
import resources.Utils;
import resources.base;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

@RunWith(Cucumber.class)
public class IndentStepDef extends base {

	FreightOrderPage freightPage;
	FODMStatusPage foDispatchMStatusPage;
	ShipmentTracking shipmenTtrackingPage;
	IndentPage indentPage;
	String indentCodeTxt;
	ArrayList<String> orderCode = new ArrayList<String>();

	public IndentStepDef() {
		indentPage = new IndentPage(driver);
		foDispatchMStatusPage = new FODMStatusPage(driver);
	}

	@Given("^Click on Indent mgmt, Indent listing and indent creation button$")
	public void click_on_indent_mgmt_indent_listing_and_indent_creation_button() throws Throwable {
		try {
			indentPage.indentTabLink().click();
			indentPage.indentList().click();
			indentPage.createIndentBtn().click();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@When("^Enter (.+), (.+), (.+) and (.+), click on create button$")
	public void enter_and_click_on_create_button(String lane, String vehicletype, String noofvehicles, String remarks)
			throws Throwable {

		try {
			indentPage.enterLane().sendKeys(lane);
			Utils.waitForSeconds(driver, 2);
			indentPage.enterLane().sendKeys(Keys.DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			indentPage.enterVehicleType().sendKeys(vehicletype, Keys.DOWN, Keys.ENTER);

			indentPage.enterVehicleNo().sendKeys(noofvehicles);

			indentPage.placementDateTimeField().click();

			Utils.waitForSeconds(driver, 2);

			indentPage.placementCurrentDate().click();

			Calendar cal = Calendar.getInstance();
			int currentHour = cal.get(cal.HOUR_OF_DAY) % 12;
			Utils.waitForSeconds(driver, 2);

			Actions action = new Actions(driver);

			action.moveToElement(
							indentPage.placeNextHour(Integer.toString(currentHour > 11 ? 1 : currentHour + 1), driver)).click()
					.perform();

			Utils.waitForSeconds(driver, 2);

			indentPage.calDateTimeOk().click();

			indentPage.appointmentDateTimeField().click();

			Utils.waitForSeconds(driver, 2);

			indentPage.placementCurrentDate().click();

			action.moveToElement(
							indentPage.placeNextHour(Integer.toString(currentHour > 11 ? 1 : currentHour + 2), driver)).click()
					.perform();
			indentPage.calDateTimeOk().click();

			indentPage.remarks().sendKeys(remarks);
			indentPage.createDataBtn().click();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	@Then("^Verify that the indent is created successfully, get the indent code$")
	public void verify_that_the_indent_is_created_successfully_get_the_indent_code() throws Throwable {
		try {
			Assert.assertEquals("Indent Created Successfully", indentPage.messageCreationTxt().getText());
			indentPage.messageOkBtn().click();
			indentCodeTxt = indentPage.indentCode().getText();
			System.out.println(indentCodeTxt);

			Utils.waitForSeconds(driver, 15);
			indentPage.detailsBtn().click();

			Utils.waitForSeconds(driver, 2);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@And("^Click on Details, if the order status is Pending, add shipment with data (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+),(.+), (.+) and (.+)$")
	public void click_on_details_if_the_order_status_is_pending_add_shipment_with_data_and(String volume, String weight,
																						   String lrnumber, String shipmentrefid, String length, String width, String height, String noofpackages,
																						   String materialtype, String quantity, String reamsrksshipment) throws Throwable {
		try {
			System.out.println("Number of vehicle and it's orders " + indentPage.indentOrderList().size());

			driver.navigate().refresh();

			List<WebElement> orderStatusList = indentPage.indentOrderStatus();

			List<WebElement> viewBtnList = indentPage.indentOrderListViewBtn();

			for (int iCount = 0; iCount < orderStatusList.size(); iCount++) {

				if (orderStatusList.get(iCount).getText().contains("PENDING")) {

					viewBtnList.get(iCount).click();

					Utils.waitForSeconds(driver, 2);

					String orderCodeText = indentPage.indentOrderCode().getText();

					String indentOrderCodeString = orderCodeText.substring(10, orderCodeText.length() - 0);

					orderCode.add(indentOrderCodeString);

					System.out.println(orderCode);

					indentPage.indentAddShipmentBtn().click();
					indentPage.enterVolume().sendKeys(volume);
					indentPage.enterWeight().sendKeys(weight);
					indentPage.enterLRNumber().sendKeys(lrnumber + Utils.RandomValue());
					indentPage.enterShipmentRefId().sendKeys(shipmentrefid + Utils.RandomValue());
					indentPage.enterLength().sendKeys(length);
					indentPage.enterWidth().sendKeys(width);
					indentPage.enterHeight().sendKeys(height);
					indentPage.enterNoOfPackages().sendKeys(noofpackages);
					indentPage.enterMaterialName().sendKeys(materialtype);
					Utils.waitForSeconds(driver, 2);
					indentPage.enterMaterialName().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
					indentPage.enterQuantity().sendKeys(quantity);

					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView();", indentPage.shipmentSaveBtn());

					indentPage.enterRemarks().sendKeys(reamsrksshipment + Utils.RandomValue());
					indentPage.shipmentSaveBtn().click();
					Utils.waitForSeconds(driver, 12);
					Assert.assertEquals("Operation Successful", indentPage.messageCreationTxt().getText());
					Utils.waitForSeconds(driver, 3);
					indentPage.messageOkBtn().click();
					System.out
							.println("Shipment is added successfully to the " + indentPage.indentOrderCode().getText());
					Utils.waitForSeconds(driver, 2);
					indentPage.OrderBackBtn().click();
				}
			}

			indentPage.indentBackBtn().click();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@And("^Go to inbound, add vehicle with data (.+), (.+), (.+), (.+) select sourcetype and trackingasset and marked the order as placed, go to outbound, fill (.+), (.+) marked the order as dispatched$")
	public void go_to_inbound_add_vehicle_with_data_select_sourcetype_and_trackingasset_and_marked_the_order_as_placed_go_to_outbound_fill_marked_the_order_as_dispatched(
			String vehiclenumber, String drivername, String drivernumber, String waybillnumber, String lrnumber,
			String referenceid) throws Throwable {
		try {
			indentPage.dispatchMgmtTab().click();
			indentPage.inboundTab().click();

			for (int zCount = 0; zCount < orderCode.size(); zCount++) {
				foDispatchMStatusPage.filterDMSelectOC().click();
				Utils.waitForSeconds(driver, 2);
				foDispatchMStatusPage.optionOCSelectDM().click();
				foDispatchMStatusPage.enterOrderCode().sendKeys(orderCode.get(zCount));
				indentPage.searchBtn().click();

				Assert.assertTrue("Order code " + orderCode.get(zCount) + " is searched successfully",
						foDispatchMStatusPage.inboundDataRow().isDisplayed());

				foDispatchMStatusPage.btnGateIn().click();
				foDispatchMStatusPage.selectCheckboxGI().click();

				if (foDispatchMStatusPage.selectCheckboxGI().isSelected()) {
					foDispatchMStatusPage.placeBtnInboundODGI().click();
				}

				else {
					System.out.println("Shipment is not selected");
				}

				Utils.waitForSeconds(driver, 2);
				foDispatchMStatusPage.enterVehicleNoGI().sendKeys(vehiclenumber + Utils.RandomValue());

				foDispatchMStatusPage.enterDriverNameGI().sendKeys(drivername);
				foDispatchMStatusPage.enterDriverNoGI().sendKeys(drivernumber);
				foDispatchMStatusPage.enterAWBGIs().sendKeys(waybillnumber);

				foDispatchMStatusPage.createVehicleBtnFO().click();
				Assert.assertTrue("User is on create vehicle popup in Freight Order creation",
						foDispatchMStatusPage.sourceTypeCv().isDisplayed());

				foDispatchMStatusPage.sourceTypeCv().click();
				Utils.waitForSeconds(driver, 2);
				foDispatchMStatusPage.sourceTypeFoCv().click();

				foDispatchMStatusPage.trackingAssetCv().click();
				Utils.waitForSeconds(driver, 2);
				foDispatchMStatusPage.trackingAssetFoCv().click();

				foDispatchMStatusPage.createVBtn().click();

				foDispatchMStatusPage.placeShipmentBtnGI().click();
				foDispatchMStatusPage.vehTrackGIProceedBtn().click();

				Utils.waitForSeconds(driver, 3);
				String freightOrderMsg = freightPage.freightOrderSuccessLabel().getText();
				String freightOrderNr = freightOrderMsg.substring(freightOrderMsg.indexOf("(") + 1,
						freightOrderMsg.indexOf(")"));
				Assert.assertTrue("--Freight Order is created successfully--",
						freightPage.freightSuccessOk().isDisplayed());

				Utils.waitForSeconds(driver, 2);

				freightPage.freightSuccessOk().click();

				Assert.assertTrue("Order " + orderCode.get(zCount) + " is placed successfully" + freightOrderMsg,
						freightOrderNr.equals(orderCode.get(zCount)));

				indentPage.dispatchMgmtTab().click();

				Assert.assertTrue("User is successfully redirected to the Outbound",
						foDispatchMStatusPage.filterDMSelectOC().isDisplayed());
				foDispatchMStatusPage.filterDMSelectOC().click();
				Utils.waitForSeconds(driver, 2);
				foDispatchMStatusPage.optionOCSelectDM().click();
				Utils.waitForSeconds(driver, 5);
				foDispatchMStatusPage.enterOrderCode().sendKeys(orderCode.get(zCount));
				indentPage.searchBtn().click();

				Assert.assertTrue("Order code " + orderCode.get(zCount) + " is searched successfully",
						foDispatchMStatusPage.outboundDataRow().isDisplayed());
				foDispatchMStatusPage.outboundGateOutBtn().click();

				foDispatchMStatusPage.dispatchBtnOD().click();
				foDispatchMStatusPage.dispatchRefId().sendKeys(lrnumber + Utils.Random());
				foDispatchMStatusPage.dispatchLRNo().sendKeys(referenceid + Utils.Random());
				foDispatchMStatusPage.startTripCheckboxD().click();
				foDispatchMStatusPage.dispatchBtnSP().click();

				Utils.waitForSeconds(driver, 3);
				String freightOrderMsgDispatch = freightPage.freightOrderSuccessLabel().getText();
				String freightOrderNrDispatch = freightOrderMsgDispatch
						.substring(freightOrderMsgDispatch.indexOf("(") + 1, freightOrderMsgDispatch.indexOf(")"));
				Assert.assertTrue("Order is dispatched successfully" + freightOrderMsgDispatch,
						freightOrderNrDispatch.equals(orderCode.get(zCount)));

				Utils.waitForElementClickable(driver, foDispatchMStatusPage.printELRBtnD(), 3);
				foDispatchMStatusPage.printELRBtnD().click();

				Utils.waitForElementClickable(driver, foDispatchMStatusPage.printELRBtnPDF(), 3);
				Assert.assertTrue(
						"--Order is dispatched successfully and Print ELR button is displayed on with the ELR data--",
						foDispatchMStatusPage.printELRBtnPDF().isEnabled());

				System.out.println("Order " + orderCode.get(zCount)
						+ " is dispatched successfully and Print ELR button is displayed on with the ELR data");
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@And("^cancel the indent, verify that all the indent is marked as canceled$")
	public void cancel_the_indent_verify_that_all_the_indent_is_marked_as_canceled() throws Throwable {

		try {
			indentPage.cancelBtn().click();

			indentPage.okBtn().click();

			Utils.waitForSeconds(driver, 2);

			Assert.assertTrue("Indent is marked as canceled",
					indentPage.messageCreationTxt().getText().contains("Cancelled"));

			String cancelMsg = indentPage.messageCreationTxt().getText();

			String cancelIndentCode = cancelMsg.substring(cancelMsg.indexOf("(") + 1, cancelMsg.indexOf(")"));

			Utils.waitForSeconds(driver, 2);

			indentPage.okBtn().click();

			if (indentPage.indentStatus().getText().contains("Cancelled")) {

				System.out.println(cancelIndentCode + " is marked as cancelled");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@And("^cancel the order with \"([^\"]*)\" and verify that order is marked as canceled but indent is still in processed$")
	public void cancel_the_order_with_something_and_verify_that_order_is_marked_as_canceled_but_indent_is_still_in_processed(
			String strArg1) throws Throwable {

		List<WebElement> orderStatusList = indentPage.indentOrderStatus();

		List<WebElement> viewBtnList = indentPage.indentOrderListViewBtn();

		for (int iCount = 0; iCount < orderStatusList.size(); iCount++) {

			if (orderStatusList.get(iCount).getText().contains("PENDING")) {

				viewBtnList.get(iCount).click();

				Utils.waitForSeconds(driver, 2);

				String orderCodeText = indentPage.indentOrderCode().getText();

				String indentOrderCodeString = orderCodeText.substring(10, orderCodeText.length() - 0);

				orderCode.add(indentOrderCodeString);

			}
		}

		indentPage.cancelBtn().click();

		indentPage.enterComment().sendKeys("This comment is for testing");

		indentPage.proceedBtn().click();

		Utils.waitForSeconds(driver, 2);

		String getCancelMsg = indentPage.messageCreationTxt().getText();

		String cancelOrderCode = getCancelMsg.substring(getCancelMsg.indexOf("(") + 1, getCancelMsg.indexOf(")"));

		System.out.println(cancelOrderCode + " Order is marked as canceled");

		indentPage.okBtn().click();

		Assert.assertTrue(cancelOrderCode + " Order is marked as canceled",
				indentPage.orderStatusCancel().getText().contains("CANCELLED"));

		System.out.println(cancelOrderCode + " Order is marked as " + indentPage.orderStatusCancel().getText());

		indentPage.OrderBackBtn().click();

		indentPage.OrderBackBtn().click();

		String indentCode = indentPage.indentCode().getText();

		System.out.println(indentCode);

		for (int jCount = 0; jCount < indentPage.indentOrderList().size(); jCount++) {

			System.out.println(indentPage.indentOrderList().size());

			if (indentPage.indentOrderList().get(jCount).getText().contains(indentCodeTxt)) {

				Assert.assertTrue(indentCode + " is in the Processed status",
						indentPage.indentCodeStatus().get(jCount).getText().contains("Processed"));
				System.out.println(indentCode + " is in the Processed status");
				break;
			}

		}

	}

}

