package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FOMultipleShipmentPage;
import pageObjects.FreightOrderNewPage;
import resources.*;

import java.io.IOException;
import java.util.List;

@RunWith(Cucumber.class)
public class FOMultipleShipmentStepDef extends base {

    FOMultipleShipmentPage foMultipleShipmentPage;

    FreightOrderNewPage freightOrderNewPage;

    public static String orderCodeFtl;

    public static String orderCodeFtl2;

    public static String orderCodePtl;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public FOMultipleShipmentStepDef() throws IOException, InterruptedException {
        {
            foMultipleShipmentPage = new FOMultipleShipmentPage(driver);
        }

    }


    @Given("^Goto freight order tab and click on raise order button$")
    public void goto_freight_order_tab_and_click_on_raise_order_button() throws Throwable {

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
        foMultipleShipmentPage = new FOMultipleShipmentPage(driver);
        foMultipleShipmentPage.freightOrder().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Goto freight order and send the value(.+)$")
    public void goto_freight_order_and_send_the_value(String freightType) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.freightTypeFoShip().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Goto lane and pass the value(.+)$")
    public void goto_lane_and_pass_the_value(String searchLane) throws Throwable {

        try {

            foMultipleShipmentPage.SearchLane().sendKeys(searchLane);
            List<WebElement> opt = foMultipleShipmentPage.suggestLane();
            for (WebElement au : opt) {
                String txt = au.getText();
                if (txt.equals("Noida1-amritsar1")) {
                    au.click();
                    Utils.waitForSeconds(driver, 3);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on reference id and transporter (.+), (.+)$")
    public void click_on_reference_id_and_transporter(String referenceId, String transporter) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.referenceIdForShip().sendKeys(referenceId + Utils.RandomValue());
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.transporterNameFoShip().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.transporterNameSuggest().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Send the values for fo multiple shipment (.+)$")
    public void send_the_values_for_fo_multiple_shipment(String vehicleType) throws Throwable {

        try {
            foMultipleShipmentPage.vehicleTypeFoShip().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Goto lane price and send the value (.+)$")
    public void goto_lane_price_and_send_the_value(String lanePrice) throws Throwable {

        try {
            foMultipleShipmentPage.lanePriceForShipment().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Goto next button and click on shipment$")
    public void goto_next_button_and_click_on_shipment() throws Throwable {

        try {
            foMultipleShipmentPage.nextButton().click();
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.shipmentButton().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto placement date and time and goto shipment again$")
    public void goto_placement_date_and_time_and_goto_shipment_again() throws Throwable {

        try {
            foMultipleShipmentPage.placementDateAndTime().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.shipmentButton2().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto placement and pass the value(.+), (.+), (.+)$")
    public void goto_placement_and_pass_the_value(String materialName, String UoM, String productQuantity) throws Throwable {

        try {
            foMultipleShipmentPage.placementDateAndTime2().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.materialName().sendKeys(materialName, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.DELETE);
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            foMultipleShipmentPage.uomButton().sendKeys(UoM, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.productQuantity().sendKeys(productQuantity);
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on Shipment and send the values and go to raise order(.+), (.+), (.+)$")
    public void Click_on_Shipment_and_send_the_values_and_go_to_raise_order(String materialName3, String UoM3, String productQuantity3) throws Throwable {

        try {
            foMultipleShipmentPage.shipmentButton3().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placementDateAndTime3().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButton3().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.materialName3().sendKeys(materialName3, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.DELETE);
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            foMultipleShipmentPage.uomButton3().sendKeys(UoM3, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.productQuantity3().sendKeys(productQuantity3);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.raiseOrder().click();
            Utils.waitForSeconds(driver, 45);
            String textValue = foMultipleShipmentPage.messageCreation().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeFtl = removeBracket.replace(")", "");
            System.out.println(orderCodeFtl);
            foMultipleShipmentPage.popUpOkButton().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Goto dispatch management button and goto inbound and pass the order code(.+)$")
    public void goto_dispatch_management_button_and_goto_inbound_and_pass_the_order_code(String orderCodeFo1) throws Throwable {

        try {
            foMultipleShipmentPage.dispatchMgtButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.inBoundButton().click();
            Utils.waitForSeconds(driver, 7);
            foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButton().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto gate in button and click on shipment code and place the order$")
    public void goto_gate_in_button_and_click_on_shipment_code_and_place_the_order() throws Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateInButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Send the values for fo multiple(.+), (.+), (.+)$")
    public void send_the_values_for_fo_multiple(String vehicleNumber, String driverName, String driverNumber) throws Throwable {

        try {

            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.vehicleNumber1().sendKeys("VP01AA" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.createVehicleFoMulti().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.sourceTypeFoMulti().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.createButtonFoMulti().click();
            Thread.sleep(5000);
            foMultipleShipmentPage.driverNameFoMulti().sendKeys(driverName);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.driverNumberFoMulti().sendKeys("969798" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.successOkButton().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Utils.waitForSeconds(driver, 3);


    }

    @And("^Goto dispatch management button and gate out button and click on dispatch(.+)$")
    public void goto_dispatch_management_button_and_gate_out_button_and_click_on_dispatch(String orderCodeFo1) throws Throwable {


        foMultipleShipmentPage.dispatchButton().click();
        Utils.waitForSeconds(driver, 15);
        foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.searchButton().click();
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.gateOutButton().click();
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.dispatchButton2().click();
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.checkBoxStartTrip().click();
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.dispatchButton3().click();
        Utils.waitForSeconds(driver, 3);
        foMultipleShipmentPage.closeButton().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Again goto inbound click on shipment code and place the order(.+)$")
    public void again_goto_inbound_click_on_shipment_code_and_place_the_order(String orderCodeFo1) throws Throwable {

        try {
            foMultipleShipmentPage.inBoundButton().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateInButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButton().click();
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.successOkButton().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Again goto dispatch go to gate out and goto on dispatch(.+)$")
    public void again_goto_dispatch_go_to_gate_out_and_goto_on_dispatch(String orderCodeFo1) throws Throwable {

        try {
            foMultipleShipmentPage.dispatchButton().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateOutButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxStartTrip().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton3().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.closeButton().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto inbound for final shipment and click on gate in and click on check box and place the order(.+)$")
    public void goto_inbound_for_final_shipment_and_click_on_gate_in_and_click_on_check_box_and_place_the_order(String orderCodeFo1) throws Throwable {

        try {
            foMultipleShipmentPage.inBoundButton().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateInButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.successOkButton().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch for final shipment and press the gate out button to dispatch(.+)$")
    public void goto_dispatch_for_final_shipment_and_press_the_gate_out_button_to_dispatch(String orderCodeFo1) throws Throwable {

        try {
            foMultipleShipmentPage.dispatchButton().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButton().sendKeys(orderCodeFo1, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCode().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateOutButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxStartTrip().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton3().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.closeButton().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto tracking management button click on vehicle tracking and click on start button and submit button and ok button$")
    public void goto_tracking_management_button_click_on_vehicle_tracking_and_click_on_start_button_and_submit_button_and_ok_button() throws Throwable {

        try {
            foMultipleShipmentPage.trackingManagement().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleTracking().click();
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.okButtonTracking().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.startButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.submitButton().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.tripSuccessOk().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Given("^Goto freight order tab and click on raise order button PTL$")
    public void goto_freight_order_tab_and_click_on_raise_order_button_PTL() throws Throwable {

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
        foMultipleShipmentPage = new FOMultipleShipmentPage(driver);
        foMultipleShipmentPage.freightOrderPtl().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Click on freight order and send the value for PTL(.+)$")
    public void click_on_freight_order_and_send_the_value_for_PTL(String freightType2) throws Throwable {

        try {
            foMultipleShipmentPage.freightTypeFoShipPtl().sendKeys(freightType2, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on lane button and send the value for ptl(.+), (.+)$")
    public void click_on_lane_button_and_send_the_value_for_ptl(String searchLane2, String mode) throws Throwable {

        try {
            foMultipleShipmentPage.SearchLanePtl().sendKeys(searchLane2);
            List<WebElement> opt = foMultipleShipmentPage.suggestLanePtl();
            for (WebElement au : opt) {
                String txt = au.getText();
                if (txt.equals("Noida1-amritsar1")) {
                    au.click();
                    Utils.waitForSeconds(driver, 3);
                    break;
                }
            }
            foMultipleShipmentPage.modePtl().sendKeys(mode, Keys.ARROW_DOWN, Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto ref id and click on transporter for ptl(.+), (.+)$")
    public void goto_ref_id_and_click_on_transporter_for_ptl(String referenceId2, String transporter2) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.referenceIdForShipPtl().sendKeys(referenceId2 + Utils.RandomValue());
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.transporterNameFoShipPtl().sendKeys(transporter2);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on lane price and pass the value for ptl(.+)$")
    public void click_on_lane_price_and_pass_the_value_for_ptl(String lanePrice2) throws Throwable {
        try {
            foMultipleShipmentPage.lanePriceForShipmentPtl().sendKeys(lanePrice2);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on next button and shipment button for ptl$")
    public void click_on_next_button_and_shipment_button_for_ptl() throws Throwable {

        try {
            foMultipleShipmentPage.nextButtonPtl().click();
            Utils.waitForSeconds(driver, 25);
            foMultipleShipmentPage.shipmentButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on placement date and time and click on weight(.+)$")
    public void click_on_placement_date_and_time_and_click_on_weight(String weight) throws Throwable {

        try {
            foMultipleShipmentPage.placementDateAndTimePtl().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.weightForShipment1().sendKeys(weight);
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.shipmentButton2ptl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto shipment and date and time and pass the value(.+)$")
    public void goto_shipment_and_date_and_time_and_pass_the_value(String weight2) throws Throwable {

        try {
            foMultipleShipmentPage.placementDateAndTime2ptl().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButton2ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.weightForShipment2().sendKeys(weight2);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on material name for multiple shipment(.+), (.+), (.+)$")
    public void click_on_material_name_for_multiple_shipment(String materialNamePtl, String UoMPtl, String productQuantityPtl) throws Throwable {

        try {
            foMultipleShipmentPage.materialNamePtl().sendKeys(materialNamePtl, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.DELETE);
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            foMultipleShipmentPage.uomButtonPtl().sendKeys(UoMPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.productQuantityPtl().sendKeys(productQuantityPtl);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    @And("^Goto shipment and pass the values(.+)$")
    public void goto_shipment_and_pass_the_values(String weight3) throws Throwable {

        try {
            foMultipleShipmentPage.shipmentButton3().click();
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.placementDateAndTime3Ptl().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
                PM.click();
            } else {
                String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
                int i = Integer.parseInt(text);
                WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
                Actions act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            foMultipleShipmentPage.dateAndTimeOkButton3Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.weightForShipment3().sendKeys(weight3);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^click on raise order for ptl and pass the values(.+), (.+), (.+)$")
    public void click_on_raise_order_for_ptl_and_pass_the_values(String materialNamePtl2, String UoMPtl2, String productQuantityPtl2) throws Throwable {

        try {
            foMultipleShipmentPage.materialName3Ptl().sendKeys(materialNamePtl2, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.LEFT, Keys.DELETE);
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            foMultipleShipmentPage.uomButton3Ptl().sendKeys(UoMPtl2, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.productQuantity3().sendKeys(productQuantityPtl2);
            Utils.waitForSeconds(driver, 1);
            foMultipleShipmentPage.raiseOrderPtl().click();
            Utils.waitForSeconds(driver, 40);
            String textValue = foMultipleShipmentPage.messageCreationPtl().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodePtl = removeBracket.replace(")", "");
            System.out.println(orderCodePtl);
            foMultipleShipmentPage.popUpOkButtonPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch button and click on inbound button and pass the order code(.+)$")
    public void goto_dispatch_button_and_click_on_inbound_button_and_pass_the_order_code(String orderCodeFoPtl) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchMgtButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.inBoundButtonPtl().click();
            Utils.waitForSeconds(driver, 7);
            foMultipleShipmentPage.filterButtonPtl().sendKeys(orderCodeFoPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCodePtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButtonPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on gate in button and goto shipment code and place the order for ptl$")
    public void click_on_gate_in_button_and_goto_shipment_code_and_place_the_order_for_ptl() throws Throwable {

        try {
            foMultipleShipmentPage.gateInButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1Ptl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Pass the value for vehicle number for ptl(.+), (.+), (.+)$")
    public void pass_the_value_for_vehicle_number_for_ptl(String vehicleNumberPtl, String driverNamePtl, String driverNumberPtl) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.vehicleNumber1().sendKeys("PR02BB" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.createVehicleFoMulti().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleTypeFoMulti().sendKeys("Minitruck028283" , Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.sourceTypeFoMulti().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.createButtonFoMulti().click();
            Thread.sleep(5000);
            foMultipleShipmentPage.driverNameFoMulti().sendKeys(driverNamePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.driverNumberFoMulti().sendKeys("979899" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.placeOrderButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.successOkButtonPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on dispatch button and gate out button and click on dispatch for ptl(.+)$")
    public void click_on_dispatch_button_and_gate_out_button_and_click_on_dispatch_for_ptl(String orderCodeFoPtl) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.dispatchButtonPtl().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButtonPtl().sendKeys(orderCodeFoPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCodePtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateOutButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxStartTripPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton3Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.closeButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto inbound click on shipment code and place the order for ptl(.+), (.+), (.+), (.+)$")
    public void goto_inbound_click_on_shipment_code_and_place_the_order_for_ptl(String orderCodeFoPtl, String vehicleNumberPtl2, String driverNamePtl2, String driverNumberPtl2) throws Throwable {

        try {
            foMultipleShipmentPage.inBoundButtonPtl().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButtonPtl().sendKeys(orderCodeFoPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCodePtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateInButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleNumber1().sendKeys("VP02BB" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.createVehicleFoMulti().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleTypeFoMulti().sendKeys("tanker440", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.sourceTypeFoMulti().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.createButtonFoMulti().click();
            Thread.sleep(5000);
            foMultipleShipmentPage.driverNameFoMulti().sendKeys(driverNamePtl2);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.driverNumberFoMulti().sendKeys("989900" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButtonPtl().click();
            Utils.waitForSeconds(driver, 5);
            foMultipleShipmentPage.successOkButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on dispatch button and go to gate out and goto on dispatch for ptl(.+)$")
    public void click_on_dispatch_button_and_go_to_gate_out_and_goto_on_dispatch_for_ptl(String orderCodeFoPtl) throws Throwable {

        try {
            foMultipleShipmentPage.dispatchButtonPtl().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButtonPtl().sendKeys(orderCodeFoPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCodePtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateOutButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxStartTripPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton3Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.closeButtonPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on inbound for final shipment and click on gate in and click on check box and place the order for ptl(.+), (.+), (.+), (.+)$")
    public void click_on_inbound_for_final_shipment_and_click_on_gate_in_and_click_on_check_box_and_place_the_order_for_ptl(String orderCodeFoPtl, String vehicleNumberPtl3, String driverNamePtl3, String driverNumberPtl3) throws Throwable {

        try {
            foMultipleShipmentPage.inBoundButtonPtl().click();
            Utils.waitForSeconds(driver, 10);
            foMultipleShipmentPage.filterButtonPtl().sendKeys(orderCodeFoPtl, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.searchOrderCodePtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateInButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxForShipment1Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton1Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleNumber1().sendKeys("AS02AA" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            foMultipleShipmentPage.createVehicleFoMulti().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleTypeFoMulti().sendKeys("tanker440", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.sourceTypeFoMulti().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.createButtonFoMulti().click();
            Thread.sleep(5000);
            foMultipleShipmentPage.driverNameFoMulti().sendKeys(driverNamePtl3);
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.driverNumberFoMulti().sendKeys("912345" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.placeOrderButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.proceedButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.successOkButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch for final shipment and click on gate out tab to dispatch for ptl$")
    public void goto_dispatch_for_final_shipment_and_click_on_gate_out_tab_to_dispatch_for_ptl() throws Throwable {

        try {
            foMultipleShipmentPage.dispatchButton3Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.gateOutButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.dispatchButton2Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.checkBoxStartTripPtl().click();
            foMultipleShipmentPage.dispatchButton3Ptl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.closeButtonPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Finally click on tracking management button and goto vehicle tracking and click on start button and submit button$")
    public void finally_click_on_tracking_management_button_and_goto_vehicle_tracking_and_click_on_start_button_and_submit_button() throws Throwable {

        try {
            foMultipleShipmentPage.trackingManagementPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.vehicleTrackingPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.okButtonTracking().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.startButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.submitButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.tripSuccessOkPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.okButtonTracking().click();
            Utils.waitForSeconds(driver, 3);
            /*foMultipleShipmentPage.startButtonPtl2().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.submitButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.tripSuccessOkPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.okButtonTracking().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.startButtonPtl3().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.submitButtonPtl().click();
            Utils.waitForSeconds(driver, 3);
            foMultipleShipmentPage.tripSuccessOkPtl().click();
            Utils.waitForSeconds(driver, 3);*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}