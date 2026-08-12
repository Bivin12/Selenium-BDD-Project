package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FreightOrderNewPage;
import pageObjects.HamaltonMilkRunPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class HamaltonMilkRunStepDef extends base {

    HamaltonMilkRunPage hamaltonMilkRunPage;
    FreightOrderNewPage freightOrderNewPage;
    public static String orderCodeFtl;

    /* Hamalton milk run FTL */

    public HamaltonMilkRunStepDef() {
        hamaltonMilkRunPage = new HamaltonMilkRunPage(driver);
    }

    @Given("^Click on the freight Order open icon for hamalton milk run$")
    public void click_on_the_freight_Order_open_icon_for_hamalton_milk_run() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userNineProd, Constant.passNineProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        hamaltonMilkRunPage = new HamaltonMilkRunPage(driver);
        freightOrderNewPage = new FreightOrderNewPage(driver);
        hamaltonMilkRunPage.freightOrderTab().click();
    }

    @And("^Verify the values of FTL for hamalton milk run (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void verify_the_values_of_FTL_for_hamalton_milk_run(String freightType, String searchLane, String vehicleType, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            hamaltonMilkRunPage.freightTypeFO().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchLaneTypeFO().sendKeys(searchLane);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterSuggestLaneFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterReferenceIdFO().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterTransporterNameFO().sendKeys(transporter);
            Utils.waitForSeconds(driver, 3);
            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            } else {
                freightOrderNewPage.transporterSuggesFO().click();
                Utils.waitForSeconds(driver, 2);
            }
            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.xpath("//*[text()='Select Vehicle Type']")).click();
                Utils.waitForSeconds(driver, 1);
                driver.findElement(By.xpath("//*[text()='LargeTruck5217']")).click();
                Utils.waitForSeconds(driver, 1);
            } else {
                hamaltonMilkRunPage.vehicleTypeFO().sendKeys(vehicleType, Keys.TAB, Keys.TAB);
                Utils.waitForSeconds(driver, 1);
            }
            hamaltonMilkRunPage.enterLanePriceFO().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.remarksFO().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on Next Button add shipment again click on next button add another shipment then raise order$")
    public void click_on_Next_Button_add_shipment_again_click_on_next_button_add_another_shipment_then_raise_order() throws Throwable {


        try {
            hamaltonMilkRunPage.nextBtnFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentBtnForFO().click();
            hamaltonMilkRunPage.placementDateTimeForFo().click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//button[@class='btn btn-orange mr-3']")).click();
            driver.findElement(By.cssSelector("div[class*='dropdown-indicator']")).click();
            driver.findElement(By.xpath("//div[text()='Allahabad Civilline']")).click();
            driver.findElement(By.xpath("(//input[@placeholder='Enter Placement Date'])[2]")).click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM1 = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM1 = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM1.getAttribute("class").contains("toolbarBtnSelected")) {
                PM1.click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
            hamaltonMilkRunPage.raiseOrderFo().click();
            Utils.waitForSeconds(driver, 35);
            String textValue = hamaltonMilkRunPage.successBoxFo().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeFtl = removeBracket.replace(")", "");
            System.out.println(orderCodeFtl);
            hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on displace mgnt and inbound for hamalton milk run (.+)$")
    public void click_on_displace_mgnt_and_inbound_for_hamalton_milk_run(String orderCodeEx1) throws Throwable {

        try {
            hamaltonMilkRunPage.filterAfterRaiseOrderFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.orderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.filterOkAfterOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.displaceMgtFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.inboundOpnFo().click();
            Utils.waitForSeconds(driver, 2);
            if (driver.getCurrentUrl().contains("tech")) {
                hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
                Utils.waitForSeconds(driver, 4);
            } else {
                Utils.waitForSeconds(driver, 4);
            }
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on gate in and place order of the hamalton milk run (.+), (.+), (.+)$")
    public void click_on_gate_in_and_place_order_of_the_hamalton_milk_run(String vehicleNo, String driverName, String driverNo) throws Throwable {

        try {
            hamaltonMilkRunPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.placeOrderBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentVehicleNoFo().sendKeys("PP-1111");
            hamaltonMilkRunPage.shipmentVehicleNoSuggestionFo().click();
            hamaltonMilkRunPage.shipmntDriverNameFo().sendKeys(driverName);
            hamaltonMilkRunPage.shipmntDriverNoFo().sendKeys(driverNo);
            Thread.sleep(1000);
            driver.findElements(By.cssSelector(".btn.btn-blue")).get(1).click();
            Thread.sleep(1000);
            hamaltonMilkRunPage.vehicleTrackProcessFo().click();
            Utils.waitForSeconds(driver, 7);
            hamaltonMilkRunPage.orderPlacementOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch btn then gate out and provide details of reference id for hamalton milk run (.+)$")
    public void goto_dispatch_btn_then_gate_out_and_provide_details_of_reference_id_for_hamalton_milk_run(String orderCodeEx2) throws Throwable {

        try {
            hamaltonMilkRunPage.dispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo2().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo2().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipGateOutBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipDispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipStartTripFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.finalDispatchOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.finalDispatchOkPopUpBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Verify dispatch is created successfully for freight order then create one more gate in and gate out for another shipment (.+), (.+), (.+), (.+), (.+)$")
    public void verify_dispatch_is_created_successfully_for_freight_order_then_create_one_more_gate_in_and_gate_out_for_another_shipment(String orderCodeEx3, String vehicleNo, String driverName, String driverNo, String orderCodeEx4) throws Throwable {


        try {
            hamaltonMilkRunPage.inboundOpnFo().click();
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.searchBtnOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 3);
            driver.findElements(By.cssSelector(".btn.btn-blue")).get(0).click();
            Thread.sleep(1000);
            driver.findElements(By.cssSelector(".btn.btn-blue")).get(1).click();
            Thread.sleep(3000);
            hamaltonMilkRunPage.vehicleTrackProcessFo().click();
            Utils.waitForSeconds(driver, 7);
            hamaltonMilkRunPage.orderPlacementOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.dispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo2().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo2().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipGateOutBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipDispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipStartTripFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.finalDispatchOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.finalDispatchOkPopUpBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto action report vehicle then mark delivered and complete the hamalton milk run flow$")
    public void goto_action_report_vehicle_then_mark_delivered_and_complete_the_hamalton_milk_run_flow() throws Throwable {

        try {
            hamaltonMilkRunPage.freightOrderstabFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.ordersListTabFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.filterForFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.applyFilterOrderCodeFo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.detailsClickBtnFo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.actionIndentBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[text()='Report Vehicle']/ancestor::li)[1]")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.actionAgainClickFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[text()='Mark Delivered']/ancestor::li)[1]")).click();
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[@class='MuiButton-label'])[3]")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("(//span[text()='Report Vehicle']/ancestor::li)[1]")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[@class='MuiButton-label'])[3]")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("(//span[text()='Mark Delivered']/ancestor::li)[1]")).click();
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.reportSuccessfullyOkBtn2Fo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.backBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /* Hamaltan milk run PTL */

    String orderCodePtl;

    @Given("^Click on the freight Order open icon for hamalton milkrun in ptl$")
    public void click_on_the_freight_Order_open_icon_for_hamalton_milkrun_in_ptl() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSevenProd, Constant.passSevenProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        hamaltonMilkRunPage = new HamaltonMilkRunPage(driver);
        hamaltonMilkRunPage.freightOrderTab().click();
    }

    @And("^Verify the values for hamalton milkrun in ptl (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void verify_the_values_for_hamalton_milkrun_in_ptl(String freightType, String searchLane, String modeOfTransportation, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            hamaltonMilkRunPage.freightTypeFO().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchLaneTypeFO().sendKeys(searchLane);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterSuggestLaneFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.modeOfTransportFoPtl().sendKeys(modeOfTransportation, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.enterReferenceIdFO().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterTransporterNameFO().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.transporterSuggesFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterLanePriceFO().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 4);
            hamaltonMilkRunPage.remarksFO().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on Next Button add shipment again click on next button add another shipment then raise order in ptl$")
    public void click_on_Next_Button_add_shipment_again_click_on_next_button_add_another_shipment_then_raise_order_in_ptl() throws Throwable {


        try {
            hamaltonMilkRunPage.nextBtnFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentBtnForFO().click();
            hamaltonMilkRunPage.placementDateTimeForFo().click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//input[@placeholder='Enter Weight']")).sendKeys("500");
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//button[@class='btn btn-orange mr-3']")).click();
            driver.findElement(By.cssSelector("div[class*='dropdown-indicator']")).click();
            driver.findElement(By.xpath("//div[text()='Allahabad Civilline']")).click();
            driver.findElement(By.xpath("(//input[@placeholder='Enter Placement Date'])[2]")).click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM1 = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM1 = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM1.getAttribute("class").contains("toolbarBtnSelected")) {
                PM1.click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
            driver.findElement(By.xpath("(//input[@placeholder='Enter Weight'])[2]")).sendKeys("500");
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.raiseOrderFo().click();
            Utils.waitForSeconds(driver, 35);
            String textValue = hamaltonMilkRunPage.successBoxFo().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeFtl = removeBracket.replace(")", "");
            System.out.println(orderCodeFtl);
            hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on displace and inbound for hamalton milk run in ptl (.+)$")
    public void click_on_displace_and_inbound_for_hamalton_milk_run_in_ptl(String orderCodeEx1) throws Throwable {

        try {
            hamaltonMilkRunPage.filterAfterRaiseOrderFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.orderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.filterOkAfterOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.displaceMgtFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.inboundOpnFo().click();
            Utils.waitForSeconds(driver, 3);
            if (driver.getCurrentUrl().contains("tech")) {
                hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
                Utils.waitForSeconds(driver, 4);
            } else {
                Utils.waitForSeconds(driver, 4);
            }
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on gatein and place order of the hamalton milk run in ptl (.+), (.+), (.+)$")
    public void click_on_gatein_and_place_order_of_the_hamalton_milk_run_in_ptl(String vehicleNo, String driverName, String driverNo) throws Throwable {


        try {
            hamaltonMilkRunPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.placeOrderBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentVehicleNoFo().sendKeys(vehicleNo);
            hamaltonMilkRunPage.shipmentVehicleNoSuggestionFo().click();
            hamaltonMilkRunPage.shipmntDriverNameFo().sendKeys(driverName);
            hamaltonMilkRunPage.shipmntDriverNoFo().sendKeys(driverNo);
            hamaltonMilkRunPage.shipPlaceOrderedFo().get(1).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.vehicleTrackProcessFo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.orderPlacementOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch then gate out and provide details of reference id for hamalton milk run (.+)$")
    public void goto_dispatch_then_gate_out_and_provide_details_of_reference_id_for_hamalton_milk_run(String orderCodeEx2) throws Throwable {

        try {
            hamaltonMilkRunPage.dispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo2().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo2().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipGateOutBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipDispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipStartTripFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.finalDispatchOkBtnFo().click();
            Utils.waitForSeconds(driver, 5);
            hamaltonMilkRunPage.finalDispatchOkPopUpBtnFo().click();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Verify dispatch is created successfully for freight order then create onemore gate in and gate out for another shipment (.+), (.+), (.+), (.+), (.+)$")
    public void verify_dispatch_is_create_successfully_for_freight_order_then_create_onemore_gate_in_and_gate_out_for_another_shipment(String orderCodeEx3, String vehicleNo1, String driverName1, String driverNo1, String orderCodeEx4) throws Throwable {

        try {
            hamaltonMilkRunPage.inboundOpnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.placeOrderBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentVehicleNoFo().sendKeys(vehicleNo1);
            hamaltonMilkRunPage.shipmentVehicleNoSuggestionFo().click();
            hamaltonMilkRunPage.shipmntDriverNameFo().sendKeys(driverName1);
            hamaltonMilkRunPage.shipmntDriverNoFo().sendKeys(driverNo1);
            hamaltonMilkRunPage.shipPlaceOrderedFo().get(1).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.vehicleTrackProcessFo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.orderPlacementOkBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.dispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchOrderCodeFo2().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchBtnOrderCodeFo2().click();
            hamaltonMilkRunPage.shipGateOutBtnFo().click();
            hamaltonMilkRunPage.shipDispatchBtnFo().click();
            hamaltonMilkRunPage.shipStartTripFo().click();
            hamaltonMilkRunPage.finalDispatchOkBtnFo().click();
            hamaltonMilkRunPage.finalDispatchOkPopUpBtnFo().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto action report vehicle then mark delivered and complete the hamalton milk run flow in ptl$")
    public void goto_action_report_vehicle_then_mark_delivered_and_complete_the_hamalton_milk_run_flow_in_ptl() throws Throwable {


        try {
            hamaltonMilkRunPage.freightOrderstabFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.ordersListTabFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.filterForFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.applyFilterOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.detailsClickBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.actionIndentBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[text()='Report Vehicle']/ancestor::li)[1]")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.actionAgainClickFo().click();
            Utils.waitForSeconds(driver, 4);
            driver.findElement(By.xpath("(//span[text()='Mark Delivered']/ancestor::li)[1]")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//span[@class='MuiButton-label'])[3]")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("(//span[text()='Report Vehicle']/ancestor::li)[1]")).click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.reportSuccessfullyOkFo().click();
            driver.findElement(By.xpath("(//span[@class='MuiButton-label'])[3]")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("(//span[text()='Mark Delivered']/ancestor::li)[1]")).click();
            hamaltonMilkRunPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 4);
            hamaltonMilkRunPage.reportSuccessfullyOkBtn2Fo().click();
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.backBtnFo().click();
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /* LR Duplication check for different consignee */

    @Given("^Click on the freight Order open icon for lr duplication$")
    public void click_on_the_freight_Order_open_icon_for_lr_duplication() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userNineProd, Constant.passNineProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        hamaltonMilkRunPage = new HamaltonMilkRunPage(driver);
        freightOrderNewPage = new FreightOrderNewPage(driver);
        hamaltonMilkRunPage.freightOrderTab().click();
    }

    @And("^Verify the values for lr duplication$")
    public void verify_the_values_for_lr_duplication() throws Throwable {

        try {
            hamaltonMilkRunPage.freightTypeFO().sendKeys("FTL", Keys.ARROW_DOWN,Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.searchLaneTypeFO().sendKeys("Noida1-amritsar1");
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterSuggestLaneFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterReferenceIdFO().sendKeys("test123");
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterTransporterNameFO().sendKeys("Priyanka test Transporter");
            Utils.waitForSeconds(driver, 3);
            freightOrderNewPage.transporterSuggesFO().click();
            Utils.waitForSeconds(driver, 2);
            hamaltonMilkRunPage.vehicleTypeFO().sendKeys("Tanker", Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.enterLanePriceFO().sendKeys("1000");
            Utils.waitForSeconds(driver, 3);
            hamaltonMilkRunPage.remarksFO().sendKeys("test");
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on next button add two shipments with same LR number$")
    public void click_on_next_button_add_two_shipments_with_same_LR_number() throws Throwable {


        try {
            hamaltonMilkRunPage.nextBtnFO().click();
            Utils.waitForSeconds(driver, 1);
            hamaltonMilkRunPage.shipmentBtnForFO().click();
            hamaltonMilkRunPage.placementDateTimeForFo().click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("(//input[@placeholder='Enter Placement Date'])[2]")).click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
            WebElement AM1 = driver.findElement(By.xpath("//h6[.='AM']"));
            WebElement PM1 = driver.findElement(By.xpath("//h6[.='PM']"));
            if (AM1.getAttribute("class").contains("toolbarBtnSelected")) {
                PM1.click();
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
            hamaltonMilkRunPage.calDateTimeOkFo().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Create order and get the error message$")
    public void create_order_and_get_the_error_message() throws Throwable {

        hamaltonMilkRunPage.lrNo().sendKeys("AA12341234WERA");
        hamaltonMilkRunPage.shipmentBtn().click();
        hamaltonMilkRunPage.consignee().clear();
        Utils.waitForSeconds(driver, 1);
        hamaltonMilkRunPage.consignee().sendKeys("chetan");
        Utils.waitForSeconds(driver, 1);
        hamaltonMilkRunPage.enterSuggestLaneFO().click();
        Utils.waitForSeconds(driver, 1);
        hamaltonMilkRunPage.placementDt2().click();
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
        hamaltonMilkRunPage.calDateTimeOkFo().click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("(//input[@placeholder='Enter Placement Date'])[2]")).click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM1 = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM1 = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM1.getAttribute("class").contains("toolbarBtnSelected")) {
            PM1.click();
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
        hamaltonMilkRunPage.calDateTimeOkFo().click();
        hamaltonMilkRunPage.lrNo2().sendKeys("AA12341234WERA");
        hamaltonMilkRunPage.raiseOrderFo().click();
        Thread.sleep(35000);
        hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
    }

    @And("^Now change the previous LR no$")
    public void now_change_the_previous_LR_no() throws Throwable {

        Utils.waitForSeconds(driver, 1);
        hamaltonMilkRunPage.lrNo2().clear();
        hamaltonMilkRunPage.lrNo2().sendKeys("AA12341234WE");
    }

    @And("^Create one more shipment with same LR no of first LR and create FO$")
    public void create_one_more_shipment_with_same_LR_no_of_first_LR_and_create_FO() throws Throwable {

        hamaltonMilkRunPage.shipmentBtn().click();
        Utils.waitForSeconds(driver, 1);
        hamaltonMilkRunPage.placementDt3().click();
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
        hamaltonMilkRunPage.calDateTimeOkFo().click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("(//input[@placeholder='Enter Placement Date'])[2]")).click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM1 = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM1 = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM1.getAttribute("class").contains("toolbarBtnSelected")) {
            PM1.click();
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
        hamaltonMilkRunPage.calDateTimeOkFo().click();
        hamaltonMilkRunPage.lrNo3().sendKeys("AA12341234WERA");
        hamaltonMilkRunPage.raiseOrderFo().click();
        Thread.sleep(40000);
        hamaltonMilkRunPage.okBtnForFoRaiseOrder().click();
    }
}