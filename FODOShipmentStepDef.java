package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.BillingPage;
import pageObjects.FoDoShipmentPage;
import pageObjects.LogIn;
import pageObjects.SODOPartnerPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

public class FODOShipmentStepDef extends base {

    SODOPartnerPage soTestPage;

    FoDoShipmentPage foDoShipmentPage;

    LogIn tmsLoginPage;

    BillingPage billingPage;

    String demandCode;
    String OrderCodeFO;
    Actions act;

    public FODOShipmentStepDef() {
        foDoShipmentPage = new FoDoShipmentPage(driver);
    }

    @Given("^On FreightOrders Click On SO and Creating a Demand for FoDo shipment$")
    public void on_FreightOrders_Click_On_SO_and_Creating_a_Demand_for_FoDo_shipment() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("firefox", Constant.userOneProd, Constant.passOneProd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        soTestPage = new SODOPartnerPage(driver);
        tmsLoginPage = new LogIn(driver);
        billingPage = new BillingPage(driver);
        foDoShipmentPage = new FoDoShipmentPage(driver);

        soTestPage.freightOrder().click();
        soTestPage.SO().click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("(//button[@type='button'])[15]")).click();
            Thread.sleep(3000);
        } else {
            driver.findElement(By.xpath("(//button[@type='button'])[65]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("(//button[@type='button'])[57]")).click();
            Thread.sleep(3000);
        }
        //soTestPage.createDemandBtn().get(0).click();
        soTestPage.checkBox().click();
        if (driver.getCurrentUrl().contains("live")) {
            soTestPage.soMaterialDD().get(1).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("(//*[text()='AMMONIA'])[2]")).click();
        } else {
            soTestPage.soMaterialDD().get(1).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("(//*[text()='ANHYDROUS LIQUID AMMONIA'])[2]")).click();
        }
        Thread.sleep(3000);
        soTestPage.soProductQTY().sendKeys("3");
        soTestPage.soDispatchDate().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            act = new Actions(driver);
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        soTestPage.okDate().click();
        soTestPage.blueBtn().click();
        Utils.waitForSeconds(driver, 3);

    }

    @And("^Get the Demand Code and Apply Filter to Demand Order and Search and Approve it for FoDo shipment$")
    public void get_the_Demand_Code_and_Apply_Filter_to_Demand_Order_and_Search_and_Approve_it_for_FoDo_shipment() throws Throwable {

        String code = soTestPage.successBox().getText();
        demandCode = code.split(" ")[2];
        System.out.println(demandCode);
        soTestPage.orangeBtn().click();
        soTestPage.selectFieldDD().click();
        soTestPage.orderSelect().click();
        soTestPage.orderSearchBox().sendKeys(demandCode);
        soTestPage.orderSearchIcon().click();
        soTestPage.actionBtn().click();
        soTestPage.approveBtn().click();
        soTestPage.orangeBtn().click();
        Thread.sleep(4000);
        driver.findElement(By.xpath
                ("//div[.=" + "'" + demandCode + "'" + "]//following::button[@class='btn btn-outline-blue proced']")).click();

    }

    @When("^Click On Proceed and Assign to Transporter for FoDo shipment$")
    public void click_On_Proceed_and_Assign_to_Transporter_for_FoDo_shipment() throws Throwable {

        Thread.sleep(8000);
        if (driver.getCurrentUrl().contains("ai")) {
            soTestPage.selectTransporter().sendKeys("Safexpress1");
            soTestPage.chooseTransporter().click();
        } else {
            soTestPage.selectTransporter().sendKeys("Safexpress");
            soTestPage.chooseTransporter().click();
        }
        soTestPage.lanePrice().sendKeys("2233");
        soTestPage.blueBtn().click();
        soTestPage.orangeBtn().click();

    }

    @And("^Logout On TMS and navigate To Partners and LogOn and Enters PMS for FoDo shipment$")
    public void logout_On_TMS_and_navigate_To_Partners_and_LogOn_and_Enters_PMS_for_FoDo_shipment() throws Throwable {

        soTestPage.logOut().get(0).click();
        soTestPage.logOut().get(1).click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            soTestPage.userName().sendKeys("safexpress1@gmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("safexpress@gmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        Thread.sleep(3000);
        soTestPage.loginBtn().click();
        Thread.sleep(7000);
        soTestPage.PMS().click();

    }

    @And("^Go to OrderManagement's Demand Order and Apply Filter and Click Action and Accept for FoDo shipment$")
    public void Go_to_OrderManagements_Demand_Order_and_Apply_Filter_and_click_Action_and_Accept_for_FoDo_shipment() throws Throwable {

        soTestPage.orderMGT().click();
        soTestPage.partnersDD().click();
        Thread.sleep(3000);
        soTestPage.partnersSelectField().click();
        soTestPage.orderSelect().click();
        soTestPage.orderSearchBox().sendKeys(demandCode);
        soTestPage.orderSearchIcon().click();
        soTestPage.partnersAction().click();
        soTestPage.partnersAccept().click();
        Thread.sleep(3000);
        soTestPage.blueBtn().click();
        Thread.sleep(3000);
        WebElement orange = soTestPage.orangeBtn();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(orange));
        wait.until(ExpectedConditions.elementToBeClickable(orange)).click();

    }

    @And("^Click on Proceed and Create FO,in that Choose FTL on Freight Type and Select Vehicle Type for FoDo shipment$")
    public void click_on_Proceed_and_Create_FO_in_that_Choose_FTL_on_Freight_Type_and_Select_Vehicle_Type_for_FoDo_shipment() throws Throwable {

        driver.findElements(By.xpath
                ("//div[.=" + "'" + demandCode + "'" + "]//following::button[@class='btn btn-outline-blue']")).get(0).click();
        soTestPage.blueBtn().click();
        Thread.sleep(3000);
        soTestPage.selectFreight().click();
        soTestPage.chooseFreight().click();
        soTestPage.selectVehicleType().click();
        if (driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.xpath("//div[text()='123FIT']")).click();
        } else {
            driver.findElement(By.xpath("//div[text()='32XL']")).click();
        }
        soTestPage.blueBtn().click();

    }

    @And("^Click On Shipment and Select PlaceMent Date&Time and Material Type and So On for FoDo shipment$")
    public void click_On_Shipment_and_Select_PlaceMent_Date_Time_and_Material_Type_and_So_On_for_FoDo_shipment() throws Throwable {

        Utils.waitForSeconds(driver, 3);
        soTestPage.shipmentBtn().click();
        soTestPage.placementDate().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        soTestPage.okDate().click();
        if (driver.getCurrentUrl().contains("live")) {
            soTestPage.partnersMaterial().click();
            driver.findElement(By.xpath("//*[text()='AMMONIA']")).click();
        } else {
            soTestPage.partnersMaterial().click();
            driver.findElement(By.xpath("//*[text()='ANHYDROUS LIQUID AMMONIA']")).click();
        }
        soTestPage.partnersMaterialQty().sendKeys("1");

    }

    @And("^Raise the Order for FoDo shipment$")
    public void raise_the_Order_for_FoDo_shipment() throws Throwable {

        Utils.waitForSeconds(driver, 3);
        soTestPage.blueBtn().click();
        Utils.waitForSeconds(driver, 35);
        if (driver.getCurrentUrl().contains("live")) {
            String textValue = soTestPage.successPopUp().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            OrderCodeFO = removeBracket.replace(")", "");
            System.out.println(OrderCodeFO);
        } else {
            String textValue = foDoShipmentPage.OkBtnAi().getText();
            String codeWithBrackets = textValue.split(" ")[2];
            String removeBracket = codeWithBrackets.replace("(", "");
            OrderCodeFO = removeBracket.replace(")", "");
            System.out.println(OrderCodeFO);
        }
        Utils.waitForSeconds(driver, 10);
        foDoShipmentPage.successOkBtn().click();
        Utils.waitForSeconds(driver, 8);
        foDoShipmentPage.selectFieldFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.selectCodeFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.orderSearchBox().sendKeys(OrderCodeFO);
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.orderSearchIcon().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.detailsOkBtn().click();
        Utils.waitForSeconds(driver, 3);
        foDoShipmentPage.shipmentBtn().click();
        Utils.waitForSeconds(driver, 3);
        soTestPage.placementDate().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        soTestPage.okDate().click();
        soTestPage.partnersMaterial().click();
        driver.findElement(By.xpath("//*[text()='AMMONIA']")).click();
        //foDoShipmentPage.materialNameDo1().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.productQty().sendKeys("1");
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.saveBtn().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.SuccessOkBtnDo().click();
        Utils.waitForSeconds(driver, 4);
    }

    @And("^Log out PMS and login TMS$")
    public void log_out_PMS_and_login_TMS() throws Throwable {

        if (driver.getCurrentUrl().contains("live")) {
            soTestPage.logOutIcon().click();
            Utils.waitForSeconds(driver, 1);
            soTestPage.logOutOption().click();
            Utils.waitForSeconds(driver, 1);
            billingPage.TMSLoginOptions().click();
            Utils.waitForSeconds(driver, 6);
            billingPage.userName().sendKeys("tamizh");
            billingPage.passWord().sendKeys("Test@123");
            soTestPage.loginBtn().click();
        } else {
            driver.findElement(By.xpath("//span[text()='Safexpress1']")).click();
            Utils.waitForSeconds(driver, 2);
            driver.findElement(By.xpath("//span[.='Log out']")).click();
            Utils.waitForSeconds(driver, 1);
            driver.navigate().to("https://tms.gobolt.ai/");
            Utils.waitForSeconds(driver, 1);
            driver.findElement(By.cssSelector("a[href*='/idp/login']")).click();
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
            soTestPage.loginBtn().click();
        }
        Thread.sleep(3000);
        soTestPage.enterTMS().click();
        Thread.sleep(3000);
        soTestPage.freightOrder().click();
        Thread.sleep(3000);

    }

    @And("^Goto order listing filter and cancel the order$")
    public void goto_order_listing_filter_and_cancel_the_order() throws Throwable {

        soTestPage.orderListing().click();
        soTestPage.filter().get(0).click();
        soTestPage.enterOrderCode().sendKeys(OrderCodeFO);
        Thread.sleep(3000);
        soTestPage.applyFilter().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.detailsOkBtnDo().click();
        Utils.waitForSeconds(driver, 1);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 3);
        foDoShipmentPage.action2ClickFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.deleteFoDo1().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.proceedBtnFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.SuccessOkBtnDo().click();
        Utils.waitForSeconds(driver, 4);
    }

    @And("^Login into PMS and create shipment$")
    public void login_into_PMS_and_create_shipment() throws Throwable {

        soTestPage.logOut().get(0).click();
        soTestPage.logOut().get(1).click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            soTestPage.userName().sendKeys("safexpress1@gmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            soTestPage.userName().sendKeys("safexpress@gmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        soTestPage.loginBtn().click();
        soTestPage.PMS().click();
        soTestPage.orderMGT().click();
        soTestPage.partnersDD().click();
        Thread.sleep(3000);
        foDoShipmentPage.inProgressDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.proceed2FoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.detailsOkBtn().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.shipmentBtn().click();
        Utils.waitForSeconds(driver, 1);
        soTestPage.placementDate().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        soTestPage.okDate().click();
        soTestPage.partnersMaterial().click();
        soTestPage.partnersMaterialOption().click();
        //foDoShipmentPage.materialNameDo1().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.productQty().sendKeys("1");
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.saveBtn().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.SuccessOkBtnDo().click();
        Utils.waitForSeconds(driver, 4);

    }

    @And("^Again logout PMS and login into TMS and cancel the order$")
    public void again_logout_PMS_and_login_into_TMS_and_cancel_the_order() throws Throwable {

        soTestPage.logOutIcon().click();
        Utils.waitForSeconds(driver, 1);
        soTestPage.logOutOption().click();
        Utils.waitForSeconds(driver, 1);
        billingPage.TMSLoginOptions().click();
        Utils.waitForSeconds(driver, 1);
        billingPage.userName().sendKeys("tamizh");
        billingPage.passWord().sendKeys("Test@123");
        soTestPage.loginBtn().click();
        Thread.sleep(3000);
        soTestPage.enterTMS().click();
        Thread.sleep(3000);
        soTestPage.freightOrder().click();
        Thread.sleep(3000);
        soTestPage.orderListing().click();
        soTestPage.filter().get(0).click();
        soTestPage.enterOrderCode().sendKeys(OrderCodeFO);
        Thread.sleep(3000);
        soTestPage.applyFilter().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.detailsOkBtnDo().click();
        Utils.waitForSeconds(driver, 1);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 3);
        foDoShipmentPage.action2ClickFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.deleteFoDo1().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.proceedBtnFoDo().click();
        Utils.waitForSeconds(driver, 1);
        foDoShipmentPage.SuccessOkBtnDo().click();
        Utils.waitForSeconds(driver, 4);
        driver.quit();
    }
}
