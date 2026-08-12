package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.DFCNonCompliancePage;
import pageObjects.FOMultipleShipmentPage;
import resources.*;

import java.time.Duration;
import java.util.List;

@RunWith(Cucumber.class)
public class DFCNonComplianceStepDef extends base {

    public static String orderCodeDFC;

    DFCNonCompliancePage dfcNonCompliancePage;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public DFCNonComplianceStepDef() {
        dfcNonCompliancePage = new DFCNonCompliancePage(driver);
    }

    @Given("^Goto indent management button$")
    public void goto_indent_management_button() throws Throwable {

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
        dfcNonCompliancePage = new DFCNonCompliancePage(driver);
        Utils.waitForSeconds(driver, 10);
        dfcNonCompliancePage.indentTab().click();
        Utils.waitForSeconds(driver, 3);
    }


    @And("^click on the indent listing and click on create indent$")
    public void click_on_the_indent_listing_and_click_on_create_indent() throws Throwable {

        try {
            dfcNonCompliancePage.indentListingForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.createIndentForDFC().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Pass the values to indent for DFC listing(.+), (.+), (.+), (.+), (.+), (.+)$")
    public void pass_the_values_to_indent_for_dfc_listing(String origin, String destination, String lane, String vehicleType, String noOfVehicle, String remark) throws Throwable {


        try {
            dfcNonCompliancePage.enterOriginForDFC().sendKeys(origin);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.destinationForDFC().sendKeys(destination);
            List<WebElement> options1 = dfcNonCompliancePage.destinationSuggestForDFC();
            for (WebElement o : options1) {
                String text = o.getText();
                if (text.equals("Lucknow 2")) {
                    o.click();
                    break;
                }
            }
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.laneForDFC().sendKeys(lane, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.vehicleTypeForDFC().sendKeys(vehicleType, Keys.DOWN, Keys.DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.noOfVehicleForDFC().sendKeys(noOfVehicle);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.placementDateTimeFieldForDFC().click();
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
            dfcNonCompliancePage.okDateIndForDFC().click();
            dfcNonCompliancePage.remarksForDFC().sendKeys(remark);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto indent listing management and verify it created successfully$")
    public void goto_indent_listing_management_and_verify_it_created_successfully() throws Throwable {

        try {
            dfcNonCompliancePage.createIndentButtonDFC().click();
            Utils.waitForSeconds(driver, 5);
            dfcNonCompliancePage.indentWarningBtnDFC().click();
            Utils.waitForSeconds(driver, 15);
            dfcNonCompliancePage.indentMessageOkBtn().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on details and goto refresh and goto view button$")
    public void click_on_details_and_goto_refresh_and_goto_view_button() throws Throwable {

        try {
            Thread.sleep(3000);
            dfcNonCompliancePage.detailsButtonForDFC().click();
            Utils.waitForSeconds(driver, 7);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
            String textValue = dfcNonCompliancePage.orderCodeShipment().getText();
            orderCodeDFC = textValue.substring(0, 23);
            System.out.println(orderCodeDFC);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.viewButtonForDFC().click();
            Utils.waitForSeconds(driver, 3);
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto add shipment and pass the values for DFC(.+), (.+), (.+)$")
    public void goto_add_shipment_and_pass_the_values_for_dfc(String materialName, String uom, String productQuantity) throws Throwable {

        try {
            dfcNonCompliancePage.shipmentButtonForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.materialNameForDFC().sendKeys(materialName, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            dfcNonCompliancePage.uomButtonForDFC().sendKeys(uom, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.productQuantityForDFC().sendKeys(productQuantity);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.saveButtonForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.successOkButton1().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.orderCodeDFC().getText();
            System.out.println(orderCodeDFC);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto partner and cancel the order(.+), (.+), (.+)$")
    public void goto_partner_and_cancel_the_order(String userName, String password, String orderCode) throws Throwable {

        try {
            dfcNonCompliancePage.loginIconForDFC().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.logOutForDFC().click();

            try {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                if (driver.getCurrentUrl().contains("live")) {

                    driver.navigate().to("https://auth.gobolt.live/");
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.partnerLoginForDFC().click();
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.userNameForPartnerDFC().sendKeys(userName);
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.passwordForPartnerDFC().sendKeys(password);
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.loginButtonForPartnerDFC().click();
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.partnerLoginImageForDFC().click();
                    Utils.waitForSeconds(driver, 3);

                } else if (driver.getCurrentUrl().contains("ai")) {

                        driver.navigate().to("https://app.gobolt.partners/");
                        Utils.waitForSeconds(driver, 3);
                        dfcNonCompliancePage.partnerLoginForDFCProd().click();
                        Utils.waitForSeconds(driver, 3);
                        dfcNonCompliancePage.userNameForPartnerDFCProd().sendKeys(userName);
                        Utils.waitForSeconds(driver, 2);
                        dfcNonCompliancePage.passwordForPartnerDFCProd().sendKeys(password);
                        Utils.waitForSeconds(driver, 3);
                        dfcNonCompliancePage.loginButtonForPartnerDFCProd().click();
                        Utils.waitForSeconds(driver, 7);
                        driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                        Utils.waitForSeconds(driver, 3);
                }

                else if (driver.getCurrentUrl().contains("tech")) {

                    driver.navigate().to("https://partners.gobolt.tech/");
                    Thread.sleep(3000);
                    dfcNonCompliancePage.partnerLoginTech().click();
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.userNameForTech().sendKeys("delexcargo@gmail.com");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.passwordForTech().sendKeys("Test@123");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.loginForTech().click();
                    Utils.waitForSeconds(driver, 7);
                    dfcNonCompliancePage.partnerLoginImageForDFC().click();
                    Utils.waitForSeconds(driver, 2);
                }

                else if (driver.getCurrentUrl().contains("site")) {

                    driver.navigate().to("https://auth.gobolt.site/");
                    Thread.sleep(3000);
                    dfcNonCompliancePage.partnerLoginTech().click();
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.userNameForTech().sendKeys("delexcargo@gmail.com");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.passwordForTech().sendKeys("Test@123");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.loginForTech().click();
                    Utils.waitForSeconds(driver, 7);
                    dfcNonCompliancePage.partnerLoginImageForDFC().click();
                    Utils.waitForSeconds(driver, 2);
                }
                Utils.waitForSeconds(driver, 5);
            } catch (Exception e) {
                e.printStackTrace();
            }
            dfcNonCompliancePage.orderManagementButtonForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.filterButtonForDFC().sendKeys(orderCode, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.searchOrderCodeForDFC().sendKeys(orderCodeDFC);
            Utils.waitForSeconds(driver, 5);
            dfcNonCompliancePage.searchButtonForDFC().click();
            Utils.waitForSeconds(driver, 4);
            dfcNonCompliancePage.viewButtonPartnerForDFC().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch management and click on in bound and goto gatein(.+), (.+), (.+), (.+)$")
    public void goto_dispatch_management_and_click_on_in_bound_and_goto_gatein(String userNameTMS, String passwordTMS, String userNameProd, String passwordProd) throws Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.cancelButtonPartnerForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.proceedButtonPartnerForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.successOkPartnerForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.loginIconPartnerDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.logoutButtonPartnerDFC().click();
            Utils.waitForSeconds(driver, 3);

            try {
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

                if (driver.getCurrentUrl().contains("live")) {

                    driver.navigate().to("https://auth.gobolt.live/");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.tmsLoginForDFC().click();
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.userNameForTMS().sendKeys(userNameTMS);
                    Utils.waitForSeconds(driver, 1);
                    dfcNonCompliancePage.passwordForTMS().sendKeys(passwordTMS);
                    Utils.waitForSeconds(driver, 1);
                    dfcNonCompliancePage.submitButtonForTMS().click();
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.tmsImage2().click();
                    Utils.waitForSeconds(driver, 2);

                }

                else if (driver.getCurrentUrl().contains("tech")) {

                    driver.navigate().to("https://auth.gobolt.tech/");
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.tmsLoginForVehicleChangeTech().click();
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.userNameForTech().sendKeys("vijayraghav@yopmail.com");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.passwordForTech().sendKeys("Test@123");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.loginForTech().click();
                    Utils.waitForSeconds(driver, 2);
                    driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                    Utils.waitForSeconds(driver, 2);
                }

                else if (driver.getCurrentUrl().contains("site")){

                    driver.navigate().to("https://auth.gobolt.site/");
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.tmsLoginForVehicleChangeTech().click();
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.userNameForTech().sendKeys("vijay1@yopmail.com");
                    Utils.waitForSeconds(driver, 2);
                    dfcNonCompliancePage.passwordForTech().sendKeys("Test@123");
                    Utils.waitForSeconds(driver, 7);
                    dfcNonCompliancePage.loginForTech().click();
                    Thread.sleep(5000);
                    driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                    Utils.waitForSeconds(driver, 5);
                }

                else {

                    driver.navigate().to("https://tms.gobolt.ai/");
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.tmsLoginForDFCProd().click();
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.userNameForTMSProd().sendKeys(userNameProd);
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.passwordForTMSProd().sendKeys(passwordProd);
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.submitButtonForTMSProd().click();
                    Utils.waitForSeconds(driver, 3);
                    dfcNonCompliancePage.tmsImage2Prod().click();
                    Utils.waitForSeconds(driver, 5);

                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            dfcNonCompliancePage.dispatchMgtButton().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.inboundButton().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.gateInButtonForDFC().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    @And("^Click on shipment code and click on place and pass the value(.+), (.+), (.+)$")
    public void click_on_shipment_code_and_click_on_place_and_pass_the_value(String vehicleNumber, String driverName, String driverNumber) throws Throwable {

        try {
            dfcNonCompliancePage.checkBoxForShipmentCode().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.placeButtonForShipment().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.vehicleNumberForDFC().sendKeys("PV02BB" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.createVehicleButton().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.sourceTypeDfc().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.createButtonVehicleDfc().click();
            Thread.sleep(5000);
            dfcNonCompliancePage.driverNameForDFC().sendKeys(driverName);
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.driverNumberForDFC().sendKeys(driverNumber);
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.placeButton2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.proceedButton2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.successOkButton2().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto dispatch button and click on gate out and click on dispatch$")
    public void goto_dispatch_button_and_click_on_gate_out_and_click_on_dispatch() throws Throwable {

        try {
            dfcNonCompliancePage.dispatchButton2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.gateOutButtonForDFC().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.dispatchButton3().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.checkBox2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.dispatchButton4().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.closeButtonForDFC().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Again goto indent management click on view button and click on dispatched vehicle and report the vehicle and mark as delivered$")
    public void again_goto_indent_management_click_on_view_button_and_click_on_dispatched_vehicle_and_report_the_vehicle_and_mark_as_delivered() throws Throwable {

        try {
            dfcNonCompliancePage.indentTab().click();
            Utils.waitForSeconds(driver, 1);
            dfcNonCompliancePage.indentListingForDFC().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.detailsButton().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.viewButton2ForDFC().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.actionButton().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.reportVehicleForDFC().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.submitButton2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.finalOkButton().click();
            /*Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.actionButton().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.markDeliveredButton().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.submitButton2().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.finalOkButton().click();
            Utils.waitForSeconds(driver, 2);*/
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto freight payments and click on reconcile bill and check the debit charges$")
    public void goto_freight_payments_and_click_on_reconcile_bill_and_check_the_debit_charges() throws Throwable {

        try {
            dfcNonCompliancePage.freightPayment().click();
            Utils.waitForSeconds(driver, 2);
            dfcNonCompliancePage.reconcileBill().click();
            Utils.waitForSeconds(driver, 3);
            dfcNonCompliancePage.iconButtonForCheck().click();
            Utils.waitForSeconds(driver, 6);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}