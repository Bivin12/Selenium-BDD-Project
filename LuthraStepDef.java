package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.FreightOrderNewPage;
import pageObjects.LuthraPage;
import pageObjects.TmsIntegrationPage;
import resources.*;

import java.util.Calendar;

public class LuthraStepDef extends base {

    LuthraPage luthraPage;

    public static String orderCodeLuthra;

    public static String orderCodeVehiNo;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public LuthraStepDef() {
        luthraPage = new LuthraPage(driver);
    }

    @Given("^Click on the freight Order open icon for luthra$")
    public void click_on_the_freight_Order_open_icon() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("firefox", Constant.userFourProd, Constant.passFourProd);
            luthraPage = new LuthraPage(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        luthraPage.LuthraFoTab().click();
        //luthraPage.LuthraFoIcon().click();
    }

    @And("^Send the values of FTL luthra flow (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void send_the_values_of_ftl_luthra_flow (String freightType, String searchLane, String referenceId, String transporter, String vehicleType, String remark) throws Throwable {

        try {
            luthraPage.freightTypeFOLuthra().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            luthraPage.searchLaneTypeLuthra().sendKeys(searchLane);
            Utils.waitForSeconds(driver, 3);
            luthraPage.enterSuggestLaneLuthra().click();
            Utils.waitForSeconds(driver, 3);
            luthraPage.enterReferenceIdLuthra().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 1);
            luthraPage.enterTransporterNameLuthra().sendKeys(transporter);
            Utils.waitForSeconds(driver, 1);
            luthraPage.transporterSuggesLuthra().click();
            Utils.waitForSeconds(driver, 1);
            luthraPage.vehicleTypeLuthra().sendKeys(vehicleType, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            luthraPage.remarksLuthra().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on Next Button, add shipment for luthra$")
    public void click_on_Next_Button_add_shipment() throws Throwable {

        try {
            luthraPage.nextBtnLuthra().click();
            Utils.waitForSeconds(driver, 3);
            luthraPage.shipmentBtnForLuthra().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Choose placementDateTime and raise order luthra$")
    public void choose_placementDateTime_and_raise_order_for_freight_order() throws Throwable {

        try {
            luthraPage.placementDateTimeForLuthra().click();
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
            luthraPage.calDateTimeOkLuthra().click();
            Utils.waitForSeconds(driver, 2);
            luthraPage.raiseOrderLuthra().click();
            Utils.waitForSeconds(driver, 20);
            String textValue = luthraPage.successBoxLuthra().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeLuthra = removeBracket.replace(")", "");
            System.out.println(orderCodeLuthra);
            luthraPage.okBtnForFoLuthra().click();
            Utils.waitForSeconds(driver, 6);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto master platform click on vehicle type and filter unassigned vehicle (.+), (.+), (.+)$")
    public void Goto_master_platform_click_on_vehicle_type_and_filter_unassigned_vehicle(String vehicleStatus, String vehicleType, String vehiSourceType) throws Throwable {

        try {
            driver.manage().window().maximize();
            Thread.sleep(3000);
            luthraPage.masterPlatformLuthra().click();
            Utils.waitForSeconds(driver, 1);
            luthraPage.vehicleListTabLuthra().click();
            Utils.waitForSeconds(driver, 2);
            luthraPage.filterVehiTypeLuthra().click();
            Utils.waitForSeconds(driver, 1);
            luthraPage.vehiStatusLuthra().sendKeys(vehicleStatus, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            luthraPage.selectVehiTypeLuthra().sendKeys(vehicleType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            luthraPage.vehiSourceLuthra().sendKeys(vehiSourceType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            luthraPage.VehiTypFilterOkLuthra().click();
            Utils.waitForSeconds(driver, 2);
            String textValue = luthraPage.orderCodeTextVehiNo().getText();
            orderCodeVehiNo = textValue.substring(0, 10);
            System.out.println(orderCodeVehiNo);
            luthraPage.logInIconLuthra().click();
            Utils.waitForSeconds(driver, 2);
            luthraPage.logOutButtonLuthra().click();
            Utils.waitForSeconds(driver, 2);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto the partner login and pass the user name and password and click on partner management for luthra (.+), (.+)$")
    public void Goto_the_partner_login_and_pass_the_user_name_and_password_and_click_on_partner_management_for_luthra(String username, String password) throws Throwable {


        driver.navigate().to("https://tms.gobolt.live/");
        luthraPage.partnerLogin().click();
        Utils.waitForSeconds(driver, 5);
        luthraPage.userNamePartnerLuthra().sendKeys(username);
        Utils.waitForSeconds(driver, 5);
        luthraPage.passwordPartnerLuthra().sendKeys(password);
        Utils.waitForSeconds(driver, 2);
        luthraPage.loginBtnPartnerLuthra().click();
        Utils.waitForSeconds(driver, 10);
        luthraPage.partnerImageLuthra().click();
        Utils.waitForSeconds(driver, 2);

    }

    @And("^Click on order management and search code (.+)$")
    public void click_on_order_management_and_search_code(String orderCodeLu) throws Throwable {


        luthraPage.ordersMgtLuthra().click();
        Utils.waitForSeconds(driver, 2);
        luthraPage.selectOrderCodeLuthra().sendKeys(orderCodeLu, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 1);
        luthraPage.searchOrderCodeLuthra().sendKeys(orderCodeLuthra);
        Utils.waitForSeconds(driver, 1);
        luthraPage.searchBtnOrderCodeLuthra().click();
        Utils.waitForSeconds(driver, 1);
        luthraPage.viewBtnOrderMgtLuthra().click();
        Utils.waitForSeconds(driver, 1);

    }

    @And("^Click on assign vehicle and pass the values (.+), (.+)$")
    public void click_on_assign_vehicle_and_pass_the_values(String driverName, String driverNo) throws Throwable {

        luthraPage.assignVehiLuthra().click();
        Utils.waitForSeconds(driver, 1);
        luthraPage.shipmentVehicleNoLuthra().sendKeys(orderCodeVehiNo);
        Utils.waitForSeconds(driver, 1);
        luthraPage.luthraShipmntDriverName().sendKeys(driverName);
        luthraPage.luthraShipmntDriverNo().sendKeys(driverNo);
        luthraPage.submitOkLuthraShip().click();
        Utils.waitForSeconds(driver, 5);
        luthraPage.vehiAssignSuccessOkBtn().click();
        Utils.waitForSeconds(driver, 2);
        driver.quit();

    }

}
