package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FreightOrderNewPage;
import pageObjects.PeriodicBillingPage;
import pageObjects.PeriodicGenerateBillPage;
import pageObjects.SODOPartnerPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class CustomMultiLaneStep extends base {

    FreightOrderNewPage freightOrderNewPage;
    PeriodicBillingPage periodicBillingPage;
    PeriodicGenerateBillPage periodicGenerateBillPage;

    SODOPartnerPage soTestPage;

    public static String orderCodeFtl;

    public CustomMultiLaneStep() {
        freightOrderNewPage = new FreightOrderNewPage(driver);
    }

    /* Multilane 1*/

    @Given("^Goto freight Order and send the values for lane1 (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void goto_freight_Order_and_send_the_values_for_lane1(String freightType, String searchLane, String vehicleType, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userLiveCustom, Constant.passLiveCustom);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTechCustom, Constant.passTechCustom);
            } else {
                browser("chrome", Constant.userSiteCustom, Constant.passSiteCustom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        freightOrderNewPage = new FreightOrderNewPage(driver);
        periodicBillingPage = new PeriodicBillingPage(driver);
        freightOrderNewPage.freightOrderTab().click();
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
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.vehicleTypeFO().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
        if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("//*[@placeholder='Enter Lane Price']")).sendKeys("1000");
            driver.findElement(By.xpath("//*[@placeholder='Remarks']")).sendKeys("test1");
        } else {
            driver.findElement(By.xpath("//*[@placeholder='Remarks']")).sendKeys("test1");
        }
        freightOrderNewPage.nextBtnFO().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.shipmentBtnForFO().click();
    }

    @When("^Choose placementDateTime and raise order for freight order for periodic billing for lane1$")
    public void choose_placementDateTime_and_raise_order_for_freight_order_for_periodic_billing_for_lane1() throws Throwable {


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
        Utils.waitForSeconds(driver, 35);
        String textValue = freightOrderNewPage.successBoxFo().getText();
        String codeWithBrackets = textValue.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCodeFtl = removeBracket.replace(")", "");
        System.out.println(orderCodeFtl);
        freightOrderNewPage.okBtnForFoRaiseOrder().click();
        Utils.waitForSeconds(driver, 8);
    }

    @And("^Goto displace management click inbound and outbound create orders for lane1$")
    public void goto_displace_management_cick_inbound_and_outbound_create_orders_for_lane1() throws Throwable {

        freightOrderNewPage.displaceMgtFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.inboundOpnFo().click();
        Utils.waitForSeconds(driver, 4);
        if (driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        } else {
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        }
        freightOrderNewPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.searchBtnOrderCodeFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.gateInBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.shipmentCodeSelectionFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.placeOrderBtnFo().click();
        Utils.waitForSeconds(driver, 3);
        freightOrderNewPage.vehicleNumber().sendKeys("LL00RR" + Utils.Random());
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
        freightOrderNewPage.sourceType().click();
        Thread.sleep(2000);
        freightOrderNewPage.chooseSourceType().click();
        Thread.sleep(3000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
        freightOrderNewPage.driverNumber().sendKeys("8899888" + Utils.Random());
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(8000);
        freightOrderNewPage.okBtnForFoRaiseOrder().click();
        Thread.sleep(3000);
        freightOrderNewPage.dispatchBtnFo().click();
        Utils.waitForSeconds(driver, 4);
        driver.findElement(By.xpath("//div[text()='Select Field']")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("//div[text()='Order Code']")).click();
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
        freightOrderNewPage.finalDispatchOkBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.finalDispatchOkPopUpBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.freightOrderstabFo().click();
        Utils.waitForSeconds(driver, 1);
    }

    @Then("^Report Vehicle then Mark delivered for periodic billing for lane1$")
    public void report_Vehicle_then_Mark_delivered_for_periodic_billing_for_lane1() throws Throwable {

        freightOrderNewPage.ordersListTabFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.filterForFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.cssSelector(".btn.btn-blue.w-100")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//button[@type='button'])[9]")).click();
        Utils.waitForSeconds(driver, 1);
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
        freightOrderNewPage.submitBtn2Fo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.reportSuccessfullyOkBtn2Fo().click();
        Utils.waitForSeconds(driver, 5);
        freightOrderNewPage.backBtnFo().click();
        Utils.waitForSeconds(driver, 3);
    }

    /* Multilane 2*/

    @Given("^Click on freight Order and send the values for lane2(.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void click_on_the_freight_Order_and_send_the_values_for_lane2(String freightType, String searchLane, String vehicleType, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userLiveCustom, Constant.passLiveCustom);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTechCustom, Constant.passTechCustom);
            } else {
                browser("chrome", Constant.userSiteCustom, Constant.passSiteCustom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        freightOrderNewPage = new FreightOrderNewPage(driver);
        periodicBillingPage = new PeriodicBillingPage(driver);
        freightOrderNewPage.freightOrderTab().click();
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
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.vehicleTypeFO().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 5);
        driver.findElement(By.xpath("//*[@placeholder='Enter Lane Price']")).sendKeys("1000");
        driver.findElement(By.xpath("//*[@placeholder='Remarks']")).sendKeys("test1");
        freightOrderNewPage.nextBtnFO().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.shipmentBtnForFO().click();
    }

    @When("^Choose placementDateTime and raise order for freight order for periodic billing for lane2$")
    public void choose_placementDateTime_and_raise_order_for_freight_order_for_periodic_billing_for_lane2() throws Throwable {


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
    }

    @And("^Goto displace management click inbound and outbound create orders for lane2$")
    public void goto_displace_management_click_inbound_and_outbound_create_orders_for_lane2() throws Throwable {

        freightOrderNewPage.displaceMgtFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.inboundOpnFo().click();
        Utils.waitForSeconds(driver, 4);
        if (driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        } else {
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        }
        freightOrderNewPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.searchBtnOrderCodeFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.gateInBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.shipmentCodeSelectionFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.placeOrderBtnFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.vehicleNumber().sendKeys("PP00RR" + Utils.Random());
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
        freightOrderNewPage.sourceType().click();
        Thread.sleep(2000);
        freightOrderNewPage.chooseSourceType().click();
        Thread.sleep(3000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
        freightOrderNewPage.driverNumber().sendKeys("8899888" + Utils.Random());
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(8000);
        freightOrderNewPage.okBtnForFoRaiseOrder().click();
        Thread.sleep(3000);
        freightOrderNewPage.dispatchBtnFo().click();
        Utils.waitForSeconds(driver, 4);
        driver.findElement(By.xpath("//div[text()='Select Field']")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("//div[text()='Order Code']")).click();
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
        freightOrderNewPage.finalDispatchOkBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.finalDispatchOkPopUpBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.freightOrderstabFo().click();
        Utils.waitForSeconds(driver, 1);
    }

    @Then("^Report Vehicle then Mark delivered for periodic billing for lane2$")
    public void report_Vehicle_then_Mark_delivered_for_periodic_billing_for_lane2() throws Throwable {

        freightOrderNewPage.ordersListTabFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.filterForFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.cssSelector(".btn.btn-blue.w-100")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//span[text()='Details'])[1]")).click();
        Utils.waitForSeconds(driver, 2);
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
        freightOrderNewPage.submitBtn2Fo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.reportSuccessfullyOkBtn2Fo().click();
        Utils.waitForSeconds(driver, 5);
        freightOrderNewPage.backBtnFo().click();
        Utils.waitForSeconds(driver, 3);
    }

    /* Multilane 3*/

    @Given("^Goto the freight Order and send the values for multi lane 3(.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void click_on_the_freight_Order_and_send_the_values_for_multi_lane_3(String freightType, String searchLane, String vehicleType, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userLiveCustom, Constant.passLiveCustom);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTechCustom, Constant.passTechCustom);
            } else {
                browser("chrome", Constant.userSiteCustom, Constant.passSiteCustom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        freightOrderNewPage = new FreightOrderNewPage(driver);
        periodicBillingPage = new PeriodicBillingPage(driver);
        freightOrderNewPage.freightOrderTab().click();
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
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.vehicleTypeFO().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 4);
        freightOrderNewPage.enterLanePriceFO().sendKeys(lanePrice);
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.remarksFO().sendKeys(remark);
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.nextBtnFO().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.shipmentBtnForFO().click();
    }

    @When("^Choose placementDateTime and raise order for freight order for periodic billing for multi lane 3$")
    public void choose_placementDateTime_and_raise_order_for_freight_order_for_periodic_billing_for_multi_lane_3() throws Throwable {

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
    }

    @And("^Goto displace management click inbound and outbound create orders for multi lane 3$")
    public void goto_displace_management_click_inbound_and_outbound_create_orders_for_multi_lane_3() throws Throwable {

        freightOrderNewPage.displaceMgtFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.inboundOpnFo().click();
        Utils.waitForSeconds(driver, 4);
        if (driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        } else {
            freightOrderNewPage.okBtnForFoRaiseOrder().click();
            driver.findElement(By.xpath("//div[text()='Select Field']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Utils.waitForSeconds(driver, 1);
        }
        freightOrderNewPage.searchOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.searchBtnOrderCodeFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.gateInBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.shipmentCodeSelectionFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.placeOrderBtnFo().click();
        Utils.waitForSeconds(driver, 3);
        freightOrderNewPage.vehicleNumber().sendKeys("AA00RR" + Utils.Random());
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
        freightOrderNewPage.sourceType().click();
        Thread.sleep(2000);
        freightOrderNewPage.chooseSourceType().click();
        Thread.sleep(3000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        freightOrderNewPage.driverName().sendKeys("test1" + Utils.Random());
        freightOrderNewPage.driverNumber().sendKeys("8899888" + Utils.Random());
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        freightOrderNewPage.blueBtns().get(2).click();
        Thread.sleep(8000);
        freightOrderNewPage.okBtnForFoRaiseOrder().click();
        Thread.sleep(3000);
        freightOrderNewPage.dispatchBtnFo().click();
        Utils.waitForSeconds(driver, 4);
        driver.findElement(By.xpath("//div[text()='Select Field']")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("//div[text()='Order Code']")).click();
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
        freightOrderNewPage.finalDispatchOkBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.finalDispatchOkPopUpBtnFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.freightOrderstabFo().click();
        Utils.waitForSeconds(driver, 1);
    }

    @Then("^Report Vehicle then Mark delivered for periodic billing for multi lane 3$")
    public void report_Vehicle_then_Mark_delivered_for_periodic_billing_for_multi_lane_3() throws Throwable {

        freightOrderNewPage.ordersListTabFo().click();
        Utils.waitForSeconds(driver, 1);
        freightOrderNewPage.filterForFo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.filterEnterOrderCodeFo().sendKeys(orderCodeFtl);
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.cssSelector(".btn.btn-blue.w-100")).click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//button[@type='button'])[9]")).click();
        Utils.waitForSeconds(driver, 1);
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
        freightOrderNewPage.submitBtn2Fo().click();
        Utils.waitForSeconds(driver, 2);
        freightOrderNewPage.reportSuccessfullyOkBtn2Fo().click();
        Utils.waitForSeconds(driver, 5);
        freightOrderNewPage.backBtnFo().click();
        Utils.waitForSeconds(driver, 3);
    }

    /* Bill Generation for multi lanes */

    @Given("^Click on payments click on freight reconciliation then upload POD for multilanes$")
    public void click_on_payments_click_on_freight_reconciliation_then_upload_POD_for_multilanes() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userLiveCustom, Constant.passLiveCustom);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTechCustom, Constant.passTechCustom);
            } else {
                browser("chrome", Constant.userSiteCustom, Constant.passSiteCustom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        periodicGenerateBillPage = new PeriodicGenerateBillPage(driver);
        soTestPage = new SODOPartnerPage(driver);
        periodicBillingPage = new PeriodicBillingPage(driver);
        Thread.sleep(2000);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(4000);
        periodicBillingPage.reconcilBillIcon().click();
        Thread.sleep(2000);
        periodicBillingPage.updatePeriodic().click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//div[@class='media-body text-break'])[9]")).getText();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.podOrangeBtn().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.uploadPOD().click();
        Utils.waitForSeconds(driver, 2);
        periodicBillingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.saveBtn().click();
        Utils.waitForSeconds(driver, 7);
        periodicBillingPage.orangeOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//span[text()='Update'])[2]")).click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.podOrangeBtn().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.uploadPOD().click();
        Utils.waitForSeconds(driver, 2);
        periodicBillingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.saveBtn().click();
        Utils.waitForSeconds(driver, 6);
        periodicBillingPage.orangeOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        driver.findElement(By.xpath("(//span[text()='Update'])[3]")).click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.podOrangeBtn().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.uploadPOD().click();
        Utils.waitForSeconds(driver, 2);
        periodicBillingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.saveBtn().click();
        Utils.waitForSeconds(driver, 6);
        periodicBillingPage.orangeOkBtn().click();
        Utils.waitForSeconds(driver, 1);
    }

    @When("^Click on generate bill and logout TMS for multilanes$")
    public void click_on_generate_bill_and_logout_TMS_for_multilanes() throws Throwable {

        periodicGenerateBillPage.generateBill().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        soTestPage.logOut().get(0).click();
        Thread.sleep(1000);
        soTestPage.logOut().get(1).click();
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("live")) {
            Thread.sleep(3000);
            driver.navigate().to("https://partners.gobolt.live/");
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("gargs@yopmail.com");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("gargs@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://partners.gobolt.site/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("ramtest@mail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("gargs@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        soTestPage.loginBtn().click();
        Thread.sleep(5000);
        javaScriptClick(soTestPage.PMS());
        Thread.sleep(4000);
    }

    @And("^Login PMS view frieght billing and add approver for multilanes (.+)$")
    public void login_PMS_view_frieght_billing_and_add_approver_for_multilanes(String ship) throws Throwable {

        periodicGenerateBillPage.freightPaymentIcon().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.addReason().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.shipment().sendKeys(ship, Keys.TAB, Keys.TAB);
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("//div[text()='Select Dispute Reason']")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//div[text()='Invalid Variable Freight Charge']")).click();
            Thread.sleep(1000);
        } else if (driver.getCurrentUrl().contains("tech")) {
            periodicGenerateBillPage.disputeReason().click();
            Thread.sleep(1000);
            periodicGenerateBillPage.loading().click();
            Thread.sleep(1000);
        } else {
            periodicGenerateBillPage.disputeReason().click();
            Thread.sleep(1000);
            driver.findElement( By.xpath("//div[text()='Loading']")).click();
            Thread.sleep(1000);
        }
        periodicGenerateBillPage.comments().sendKeys("test");
        Thread.sleep(1000);
        periodicGenerateBillPage.submit().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
    }

    @And("^Dispute the order logout from PMS then login TMS for multilanes$")
    public void dispute_the_order_logout_from_PMS_then_login_TMS_for_multilanes() throws Throwable {

        periodicGenerateBillPage.dispute().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.logInIconPartner().click();
        Utils.waitForSeconds(driver, 2);
        periodicGenerateBillPage.logOutPartner().click();
        Utils.waitForSeconds(driver, 3);
        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://auth.gobolt.live/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginLiv().click();
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInUserName().sendKeys("customlive@yopmail.com");
            Utils.waitForSeconds(driver, 2);
            periodicGenerateBillPage.tmsLogInPassword().sendKeys("Test@123");
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://auth.gobolt.tech/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("techluthra1@yopmail.com");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }  else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://auth.gobolt.site/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("customsite@yopmail.com");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3); }
        else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("sujata123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @And("^Click on freight billing in dispute mark resolved then logout TMS for multilanes$")
    public void click_on_freight_billing_in_dispute_mark_resolved_then_logout_TMS_for_multilanes() throws Throwable {

        Thread.sleep(8000);
        periodicGenerateBillPage.tmsImage().get(0).click();
        Utils.waitForSeconds(driver, 4);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.disputedHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.resolve().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
    }

    @And("^Login PMS accept the order now logout PMS again login TMS for multilanes$")
    public void login_PMS_accept_the_order_now_logout_PMS_again_login_TMS_for_multilanes() throws Throwable {

        soTestPage.logOut().get(0).click();
        Thread.sleep(1000);
        soTestPage.logOut().get(1).click();
        Thread.sleep(1000);
        if (driver.getCurrentUrl().contains("live")) {
            Thread.sleep(3000);
            driver.navigate().to("https://partners.gobolt.live/");
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("gargs@yopmail.com");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("garg@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://partners.gobolt.site/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("ramtest@mail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("gargs@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        soTestPage.loginBtn().click();
        Thread.sleep(4000);
        javaScriptClick(soTestPage.PMS());
        Thread.sleep(1000);
        periodicGenerateBillPage.freightPaymentIcon().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.accept().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.logInIconPartner().click();
        Utils.waitForSeconds(driver, 2);
        periodicGenerateBillPage.logOutPartner().click();
        Utils.waitForSeconds(driver, 3);
        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://auth.gobolt.live/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginLiv().click();
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInUserName().sendKeys("customlive@yopmail.com");
            Utils.waitForSeconds(driver, 2);
            periodicGenerateBillPage.tmsLogInPassword().sendKeys("Test@123");
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://auth.gobolt.tech/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("techluthra1@yopmail.com");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }  else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://auth.gobolt.site/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("customsite@yopmail.com");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3); }
        else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("sujata123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @And("^Add approver for freight billing then approve the order for multilanes(.+), (.+)$")
    public void add_approver_for_freight_billing_then_approve_the_order_for_multilanes(String approver, String approver2) throws Throwable {

        Thread.sleep(7000);
        periodicGenerateBillPage.tmsImage().get(0).click();
        Thread.sleep(4000);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.acceptedHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.addApprover().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approvers().click();
        Thread.sleep(1000);
        if (driver.getCurrentUrl().contains("live")) {
            periodicGenerateBillPage.customLive().sendKeys(approver, Keys.TAB);
        } else {
            periodicGenerateBillPage.customLive().sendKeys(approver2, Keys.TAB);
        }
        Thread.sleep(2000);
        periodicGenerateBillPage.add().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.awaitingApproval().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approveBtn().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.approveBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approveProceed().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
    }

    @And("^Click pay then check payment successfully done for multilanes$")
    public void click_pay_then_check_payment_successfully_done_for_multilanes() throws Throwable {

        periodicGenerateBillPage.approveHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.checkbox().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.pay().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
    }
}