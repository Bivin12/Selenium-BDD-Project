package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.ConsigneeNotificationPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

@RunWith(Cucumber.class)
public class ConsigneeNotificationStepDef extends base {

    ConsigneeNotificationPage consigneeNotificationPage;

    public ConsigneeNotificationStepDef() {
        consigneeNotificationPage = new ConsigneeNotificationPage(driver);
    }

    @Given("^Click on the freight Order button for notification$")
    public void click_on_the_freight_order_button_for_notification() throws Throwable {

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
        consigneeNotificationPage = new ConsigneeNotificationPage(driver);
        consigneeNotificationPage.freightOrderTabForCoNo().click();
        consigneeNotificationPage.raiseFoIconForCoNo().click();

    }

    @And("^Click on freight type Send the values for consignee notification(.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void click_on_freight_type_send_the_values_for_consignee_notification(String freightType1, String searchLane1, String vehicleType1, String referenceId, String transporter, String lanePrice, String remark) throws Throwable {

        try {
            Thread.sleep(5000);
            consigneeNotificationPage.freightTypeForCoNo().sendKeys(freightType1, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            consigneeNotificationPage.searchLaneTypeForCoNo().sendKeys(searchLane1);
            Utils.waitForSeconds(driver, 3);
            consigneeNotificationPage.enterSuggestLaneForCoNo().click();
            Utils.waitForSeconds(driver, 3);
            consigneeNotificationPage.enterReferenceIdForCoNo().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 2);
            consigneeNotificationPage.enterTransporterNameForCoNo().sendKeys(transporter);
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            consigneeNotificationPage.vehicleTypeForCoNo().sendKeys(vehicleType1, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 2);
            consigneeNotificationPage.enterLanePriceForCoNo().sendKeys(lanePrice);
            Utils.waitForSeconds(driver, 3);
            consigneeNotificationPage.remarksForCoNo().sendKeys(remark);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on Next Button add shipment$")
    public void click_on_next_button_add_shipment() throws Throwable {

        try {
            consigneeNotificationPage.nextBtnForCoNo().click();
            Thread.sleep(3000);
            consigneeNotificationPage.shipmentBtnForCoNo().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Select placement Date and Time and raise order for freight order$")
    public void select_placement_date_and_time_and_raise_order_for_freight_order() throws Throwable {

        try {
            consigneeNotificationPage.placementDateTimeForCoNo().click();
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
            consigneeNotificationPage.calDateTimeOkForCoNo().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Pass the values for shipment(.+), (.+), (.+)$")
    public void pass_the_values_for_shipment(String materialName, String uom, String productQuantity)throws Throwable{

        try {
            consigneeNotificationPage.materialNameForCoNo().sendKeys(materialName, Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.LEFT,Keys.DELETE);
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            consigneeNotificationPage.uomButtonForCoNo().sendKeys(uom, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            consigneeNotificationPage.productQuantityForCoNo().sendKeys(productQuantity);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on raise order and success ok button$")
    public void click_on_raise_order_and_success_ok_button()throws Throwable{

        try {
            consigneeNotificationPage.raiseOrderForCoNo().click();
            Utils.waitForSeconds(driver, 24);
            consigneeNotificationPage.okBtnForFoRaiseOrderForCoNo().click();
            Utils.waitForSeconds(driver, 8);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}