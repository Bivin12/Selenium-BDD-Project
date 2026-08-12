package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FreightOrderNewPage;
import pageObjects.TMSYMSDiversionPage;
import pageObjects.TmsIntegrationPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

import java.util.Calendar;

public class FrightOrderStep extends base {
    FreightOrderNewPage freightOrderNewPage;
    public static String orderCodeFtl;

    TMSYMSDiversionPage TmsDiversionPage;

    /* Frieght order FTL */

    public FrightOrderStep() {
        freightOrderNewPage = new FreightOrderNewPage(driver);
    }

    @Given("^Click on the freight Order open icon$")
    public void click_on_the_freight_Order_open_icon() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if(base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSixProd, Constant.passSixProd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        freightOrderNewPage = new FreightOrderNewPage(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        freightOrderNewPage.freightOrderTab().click();
    }

    @And("^Pass the values of FTL (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void pass_the_values_of_FTL(String freightType, String searchLane, String vehicleType, String
            referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            freightOrderNewPage.freightTypeFO().click();
            freightOrderNewPage.freightTypeFTL().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchLaneTypeFO().sendKeys(searchLane);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterSuggestLaneFO().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterReferenceIdFO().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterTransporterNameFO().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            } else {
                freightOrderNewPage.transporterSuggesFO().click();
                Utils.waitForSeconds(driver, 2);
            }
            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.xpath("//*[text()='Select Vehicle Type']")).click();
                Utils.waitForSeconds(driver, 1);
                driver.findElement(By.xpath("//*[text()='Tanker']")).click();
                Utils.waitForSeconds(driver, 1);
            } else {
                freightOrderNewPage.vehicleTypeFO().sendKeys(vehicleType, Keys.TAB, Keys.TAB);
                Utils.waitForSeconds(driver, 2);
            }
            freightOrderNewPage.enterLanePriceFO().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 4);
            freightOrderNewPage.remarksFO().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on Next Button, add shipment$")
    public void click_on_Next_Button_add_shipment() throws Throwable {


        try {
            freightOrderNewPage.nextBtnFO().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.shipmentBtnForFO().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Choose placementDateTime and raise order for freight order$")
    public void choose_placementDateTime_and_raise_order_for_freight_order() throws Throwable {

        try {
            freightOrderNewPage.placementDateTimeForFo().click();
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
            freightOrderNewPage.calDateTimeOkFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.raiseOrderFo().click();
            Utils.waitForSeconds(driver, 40);
            String textValue = freightOrderNewPage.successBoxFo().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeFtl = removeBracket.replace(")", "");
            System.out.println(orderCodeFtl);
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            Utils.waitForSeconds(driver, 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Go to displace management and inbound for freight order (.+)$")
    public void Go_to_displace_management_and_inbound_for_freight_order(String orderCodeEx) throws Throwable {

        try {
            freightOrderNewPage.filterAfterRaiseOrderFo().click();
            freightOrderNewPage.orderCodeFo().sendKeys(orderCodeFtl);
            freightOrderNewPage.filterOkAfterOrderCodeFo().click();
            freightOrderNewPage.displaceMgtFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.inboundOpnFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.selectOrderCodeFo().sendKeys(orderCodeEx,Keys.ARROW_DOWN,Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchBtnOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on gate in and place order of the freight order (.+), (.+), (.+)$")
    public void click_on_gate_in_and_place_order_of_the_freight_order(String vehicleNo, String driverName, String
            driverNo) throws Throwable {

        try {
            freightOrderNewPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.placeOrderBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.vehicleNumber().sendKeys("RR00RR" + Utils.Random());
            Thread.sleep(3000);
            driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
            freightOrderNewPage.sourceType().click();
            Thread.sleep(2000);
            freightOrderNewPage.chooseSourceType().click();
            Thread.sleep(3000);
            freightOrderNewPage.selectAssets().click();
            freightOrderNewPage.chooseAssets().click();
            Thread.sleep(3000);
            freightOrderNewPage.blueBtns().get(2).click();
            Thread.sleep(3000);
            freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
            freightOrderNewPage.driverNumber().sendKeys("9898002" + Utils.Random());
            Thread.sleep(5000);
            freightOrderNewPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            freightOrderNewPage.blueBtns().get(2).click();
            Thread.sleep(8000);
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Go to dispatch btn then gate out and provide details of reference id for freight order (.+)$")
    public void go_to_dispatch_btn_then_gate_out_and_provide_details_of_reference_id_for_freight_order(String
                                                                                                               orderCodeEx2) throws Throwable {

        try {
            freightOrderNewPage.dispatchBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.selectOrderCodeFo2().sendKeys(orderCodeEx2, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchOrderCodeFo2().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchBtnOrderCodeFo2().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.shipGateOutBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipDispatchBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipStartTripFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Check dispatch is created successfully for freight order$")
    public void check_dispatch_is_created_successfully_for_freight_order() throws Throwable {

        freightOrderNewPage.finalDispatchOkBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.finalDispatchOkPopUpBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.freightOrderstabFo().click();
        Utils.waitForSeconds(driver, 1);
    }

    @And("^Again click on freight order page then view the dispatch details for freight order$")
    public void again_click_on_freight_order_page_then_view_the_dispatch_details_for_freight_order() throws
            Throwable {

        try {
            freightOrderNewPage.ordersListTabFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.filterForFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.applyFilterOrderCodeFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.detailsClickBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Go to action report vehicle then mark delivered for freight order$")
    public void go_to_action_report_vehicle_then_mark_delivered_for_freight_order() throws Throwable {


        try {
            freightOrderNewPage.actionIndentBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportVehiBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.submitBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportSuccessfullyOkFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.actionAgainClickFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.markDeliveredBtnFo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Then("^Freight Order page is successfully created$")
    public void freight_Order_page_is_successfully_created() throws Throwable {

        try {
            freightOrderNewPage.submitBtn2Fo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportSuccessfullyOkBtn2Fo().click();
            Utils.waitForSeconds(driver, 5);
            freightOrderNewPage.backBtnFo().click();
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* Frieght order PTL */

    String orderCodePtl;

    @Given("^Click on the freight Order open icon for ptl$")
    public void click_on_the_freight_Order_open_icon_for_ptl() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if(base.env.equals("live")) {
                browser("firefox", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userNineProd, Constant.passNineProd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        freightOrderNewPage = new FreightOrderNewPage(driver);
        Utils.waitForSeconds(driver, 3);
        freightOrderNewPage.freightOrderTabPtl().click();
    }

    @And("^Apply the values of PTL (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void apply_the_values_of_PTL(String freightType, String searchLane, String modeOfTransportation, String
            referenceId,String transporter, String lanePrice, String remark) throws Throwable {

        try {
            freightOrderNewPage.freightTypeFOPtl().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchLaneTypeFOPtl().sendKeys(searchLane);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterSuggestLaneFOPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.modeOfTransportFoPtl().sendKeys(modeOfTransportation, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.enterReferenceIdFOPtl().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterTransporterNameFOPtl().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.transporterSuggesFOPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.enterLanePriceFOPtl().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 5);
            freightOrderNewPage.remarksFOPtl().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on Next Button, add shipment for freight order ptl$")
    public void click_on_Next_Button_add_shipment_for_freight_order_ptl() throws Throwable {

        try {
            freightOrderNewPage.nextBtnFOPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.shipmentBtnForFOPtl().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Select placement date and raise order for freight order ptl (.+)$")
    public void select_placement_date_and_raise_order_for_freight_order_ptl(String weight) throws Throwable {

        try {
            freightOrderNewPage.placementDateTimeForFoPtl().click();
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
            freightOrderNewPage.calDateTimeOkFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.weightForPtl().sendKeys(weight);
            freightOrderNewPage.raiseOrderFoPtl().click();
            Utils.waitForSeconds(driver, 35);
            String textValue2 = freightOrderNewPage.successBoxFoPtl().getText();
            String codeWithBrackets2 = textValue2.split(" ")[2];
            String removeBracket2 = codeWithBrackets2.replace("(", "");
            orderCodePtl = removeBracket2.replace(")", "");
            System.out.println(orderCodePtl);
            freightOrderNewPage.okBtnForFoRaiseOrderPtl().click();
            Utils.waitForSeconds(driver, 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Select on displace management and inbound for freight order part truck (.+)$")
    public void select_on_displace_management_and_inbound_for_freight_order_part_truck(String orderCodeEx1) throws
            Throwable {


        try {
            Thread.sleep(3000);
            freightOrderNewPage.filterAfterRaiseOrderFoPtl().click();
            freightOrderNewPage.orderCodeFoPtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.filterOkAfterOrderCodeFoPtl().click();
            freightOrderNewPage.displaceMgtFoPtl().click();
            freightOrderNewPage.inboundOpnFoPtl().click();
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            freightOrderNewPage.searchOrderCodeFoPtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchBtnOrderCodeFoPtl().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Go to gate in and place order of the freight order part truck (.+)$")
    public void go_to_gate_in_and_place_order_of_the_freight_order_part_truck(String vehiType) throws Throwable {


        try {
            Thread.sleep(3000);
            freightOrderNewPage.gateInBtnFo().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipmentCodeSelectionFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.placeOrderBtnFo().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.vehicleNumber().sendKeys("RR00RR" + Utils.Random());
            Thread.sleep(2000);
            driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
            Thread.sleep(2000);
            freightOrderNewPage.sourceType().click();
            freightOrderNewPage.chooseSourceType().click();
            driver.findElement(By.xpath("//div[text()='Select Vehicle Type']/following-sibling::div/div/input")).sendKeys(vehiType,Keys.ARROW_DOWN,Keys.ENTER);
            Thread.sleep(3000);
            freightOrderNewPage.selectAssets().click();
            freightOrderNewPage.chooseAssets().click();
            Thread.sleep(3000);
            freightOrderNewPage.blueBtns().get(2).click();
            Thread.sleep(3000);
            freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
            freightOrderNewPage.driverNumber().sendKeys("989800" + Utils.Random());
            Thread.sleep(5000);
            freightOrderNewPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            freightOrderNewPage.blueBtns().get(2).click();
            Thread.sleep(8000);
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Go to dispatch button then gate out and provide details of reference id for freight order ptl (.+)$")
    public void go_to_dispatch_button_then_gate_out_and_provide_details_of_reference_id_for_freight_order_ptl
            (String orderCodeEx2) throws Throwable {

        try {
            Thread.sleep(3000);
            freightOrderNewPage.dispatchBtnFoPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.selectOrderCodeFo2Ptl().sendKeys(orderCodeEx2, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchOrderCodeFo2Ptl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.searchBtnOrderCodeFo2Ptl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.shipGateOutBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipDispatchBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.shipStartTripFoPtl().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Check dispatch is created successfully for freight order ptl$")
    public void check_dispatch_is_created_successfully_for_freight_order_ptl() throws Throwable {

        try {
            freightOrderNewPage.finalDispatchOkBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.finalDispatchOkPopUpBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.freightOrderTabFoPtl().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Again click on freight order page then view the dispatch details for freight order ptl$")
    public void again_click_on_freight_order_page_then_view_the_dispatch_details_for_freight_order_ptl() throws
            Throwable {

        try {
            Thread.sleep(3000);
            freightOrderNewPage.ordersListTabFoPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.filterForFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.filterEnterOrderCodeFoPtl().sendKeys(orderCodePtl);
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.applyFilterOrderCodeFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.detailsClickBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Go to action report vehicle then mark delivered for freight order in ptl$")
    public void go_to_action_report_vehicle_then_mark_delivered_for_freight_order_in_ptl() throws Throwable {


        try {
            freightOrderNewPage.actionIndentBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportVehiBtnFoPtl().click();
            Utils.waitForSeconds(driver, 1);
            freightOrderNewPage.submitBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportSuccessfullyOkFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.actionAgainClickFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.markDeliveredBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Then("^Freight Order for ptl page is successfully created$")
    public void freight_Order_for_ptl_page_is_successfully_created() throws Throwable {


        try {
            freightOrderNewPage.submitBtn2FoPtl().click();
            Utils.waitForSeconds(driver, 2);
            freightOrderNewPage.reportSuccessfullyOkBtn2FoPtl().click();
            Utils.waitForSeconds(driver, 5);
            freightOrderNewPage.backBtnFoPtl().click();
            Utils.waitForSeconds(driver, 2);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

