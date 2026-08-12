package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FreightOrderNewPage;
import pageObjects.IndentMgtPage;
import resources.*;

import java.util.List;

@RunWith(Cucumber.class)
public class IndentMgtStep extends base {
    IndentMgtPage indentMgtPage;

    FreightOrderNewPage freightOrderNewPage;
    public static String orderCodeIndent;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public IndentMgtStep() {
        indentMgtPage = new IndentMgtPage(driver);
    }

    @Given("^Click on indent management and click on the indent listing and click on create indent$")
    public void Click_on_indent_management_and_click_on_the_indent_listing_and_click_on_create_indent() throws Throwable {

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
        indentMgtPage = new IndentMgtPage(driver);
        freightOrderNewPage = new FreightOrderNewPage(driver);
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.indentTab().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.indentListingMgt().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.createIndent().click();
        Utils.waitForSeconds(driver, 2);
    }

    @When("^Enter the values to indent listing (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void Enter_the_values_to_indent_listing(String origin, String destination, String lane, String vehicleType, String noofVehi, String remark) throws Throwable {

        try {
            indentMgtPage.enterOrigin().sendKeys(origin);
            indentMgtPage.suggestionForOrigin().click();
            indentMgtPage.enterDestination().sendKeys(destination);
            List<WebElement> options1 = indentMgtPage.suggestionForDestination();
            for (WebElement o : options1) {
                String text = o.getText();
                if (text.equals("amritsar1")) {
                    o.click();
                    break;
                }
            }
            Utils.waitForSeconds(driver, 1);
            indentMgtPage.enterLane().sendKeys(lane, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            indentMgtPage.enterVehicleType().sendKeys(vehicleType, Keys.DOWN, Keys.DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            indentMgtPage.noofVehicle().sendKeys(noofVehi);
            Utils.waitForSeconds(driver, 1);
            indentMgtPage.placementDateTimeField().click();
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
            indentMgtPage.calDateTimeOk().click();
            indentMgtPage.remarks().sendKeys(remark);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Check the indent listing management is created successfully$")
    public void Check_the_indent_listing_management_is_created_successfully() throws Throwable, InterruptedException {

        try {
            indentMgtPage.createIndentBtn().click();
            indentMgtPage.indentWarningBtn().click();
            Utils.waitForSeconds(driver, 20);
            indentMgtPage.indentMessageOkBtn().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on details and edit and upload csv$")
    public void click_on_details_and_edit_and_upload_csv() throws Throwable {

        indentMgtPage.indentActionDetailsBtn().click();
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 5);
        String textValue = indentMgtPage.orderCodeText().getText();
        orderCodeIndent = textValue.substring(0, 23);
        System.out.println(orderCodeIndent);
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.indentEdit().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.indentSave().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.indentUpdateMessageOkBtn().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.indentBack().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Filter the exact details of indent listing$")
    public void Filter_the_exact_details_of_indent_listing() throws Throwable {


        indentMgtPage.filterForIndent().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.indentStatus().sendKeys("Processed", Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.indentLane().sendKeys("Noida1-amritsar1");
        indentMgtPage.indentNameSugg().click();
        indentMgtPage.indentFromDate().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.fromDateOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.indentToDate().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.toDateOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.filterOkBtnForIndent().click();

    }

    @And("^Filter the details from dashboard of indent listing (.+), (.+), (.+)")
    public void filter_the_details_from_dashboard_of_indent_listing(String laneDash, String vehicleTyDash, String vehiType) throws Throwable {

        Utils.waitForSeconds(driver, 2);
        indentMgtPage.indentTab().click();
        indentMgtPage.dashBoard().click();
        indentMgtPage.filter().click();
        indentMgtPage.indentLane().sendKeys("Noida1-amritsar1");
        indentMgtPage.indentNameSugg().click();
        indentMgtPage.vehiTypeSugg().sendKeys(vehiType, Keys.ARROW_DOWN, Keys.ENTER);
        indentMgtPage.applyFilter().click();
        indentMgtPage.dotTrans().click();
        indentMgtPage.csvFile().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on indent managt and click on the indent listing and click on details$")
    public void click_on_indent_managt_and_click_on_the_indent_listing_and_click_on_details() throws Throwable {

        Utils.waitForSeconds(driver, 1);
        indentMgtPage.freightOrderIconIndent().click();
        indentMgtPage.orderListingTabIndent().click();
        Utils.waitForSeconds(driver, 5);
        indentMgtPage.clickFilterForIndent().click();
        Utils.waitForSeconds(driver, 3);
    }

    @And("^Click on indent filter then view and click on shipment btn and save the shipment$")
    public void click_on_indent_filter_then_view_and_click_on_shipment_btn_and_save_the_shipment() throws Throwable {


        indentMgtPage.searchOrderCoSuggIndent().sendKeys(orderCodeIndent);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.applyFilterClickOk().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.viewBtnForIndent().click();
        Utils.waitForSeconds(driver, 4);
        indentMgtPage.indentShipmentBtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.indentSaveBtn().click();
        Utils.waitForSeconds(driver, 5);
        indentMgtPage.operationSuccessOkBtn().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on displace management and inbound (.+)$")
    public void click_on_displace_management_and_inbound(String orderCodeEx) throws Throwable {

        indentMgtPage.displaceMgt().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.inboundOpn().click();
        Utils.waitForSeconds(driver, 2);
        if (driver.getCurrentUrl().contains("tech")) {
            indentMgtPage.operationSuccessOkBtn().click();
            Utils.waitForSeconds(driver, 4);
        } else {
            Utils.waitForSeconds(driver, 4);
        }
        indentMgtPage.selectOrderCodeIndent().sendKeys(orderCodeEx, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.searchOrderCodeIndent().sendKeys(orderCodeIndent);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.searchBtnOrderCodeIndent().click();
        Utils.waitForSeconds(driver, 1);
    }

    @When("^Click on gate in and place order of the indent (.+), (.+), (.+), (.+)$")
    public void click_on_gate_in_and_place_order_of_the_indent(String vehicleNo, String sourceType, String driverName, String driverNo) throws Throwable {

        freightOrderNewPage.gateInBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.shipmentCodeSelectionFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.placeOrderBtnFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.vehicleNumber().sendKeys("RR00RR" + Utils.Random());
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//div[text()='Select Source Type']/following-sibling::div//input")).sendKeys(sourceType, Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
        freightOrderNewPage.driverNumber().sendKeys("9898000" + Utils.Random());
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(8000);
        freightOrderNewPage.okBtnForFoRaiseOrder().click();
        Thread.sleep(3000);

    }

    @And("^Click on dispatch btn then gate out and provide details of reference id (.+), (.+)$")
    public void click_on_dispatch_btn_then_gate_out_and_provide_details_of_reference_id(String orderCodeEx2, String referenceId) throws Throwable {

        indentMgtPage.dispatchBtn().click();
        Utils.waitForSeconds(driver, 5);
        indentMgtPage.selectOrderCodeIndent2().sendKeys(orderCodeEx2, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.searchOrderCodeIndent2().sendKeys(orderCodeIndent);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.searchBtnOrderCodeIndent2().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.shipGateOutBtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.shipDispatchBtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.shipReferenceId().sendKeys(referenceId);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.shipStartTrip().click();
        Utils.waitForSeconds(driver, 1);

    }

    @And("^Check dispatch is created successfully$")
    public void check_dispatch_is_created_successfully() throws Throwable {

        indentMgtPage.finalDispatchOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        Assert.assertTrue("Success", indentMgtPage.messageCreationForFinalDispatchOk().isDisplayed());
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.finalDispatchSuccessOkBtn().click();
        Utils.waitForSeconds(driver, 1);

    }

    @And("^Again click on indent listing page then view the dispatch details$")
    public void again_click_on_indent_listing_page_then_view_the_dispatch_details() throws Throwable {


        indentMgtPage.freightOrderstab().click();
        indentMgtPage.ordersListTab().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.filterAfterGateOutIndent().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.orderCodeFilterAfterGateOut().sendKeys(orderCodeIndent);
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.filterOkAfterGateOut().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.detailsClickBtn().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Click on action report vehicle then mark delivered$")
    public void click_on_action_report_vehicle_then_mark_delivered() throws Throwable {


        indentMgtPage.actionIndentbtn().click();
        Utils.waitForSeconds(driver, 1);
        indentMgtPage.reportVehiBtn().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.submitBtn().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.reportSuccessfullyOk().click();
        Utils.waitForSeconds(driver, 5);
        indentMgtPage.actionAgainClick().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.markDeliveredBtn().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.submitBtn().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.reportSuccessfullyOkBtn2().click();
        Utils.waitForSeconds(driver, 3);

    }

    @Then("^Print the LR and back to indent page$")
    public void print_the_LR_and_back_to_indent_page() throws Throwable {

        indentMgtPage.backBtn().click();
        driver.quit();
    }

    /*Indent cancellation*/

    @Given("^Goto indent management and click on indent listing and click on create indent$")
    public void goto_indent_management_and_click_on_indent_listing_and_click_on_create_indent() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev2, Constant.passDev2);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userEightProd, Constant.passEightProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        indentMgtPage = new IndentMgtPage(driver);
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.indentTabCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.indentListingCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.createIndentCnl().click();
    }

    @And("^Pass the values of indent listing (.+), (.+), (.+), (.+), (.+)$")
    public void pass_the_values_of_indent_listing(String origin, String destination, String lane, String vehicleType, String NoOfVehicle) throws Throwable {

        indentMgtPage.enterOriginCnl().sendKeys(origin);
        indentMgtPage.originSuggestCnl().click();
        indentMgtPage.destinationCnl().sendKeys(destination);
        List<WebElement> options1 = indentMgtPage.destinationSuggestCnl();
        for (WebElement oc : options1) {
            String text = oc.getText();
            if (text.equals("amritsar1")) {
                oc.click();
                break;
            }
        }
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.laneForCnl().sendKeys(lane, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.vehicleTypeCnl().sendKeys(vehicleType, Keys.DOWN, Keys.DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.noOfVehicleCnl().sendKeys(NoOfVehicle);
        indentMgtPage.placementDateAndTimeCnl().click();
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
        indentMgtPage.dateTimeOkButtonCnl().click();
        Utils.waitForSeconds(driver, 4);

    }

    @And("^Click on create button and popup ok button$")
    public void click_on_create_button_and_popup_ok_button() throws Throwable {

        indentMgtPage.createButtonFoRCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.warningButtonCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.successMessageCnl().click();
        Utils.waitForSeconds(driver, 4);
        indentMgtPage.messageOkButtonCnl().click();
        Utils.waitForSeconds(driver, 2);

    }

    @And("^Goto details button and click on view button and click on cancel button$")
    public void goto_details_button_and_click_on_view_button_and_click_on_cancel_button() throws Throwable {

        indentMgtPage.detailsButtonCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.viewOrderButtonCnl().click();
        Utils.waitForSeconds(driver, 3);
        indentMgtPage.cancelButtonCnl().click();
        Utils.waitForSeconds(driver, 2);
    }

    @Then("^Goto proceed button to cancel the order and click on success ok button$")
    public void goto_proceed_button_to_cancel_the_order_and_click_on_success_ok_button() throws Throwable {

        indentMgtPage.proceedButtonCnl().click();
        Utils.waitForSeconds(driver, 4);
        indentMgtPage.finalOkButtonCnl().click();
        Utils.waitForSeconds(driver, 2);
        indentMgtPage.backBtn().click();
        driver.quit();
    }
}