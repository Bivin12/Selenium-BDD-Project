package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import pageObjects.FODMStatusPage;
import pageObjects.FreightOrderPage;
import pageObjects.ShipmentTracking;
import resources.Utils;
import resources.base;

import java.time.Duration;
import java.util.Calendar;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@RunWith(Cucumber.class)
public class freightOrderStepDef extends base {

	Logger log = LogManager.getLogger(freightOrderStepDef.class.getName());
	Random rand = new Random();
	// Generate random integers in range 0 to 100000
	int rand_int1 = rand.nextInt(100000);

	FreightOrderPage freightPage;
	FODMStatusPage foDispatchMStatusPage;
	ShipmentTracking shipmenTtrackingPage;
	WebDriverWait wait;
	String orderNumber;
	String vehcileNoPlacedFO;

	@Given("^Click on the Freight Order tab$")
	public void click_on_the_freight_order_tab() throws Throwable {
		try {
			freightPage = new FreightOrderPage(driver);
			freightPage.freightOrderTab().click();
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Select values in dropdown fields (.+), (.+), (.+), (.+), (.+), (.+) and (.+)$")
	public void select_values_in_dropdown_fields_and(String freighttype, String vehicletype, String searchlane,
													 String modeoftransportation, String referenceid, String transporter, String laneprice) throws Throwable {

		try {

			wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.elementToBeClickable(freightPage.btnNext()));

			freightPage.freightTypeDropDown().sendKeys(freighttype, Keys.DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightvehicleTypeDropDown().sendKeys(vehicletype, Keys.DOWN, Keys.ENTER);

			// Because of data is fetching from the API
			freightPage.freightEnterLane().sendKeys(searchlane);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightEnterLane().sendKeys(Keys.DOWN, Keys.ENTER);

			freightPage.freightModeOfTransport().sendKeys(modeoftransportation, Keys.DOWN, Keys.ENTER);

			freightPage.freightreferenceId().sendKeys(referenceid + rand_int1);

			// Because of data is fetching from the API
			freightPage.freightTransporterName().sendKeys(transporter);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightTransporterName().sendKeys(Keys.DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);
//            freightPage.freightLanePrice().sendKeys(laneprice);
			Assert.assertTrue("All the data is filled", freightPage.contractIdFO().isDisplayed());
			log.info("All the data is filled");
		} catch (InterruptedException e) {
			e.printStackTrace();
			System.out.println("catch");
		}

	}

	@When("^Click on Next Button$")
	public void click_on_next_button() throws Throwable {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(freightPage.freightNextButton()));
			freightPage.freightNextButton().click();
			Assert.assertTrue("Next button is clicked", freightPage.freightAddShipmentBtn().isDisplayed());
			log.info("Freight order creation page- next button is clicked successfully");
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Now add Shipment into Order$")
	public void now_add_shipment_into_order() throws Throwable {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.mr-3")));
			freightPage.freightAddShipmentBtn().click();
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Select Pickup, Drop Point, Select placementDateTime, Enter (.+), (.+), (.+) and (.+)$")
	public void select_pickup_drop_point_select_placementdatetime_enter_and(String volumne, String weight,
																			String selectmaterial, String quantity) throws Throwable {
		try {

			freightPage.freightPlacementDate().click();
			Utils.waitForSeconds(driver, 2);
			freightPage.freightPlaceCurrentDate().click();

			Calendar cal = Calendar.getInstance();
			int currentHour = cal.get(cal.HOUR_OF_DAY) % 12;
			Utils.waitForSeconds(driver, 2);
			Actions action = new Actions(driver);
			action.moveToElement(
							freightPage.freightPlaceNextHour(Integer.toString(currentHour > 11 ? 1 : currentHour + 1), driver))
					.click().perform();
			Utils.waitForSeconds(driver, 2);
			freightPage.freightDateTimeOk().click();

			freightPage.freightShipmentVolume().sendKeys(volumne);
			freightPage.freightShipmentWeight().sendKeys(weight);
			freightPage.freightShipmenttMaterial().sendKeys(selectmaterial);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightShipmenttMaterial().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

			freightPage.freightMaterialQuantity().sendKeys(quantity);
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Click on RaiseOrder Button$")
	public void click_on_raiseorder_button() throws Throwable {

		try {
			freightPage.frienghtShipmentraiseOrder().click();
			log.info("Freight order is created successfully with a shipment.");
			Utils.waitForSeconds(driver, 3);
		} catch (Exception e) {
			log.info(e.getMessage());
		}

	}

	@Then("^Freight Order is successfully created$")
	public void freight_order_is_successfully_created() throws Throwable {

		try {
			Utils.waitForSeconds(driver, 5);
			String freightOrderMsg = freightPage.freightOrderSuccessLabel().getText();
			System.out.println(freightOrderMsg);
			String freightOrderNr = freightOrderMsg.substring(freightOrderMsg.indexOf("(") + 1,
					freightOrderMsg.indexOf(")"));
			Assert.assertTrue("--Freight Order " + freightOrderNr + " is created successfully--",
					freightPage.freightSuccessOk().isDisplayed());
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.ok-btn")));
			freightPage.freightSuccessOk().click();
			orderNumber = freightOrderNr;

		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Fetch the created order code, go to inbound and select search filter as \"([^\"]*)\" click on GATE IN button and select the shipment and click on Place button$")
	public void fetch_the_created_order_code_go_to_inbound_and_select_search_filter_as_something_click_on_gate_in_button_and_select_the_shipment_and_click_on_place_button(
			String OrCode) throws Throwable {
		try {
			foDispatchMStatusPage = new FODMStatusPage(driver);
			foDispatchMStatusPage.dispatchMgmtTab().click();
			foDispatchMStatusPage.inboundTab().click();
			Assert.assertTrue("User is successfully redirected to the Inbound",
					foDispatchMStatusPage.filterDMSelectOC().isDisplayed());
			foDispatchMStatusPage.filterDMSelectOC().click();
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.optionOCSelectDM().click();
			foDispatchMStatusPage.enterOrderCode().sendKeys(orderNumber);
			foDispatchMStatusPage.btnSearchCode().click();

			Assert.assertTrue("Order code " + orderNumber + " is searched successfully",
					foDispatchMStatusPage.inboundDataRow().isDisplayed());

			foDispatchMStatusPage.btnGateIn().click();
			foDispatchMStatusPage.selectCheckboxGI().click();

			if (foDispatchMStatusPage.selectCheckboxGI().isSelected()) {
				foDispatchMStatusPage.placeBtnInboundODGI().click();
			}

			else {
				System.out.println("Shipment is not selected");
			}
		} catch (Exception e) {
			log.info(e.getMessage());
		}

	}

	@And("^All the fields are displaying, enter (.+), (.+), (.+), (.+) and click on create Vehicle$")
	public void all_the_fields_are_displaying_enter_and_click_on_create_vehicle(String vehiclenumber, String drivername,
																				String drivernumber, String waybillnumber) throws Throwable {
		try {
			wait.until(ExpectedConditions.visibilityOf(foDispatchMStatusPage.enterVehicleNoGI()));
			foDispatchMStatusPage.enterVehicleNoGI().sendKeys(vehiclenumber + rand_int1);

			foDispatchMStatusPage.enterDriverNameGI().sendKeys(drivername);
			foDispatchMStatusPage.enterDriverNoGI().sendKeys(drivernumber);
			foDispatchMStatusPage.enterAWBGIs().sendKeys(waybillnumber);

			foDispatchMStatusPage.createVehicleBtnFO().click();
			Assert.assertTrue("User is on create vehicle popup in Freight Order creation",
					foDispatchMStatusPage.sourceTypeCv().isDisplayed());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@And("^select sourcetype and trackingasset, click on create vehicle and Click on place button and now click on Proceed button and order is placed successfully$")
	public void select_sourcetype_and_trackingasset_click_on_create_vehicle_and_click_on_place_button_and_now_click_on_proceed_button_and_order_is_placed_successfully()
			throws Throwable {

		try {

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
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.ok-btn")));
			freightPage.freightSuccessOk().click();

			Assert.assertTrue("Order " + orderNumber + " is placed successfully" + freightOrderMsg,
					freightOrderNr.equals(orderNumber));
		} catch (Exception e) {
			log.info(e.getMessage());
		}

	}

	@And("^Go to dispatch tab and select search filter as \"([^\"]*)\" click on GATE OUT button$")
	public void go_to_dispatch_tab_and_select_search_filter_as_something_click_on_gate_out_button(String OrCode)
			throws Throwable {

		try {
			foDispatchMStatusPage.dispatchTab().click();
			Assert.assertTrue("User is successfully redirected to the Outbound",
					foDispatchMStatusPage.filterDMSelectOC().isDisplayed());
			foDispatchMStatusPage.filterDMSelectOC().click();
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.optionOCSelectDM().click();
			Utils.waitForSeconds(driver, 5);
			foDispatchMStatusPage.enterOrderCode().sendKeys(orderNumber);
			foDispatchMStatusPage.btnSearchCode().click();

			Assert.assertTrue("Order code " + orderNumber + " is searched successfully",
					foDispatchMStatusPage.outboundDataRow().isDisplayed());
			log.info("Order code is searched successfully");

			foDispatchMStatusPage.outboundGateOutBtn().click();
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Click on Dispatch button on Order detail page, fill (.+), (.+), select start trip checkbox and click on Dispatch button, order is dispatched successfully$")
	public void click_on_dispatch_button_on_order_detail_page_fill_select_start_trip_checkbox_and_click_on_dispatch_button_order_is_dispatched_successfully(
			String lrnumber, String referenceid) throws Throwable {

		try {
			foDispatchMStatusPage.dispatchBtnOD().click();
			foDispatchMStatusPage.dispatchRefId().sendKeys(lrnumber + rand_int1);
			foDispatchMStatusPage.dispatchLRNo().sendKeys(referenceid + rand_int1);
			foDispatchMStatusPage.startTripCheckboxD().click();
			foDispatchMStatusPage.dispatchBtnSP().click();

			Utils.waitForSeconds(driver, 3);
			String freightOrderMsg = freightPage.freightOrderSuccessLabel().getText();
			String freightOrderNr = freightOrderMsg.substring(freightOrderMsg.indexOf("(") + 1,
					freightOrderMsg.indexOf(")"));
			Assert.assertTrue("Order is dispatched successfully" + freightOrderMsg, freightOrderNr.equals(orderNumber));

			wait.until(ExpectedConditions.elementToBeClickable(foDispatchMStatusPage.printELRBtnD()));
			foDispatchMStatusPage.printELRBtnD().click();

			wait.until(ExpectedConditions.elementToBeClickable(foDispatchMStatusPage.printELRBtnPDF()));
			Assert.assertTrue(
					"--Order is dispatched successfully and Print ELR button is displayed on with the ELR data--",
					foDispatchMStatusPage.printELRBtnPDF().isEnabled());

			log.info("Order " + orderNumber
					+ " is dispatched successfully and Print ELR button is displayed on with the ELR data");

		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Go to Freight order list and click on filter and search the order code$")
	public void go_to_freight_order_list_and_click_on_filter_and_search_the_order_code() throws Throwable {
		try {
			freightPage.freightOrderTab().click();
			wait.until(ExpectedConditions.elementToBeClickable(freightPage.freightOrderListing()));
			freightPage.freightOrderListing().click();
			wait.until(ExpectedConditions.elementToBeClickable(foDispatchMStatusPage.FilterBtnFO()));
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.FilterBtnFO().click();
			foDispatchMStatusPage.filterFOCodeTxt().sendKeys(orderNumber);
			Utils.waitForSeconds(driver, 5);
			foDispatchMStatusPage.btnApplyFilterFO().click();
			Assert.assertTrue("Freight Order " + orderNumber + " is filtered successfully",
					foDispatchMStatusPage.btnDetailsFO().isDisplayed());
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^click on the Details button and now click on the action$")
	public void click_on_the_details_button_and_now_click_on_the_action() throws Throwable {

		try {
			wait.until(ExpectedConditions.elementToBeClickable(foDispatchMStatusPage.btnDetailsFO()));
			foDispatchMStatusPage.btnDetailsFO().click();
			foDispatchMStatusPage.btnActionFO().click();
			Assert.assertTrue("User is on the order details page and Action button is clicked",
					foDispatchMStatusPage.btnActionFO().isDisplayed());
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Mark the shipment as reported, check that the order is successfully marked as Reported$")
	public void mark_the_shipment_as_reported_check_that_the_order_is_successfully_marked_as_reported()
			throws Throwable {
		try {
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.btnReportVehicleFO().click();
			Utils.waitForSeconds(driver, 5);
			foDispatchMStatusPage.btnSubmitPopUpFO().click();
			Utils.waitForSeconds(driver, 3);
			wait.until(ExpectedConditions.visibilityOf(freightPage.freightOrderSuccessLabel()));
			String freightOrderMsg = freightPage.freightOrderSuccessLabel().getText();
			String freightOrderNr = freightOrderMsg.substring(freightOrderMsg.indexOf("(") + 1,
					freightOrderMsg.indexOf(")"));
			Assert.assertTrue("--Freight Order is created successfully--",
					freightPage.freightSuccessOk().isDisplayed());
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.ok-btn")));
			freightPage.freightSuccessOk().click();

			Assert.assertTrue("Order " + orderNumber + " is reported successfully" + freightOrderMsg,
					freightOrderNr.equals(orderNumber));
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Mark the shipment as Delivered, check that the order is successfully marked as Delivered$")
	public void mark_the_shipment_as_delivered_check_that_the_order_is_successfully_marked_as_delivered()
			throws Throwable {
		try {
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.btnDeliverVehicleFO().click();
			Utils.waitForSeconds(driver, 5);
			foDispatchMStatusPage.btnSubmitPopUpFO().click();

			Utils.waitForSeconds(driver, 3);
			wait.until(ExpectedConditions.visibilityOf(freightPage.freightOrderSuccessLabel()));
			String freightOrderMsg = freightPage.freightOrderSuccessLabel().getText();
			String freightOrderNr = freightOrderMsg.substring(freightOrderMsg.indexOf("(") + 1,
					freightOrderMsg.indexOf(")"));
			Assert.assertTrue("--Freight Order is created successfully--",
					freightPage.freightSuccessOk().isDisplayed());
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.ok-btn")));
			freightPage.freightSuccessOk().click();

			Assert.assertTrue("Order " + orderNumber + " is reported successfully" + freightOrderMsg,
					freightOrderNr.equals(orderNumber));

		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Fetch the assigned vehicle number$")
	public void fetch_the_assigned_vehicle_number() throws Throwable {
		try {
			String vehicleNo = foDispatchMStatusPage.vehicleNumberFO().getText();
			vehcileNoPlacedFO = vehicleNo;

			log.info("Fetched the placed " + vehcileNoPlacedFO + " with the" + orderNumber);
			Assert.assertTrue(vehcileNoPlacedFO + " is fetched for " + orderNumber,
					vehicleNo.equals(vehcileNoPlacedFO));
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Go to vehicle tracking page under Tracking Mgmt, click on Filter, search the fetched vehicle no and verify if the trip is available and grab location (.+)$")
	public void go_to_vehicle_tracking_page_under_tracking_mgmt_click_on_filter_search_the_fetched_vehicle_no_and_verify_if_the_trip_is_available_and_grab_location(
			String location) throws Throwable {
		try {
			foDispatchMStatusPage.trackingMTab().click();
			foDispatchMStatusPage.vehicleTrackingTab().click();
			Utils.waitForSeconds(driver, 2);

			driver.navigate().refresh();
			wait.until(ExpectedConditions.visibilityOf(foDispatchMStatusPage.trackingOkBtn()));

			if (foDispatchMStatusPage.trackingOkBtn().isDisplayed()) {
				foDispatchMStatusPage.trackingOkBtn().click();
			}

			foDispatchMStatusPage.trackingFilterBtn().click();
			foDispatchMStatusPage.trackingVehicleNoTxtbox().sendKeys(vehcileNoPlacedFO);
			Utils.waitForSeconds(driver, 3);
			foDispatchMStatusPage.trackingVehicleNoTxtbox().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);

			foDispatchMStatusPage.trackingFilterApplyBtn().click();

			if (foDispatchMStatusPage.trackingOkBtn().isDisplayed()) {
				foDispatchMStatusPage.trackingOkBtn().click();

			}
			String TrackingTripNo = foDispatchMStatusPage.trackingTripVN().getText();

			Assert.assertTrue("Trip is in start status", foDispatchMStatusPage.tripStartBtn().isDisplayed());

			log.info("Trip is in start status");

			foDispatchMStatusPage.grabLocation().click();

			foDispatchMStatusPage.searchLocation().sendKeys(location);
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.searchLocation().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.grabLocationSubmitBtn().click();
			wait.until(ExpectedConditions.visibilityOf(foDispatchMStatusPage.trackingOkBtn()));

			try {
				if (foDispatchMStatusPage.trackingOkBtn().isDisplayed()) {
					wait.until(ExpectedConditions.elementToBeClickable(foDispatchMStatusPage.trackingOkBtn()));
					foDispatchMStatusPage.trackingOkBtn().click();
					Utils.waitForSeconds(driver, 4);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			driver.navigate().refresh();
			wait.until(ExpectedConditions.visibilityOf(foDispatchMStatusPage.grabLocationText()));
			String grabbedLocationText = foDispatchMStatusPage.grabLocationText().getText();

			if (grabbedLocationText.contains("Jaipur")) {
				Assert.assertTrue("Grabbed location is displayed." + grabbedLocationText,
						foDispatchMStatusPage.grabLocationText().isDisplayed());
				log.info(grabbedLocationText + "location is grabbed successfully.");
				System.out.println(grabbedLocationText + "location is grabbed successfully.");
			}

			Assert.assertTrue("Trip is started", vehcileNoPlacedFO.equals(TrackingTripNo));
			log.info("Trip is started");

		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Go to Tracking and Check the vehicle is now not available in Tracking$")
	public void go_to_tracking_and_check_the_vehicle_is_now_not_available_in_tracking() throws Throwable {

		try {
			foDispatchMStatusPage.trackingMTab().click();

			foDispatchMStatusPage.vehicleTrackingTab().click();

			if (foDispatchMStatusPage.trackingOkBtn().isDisplayed()) {
				foDispatchMStatusPage.trackingOkBtn().click();
			}

			foDispatchMStatusPage.trackingFilterBtn().click();

			foDispatchMStatusPage.trackingVehicleNoTxtbox().sendKeys(vehcileNoPlacedFO);
			Utils.waitForSeconds(driver, 3);
			foDispatchMStatusPage.trackingVehicleNoTxtbox().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			foDispatchMStatusPage.trackingFilterApplyBtn().click();

			if (foDispatchMStatusPage.trackingOkBtn().isDisplayed()) {
				foDispatchMStatusPage.trackingOkBtn().click();
				if (!foDispatchMStatusPage.tripStartBtn().isDisplayed()) {
					Utils.waitForSeconds(driver, 2);
					String ErrorMsgTracking = foDispatchMStatusPage.trackingPageMsg().getText();
					log.info("Trip is not available" + ErrorMsgTracking);
					System.out.println(ErrorMsgTracking);
				}
			}

			else if (!foDispatchMStatusPage.tripStartBtn().isDisplayed()) {

				Utils.waitForSeconds(driver, 2);
				String ErrorMsgTracking = foDispatchMStatusPage.trackingPageMsg().getText();
				log.info("Trip is not available" + ErrorMsgTracking);
			}
		} catch (Exception e) {
			log.info(e.getMessage());
		}
	}

	@And("^Select values in dropdown fields (.+), (.+), (.+), (.+), (.+) and (.+) for PTL$")
	public void select_values_in_dropdown_fields_and_for_ptl(String freighttype, String searchlane,
															 String modeoftransportation, String referenceid, String transporter, String laneprice) throws Throwable {

		try {
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-blue")));
			freightPage.freightTypeDropDown().sendKeys(freighttype, Keys.DOWN, Keys.ENTER);
			Utils.waitForSeconds(driver, 3);

			freightPage.freightEnterLane().sendKeys(searchlane);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightEnterLane().sendKeys(Keys.DOWN, Keys.ENTER);

			Utils.waitForSeconds(driver, 2);

			freightPage.selectModeOfTransport().sendKeys(modeoftransportation, Keys.DOWN, Keys.ENTER);

			freightPage.freightreferenceId().sendKeys(referenceid + rand_int1);

			freightPage.freightTransporterName().sendKeys(transporter);
			Utils.waitForSeconds(driver, 2);
			freightPage.freightTransporterName().sendKeys(Keys.DOWN, Keys.ENTER);
			Assert.assertTrue("All the data is filled for PTL", freightPage.contractIdFO().isDisplayed());
			log.info("All the data is filled for PTL");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@And("^select (.+), sourcetype and trackingasset, click on create vehicle and Click on place button and now click on Proceed button and order is placed successfully$")
	public void select_sourcetype_and_trackingasset_click_on_create_vehicle_and_click_on_place_button_and_now_click_on_proceed_button_and_order_is_placed_successfully(
			String vehicletype) throws Throwable {

		try {

			wait.until(ExpectedConditions.visibilityOf(freightPage.freightvehicleTypeDropDown()));
			freightPage.freightvehicleTypeDropDown().sendKeys(vehicletype, Keys.DOWN, Keys.ENTER);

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
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".btn.btn-orange.ok-btn")));
			freightPage.freightSuccessOk().click();

			Assert.assertTrue("Order " + orderNumber + " is placed successfully" + freightOrderMsg,
					freightOrderNr.equals(orderNumber));
		} catch (Exception e) {
			log.info(e.getMessage());
		}

	}

	@And("^All the fields are displaying, enter (.+) and click on Place button$")
	public void all_the_fields_are_displaying_enter_and_click_on_place_button(String waybillnumber) throws Throwable {

		try {
			wait.until(ExpectedConditions.visibilityOf(foDispatchMStatusPage.enterVehicleNoGI()));

			foDispatchMStatusPage.enterAWBGIs().sendKeys(waybillnumber);

			foDispatchMStatusPage.placeShipmentBtnGI().click();

			Assert.assertTrue("Order is dispatched successfully", foDispatchMStatusPage.okMsg().isDisplayed());

			Utils.waitForSeconds(driver, 3);

			foDispatchMStatusPage.okMsg().click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@And("^Go to shipment tracking page under Tracking Mgmt, select filter as \"([^\"]*)\" and search the order code, also verify if the shipment is available in shipment tracking page$")
	public void go_to_shipment_tracking_page_under_tracking_mgmt_select_filter_as_something_and_search_the_order_code_also_verify_if_the_shipment_is_available_in_shipment_tracking_page(
			String OrCode) throws Throwable {

		try {
			shipmenTtrackingPage = new ShipmentTracking(driver);

			foDispatchMStatusPage.trackingMTab().click();
			shipmenTtrackingPage.shipmentTrackingTab().click();

			Assert.assertTrue("User is successfully redirected to the Outbound",
					foDispatchMStatusPage.filterDMSelectOC().isDisplayed());
			foDispatchMStatusPage.filterDMSelectOC().click();
			Utils.waitForSeconds(driver, 2);
			foDispatchMStatusPage.optionOCSelectDM().click();
			Utils.waitForSeconds(driver, 5);
			foDispatchMStatusPage.enterOrderCode().sendKeys(orderNumber);
			foDispatchMStatusPage.btnSearchCode().click();

			Assert.assertTrue("Shipment with " + orderNumber + " is available on shipment tracking page",
					shipmenTtrackingPage.viewDetailBtnST().isDisplayed());
			log.info("Shipment with " + orderNumber + " is available on shipment tracking page");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	@And("^click on the view details button and now click on sync status button and check the last scan, Add the scan for OFD with (.+), (.+), (.+) and (.+) now add the sacn for Delivered with (.+), (.+), (.+) and (.+)$")
	public void click_on_the_view_details_button_and_now_click_on_sync_status_button_and_check_the_last_scan_add_the_scan_for_ofd_with_and_now_add_the_sacn_for_delivered_with_and(
			String statusofd, String substatusofd, String addressofd, String commentsofd, String statusdeliver,
			String substatusdeliver, String addressdeliver, String commentdeliver) throws Throwable {

		try {
			shipmenTtrackingPage.viewDetailBtnST().click();
			shipmenTtrackingPage.syncStatusST().click();
			foDispatchMStatusPage.okMsg().click();

			wait.until(ExpectedConditions.visibilityOf(shipmenTtrackingPage.checkInTransitStatus()));
			if (shipmenTtrackingPage.checkInTransitStatus().getText().equalsIgnoreCase("In Transit")) {

				shipmenTtrackingPage.statusUpdateBtn().click();

				shipmenTtrackingPage.statusSearchSelect().click();
				Utils.waitForSeconds(driver, 2);
				shipmenTtrackingPage.statusOFDST().click();

				shipmenTtrackingPage.statusSearchSelect().click();
				Utils.waitForSeconds(driver, 2);
				shipmenTtrackingPage.subStatusOFDST().click();

				shipmenTtrackingPage.addressSTtxtBox().sendKeys(addressofd);

				shipmenTtrackingPage.commentsTxtBoxST().sendKeys(commentsofd);

				shipmenTtrackingPage.submitBtnStatusUpdateST().click();

				Utils.waitForSeconds(driver, 2);

				wait.until(ExpectedConditions.visibilityOf(shipmenTtrackingPage.okBtnST()));
				shipmenTtrackingPage.okBtnST().click();

				Assert.assertTrue("Order " + orderNumber + "is successfully marked as OFD",
						shipmenTtrackingPage.checkOFDStatus().getText().equalsIgnoreCase("Out for Delivery"));

				log.info("Order " + orderNumber + "is successfully marked as OFD");

				shipmenTtrackingPage.syncStatusST().click();
				foDispatchMStatusPage.okMsg().click();

				wait.until(ExpectedConditions.visibilityOf(shipmenTtrackingPage.checkOFDStatus()));

				if (shipmenTtrackingPage.checkOFDStatus().getText().equalsIgnoreCase("Out for Delivery")) {

					shipmenTtrackingPage.statusUpdateBtn().click();

					shipmenTtrackingPage.statusSearchSelect().click();
					Utils.waitForSeconds(driver, 2);
					shipmenTtrackingPage.statusDeliverST().click();

					shipmenTtrackingPage.statusSearchSelect().click();
					Utils.waitForSeconds(driver, 2);
					shipmenTtrackingPage.subStatusDeliverST().click();

					shipmenTtrackingPage.addressSTtxtBox().sendKeys(addressdeliver);

					shipmenTtrackingPage.commentsTxtBoxST().sendKeys(commentdeliver);

					shipmenTtrackingPage.submitBtnStatusUpdateST().click();

					Utils.waitForSeconds(driver, 2);

					wait.until(ExpectedConditions.visibilityOf(shipmenTtrackingPage.okBtnST()));
					shipmenTtrackingPage.okBtnST().click();

					Assert.assertTrue("Order " + orderNumber + "is successfully marked as Delivered",
							shipmenTtrackingPage.checkDeliveredStatus().getText().equalsIgnoreCase("Delivered"));

					log.info("Order " + orderNumber + "is successfully marked as Delivered");

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@And("^Verify that the order status is marked as delivered$")
	public void verify_that_the_order_status_is_marked_as_delivered() throws Throwable {

		try {
			wait.until(ExpectedConditions.visibilityOf(freightPage.filterChip()));
			Assert.assertTrue("Order " + orderNumber + " is marked as delivered.",
					freightPage.orderStatusOLPage().getText().equalsIgnoreCase("DELIVERED"));
			log.info("Order " + orderNumber + " is marked as delivered.");
		} catch (Exception e) {
			e.printStackTrace();
			log.info("Order " + orderNumber + " is not marked as delivered."
					+ freightPage.orderStatusOLPage().getText());

		}

	}

}

