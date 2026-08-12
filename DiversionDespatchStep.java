package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.LogIn;
import pageObjects.TMSYMSDiversionPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

public class DiversionDespatchStep extends base {

    String orderCode;
    String newOrderCode;
    String newOrderCode2;

    JavascriptExecutor js;
    Actions act;

    TMSYMSDiversionPage TmsDiversionPage;

    LogIn tmsLoginPage;

    @Given("^Click Freight Orders and Create Raise Order and Add Shipment and Click Raise Order for diversion dispatch$")
    public void click_Freight_Orders_and_Create_Raise_Order_and_Add_Shipment_and_Click_Raise_Order_for_diversion_dispatch() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("firefox", Constant.userOneProd, Constant.passOneProd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("live")) {
            //TmsDiversionPage.freightTab().click();
            driver.findElement(By.xpath("(//*[@role='button'])[7]")).click();
        } else {
            driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        }
        TmsDiversionPage.selectFreight().click();
        TmsDiversionPage.chooseFreight().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            TmsDiversionPage.selectLane().sendKeys("Air Temple-Jabalpur");
            TmsDiversionPage.chooseLane().click();
        } else {
            TmsDiversionPage.selectLane().sendKeys("Air Temple-Warehouse_Eureka");
            TmsDiversionPage.chooseLane().click();
        }
        Thread.sleep(3000);
        TmsDiversionPage.selectTransporter().sendKeys("mittal");
        TmsDiversionPage.chooseTransporter().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectVehicle().click();
        TmsDiversionPage.chooseVehicle().click();
        Thread.sleep(3000);
        TmsDiversionPage.lanePrice().sendKeys("2000");
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(3000);
        TmsDiversionPage.shipment().click();
        TmsDiversionPage.placementDate().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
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
        TmsDiversionPage.okDate().click();
        TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
        TmsDiversionPage.chooseMaterial().click();
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        TmsDiversionPage.chooseUOM().get(0).click();
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(40000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        Thread.sleep(3000);

    }

    @And("^Click Dispatch Management and Click GateIN and Select Shipment and Place Order for diversion dispatch$")
    public void click_Dispatch_Management_and_Click_GateIN_and_Select_Shipment_and_Place_Order_for_diversion_dispatch() throws Throwable {

        try {
            TmsDiversionPage.dispatchTab().click();
            TmsDiversionPage.inboundTab().click();
            driver.findElement(By.cssSelector("div[class*='dropdown-indicator']")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//div[text()='Order Code']")).click();
            Thread.sleep(3000);
            driver.findElement(By.cssSelector("input[placeholder='Search']")).sendKeys(orderCode);
            Thread.sleep(3000);
            driver.findElement(By.cssSelector("button.btn.mr-2.btn-gray")).click();
            Thread.sleep(3000);
            TmsDiversionPage.gateIN().click();
            TmsDiversionPage.checkBox().click();
            Thread.sleep(3000);
            TmsDiversionPage.blueBtn().click();
            TmsDiversionPage.vehicleNumber().sendKeys("LL00AB1" + Utils.Random());
            Thread.sleep(3000);
            driver.findElement(By.xpath("//span[text()='Create Vehicle']")).click();
            TmsDiversionPage.sourceType().click();
            Thread.sleep(2000);
            TmsDiversionPage.chooseSourceType().click();
            Thread.sleep(3000);
            TmsDiversionPage.selectAssets().click();
            TmsDiversionPage.chooseAssets().click();
            Thread.sleep(3000);
            TmsDiversionPage.blueBtns().get(2).click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @When("^Enter Vehicle Number, Driver Name, Driver Number and Place Order and Proceed for diversion dispatch$")
    public void enter_Vehicle_Number_Driver_Name_Driver_Number_and_Place_Order_and_Proceed_for_diversion_dispatch() throws Throwable {

        try {
            Thread.sleep(3000);
            TmsDiversionPage.driverName().sendKeys("Tamizh" + Utils.Random());
            TmsDiversionPage.driverNumber().sendKeys("9941392" + Utils.Random());
            Thread.sleep(5000);
            TmsDiversionPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            TmsDiversionPage.blueBtns().get(2).click();
            Thread.sleep(5000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.dispatchTab().click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//div[@class='MuiListItemText-root']//child::span[text()='Dispatch']")).click();
            Thread.sleep(3000);
            TmsDiversionPage.gateOUT().get(0).click();
            Thread.sleep(3000);
            TmsDiversionPage.dispatch().click();
            Thread.sleep(3000);
            TmsDiversionPage.checkBox().click();
            Thread.sleep(3000);
            TmsDiversionPage.blueBtns().get(1).click();
            Thread.sleep(3000);
            String code = TmsDiversionPage.successDispatch().getText();
            String codeWithBrackets = code.split(" ")[1];
            String removeBracket = codeWithBrackets.replace("(", "");
            newOrderCode = removeBracket.replace(")", "");
            System.out.println(newOrderCode);
            TmsDiversionPage.successBox().click();
            Thread.sleep(4000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click Diversion and Move to In Progress and Click Action and Approve for diversion dispatch$")
    public void click_Diversion_and_Move_to_In_Progress_and_Click_Action_and_Approve_for_diversion_dispatch() throws Throwable {

        try {
            Thread.sleep(7000);
            TmsDiversionPage.diversionTab().click();
            TmsDiversionPage.orangeBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.diversionFreight().sendKeys(orderCode);
            TmsDiversionPage.selectDiversionFreight().click();
            Thread.sleep(4000);
            TmsDiversionPage.blueBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.actionBtn().click();
            TmsDiversionPage.approveBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            TmsDiversionPage.inProgressBtn().click();
            TmsDiversionPage.proceedBtn().get(0).click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Create FO and Add Shipment and Confirm the Diversion Process and Placed Order for diversion dispatch$")
    public void create_FO_and_Add_Shipment_and_confirm_the_Diversion_Process_and_Placed_Order_for_diversion_dispatch() throws Throwable {

        try {
            Thread.sleep(3000);
            TmsDiversionPage.orangeBtn().click();
            TmsDiversionPage.selectFreight().click();
            TmsDiversionPage.chooseFreight().click();
            if (driver.getCurrentUrl().contains("live")) {
                TmsDiversionPage.selectLane().sendKeys("Air Temple-Jabalpur");
                TmsDiversionPage.chooseLane().click();
            } else {
                TmsDiversionPage.selectLane().sendKeys("Air Temple-Warehouse_Eureka");
                TmsDiversionPage.chooseLane().click();
            }
            TmsDiversionPage.selectTransporter().sendKeys("mittal");
            TmsDiversionPage.chooseTransporter().click();
            TmsDiversionPage.selectVehicle().click();
            TmsDiversionPage.chooseVehicle().click();
            TmsDiversionPage.lanePrice().sendKeys("2000");
            Thread.sleep(3000);
            TmsDiversionPage.blueBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.shipment().click();
            Thread.sleep(3000);
            TmsDiversionPage.placementDate().click();
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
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
            TmsDiversionPage.okDate().click();
            TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
            TmsDiversionPage.chooseMaterial().click();
            Thread.sleep(4000);
            TmsDiversionPage.selectUOM().get(3).click();
            Thread.sleep(3000);
            TmsDiversionPage.chooseUOM().get(0).click();
            TmsDiversionPage.chooseQuantity().sendKeys("12");
            Thread.sleep(3000);
            driver.findElement(By.cssSelector(".btn.btn-orange.mr-3")).click();
            Thread.sleep(2000);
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
                act = new Actions(driver);
                if (!text.equals("12")) {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                    act.dragAndDrop(src, tar).perform();
                } else {
                    WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                    act.dragAndDrop(src, tar).perform();
                }
            }
            TmsDiversionPage.okDate().click();
            driver.findElement(By.xpath("(//input[@placeholder='Enter LR Number'])[2]")).sendKeys("12345");
            Thread.sleep(1000);
            TmsDiversionPage.blueBtn().click();
            Thread.sleep(7000);
            TmsDiversionPage.blueBtns().get(0).click();
            Thread.sleep(3000);
            TmsDiversionPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(7000);
            TmsDiversionPage.blueBtns().get(0).click();
            Thread.sleep(6000);
            TmsDiversionPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(5000);
            TmsDiversionPage.blueBtns().get(0).click();
            Thread.sleep(7000);
            driver.findElement(By.xpath("(//*[local-name()='svg'])[18]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//input[@placeholder='Enter LR Number']")).sendKeys("ramtest");
            Thread.sleep(3000);
            TmsDiversionPage.blueBtns().get(1).click();
            Thread.sleep(5000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            String textValue = driver.findElement(By.xpath("(//td[@class='MuiTableCell-root MuiTableCell-body MuiTableCell-alignLeft'])[2]")).getText();
            newOrderCode2 = textValue.substring(0, 23);
            System.out.println(newOrderCode2);
            Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @When("^In Order Listing View the Status for diversion dispatch$")
    public void in_Order_Listing_View_the_Status_for_diversion_dispatch() throws Throwable {

        if (driver.getCurrentUrl().contains("live")) {
            //TmsDiversionPage.freightTab().click();
            driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        } else {
            driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        }
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(newOrderCode2);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        Thread.sleep(3000);
        TmsDiversionPage.detailsBtn().click();
        Thread.sleep(3000);

    }

    @And("^In Action Select Report Vehicle and Select Mark Delivered for diversion dispatch$")
    public void in_Action_Select_Report_Vehicle_and_Select_Mark_Delivered_for_diversion_dispatch() throws Throwable {

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            Thread.sleep(3000);
            TmsDiversionPage.actionButton().click();
            Thread.sleep(3000);
            TmsDiversionPage.reportVehicle().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.actionButton().click();
            Thread.sleep(3000);
            TmsDiversionPage.markDelivered().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Then("^Again Goto Action Select Report Vehicle and Select Mark Delivered Successfully for diversion dispatch$")
    public void again_Goto_Action_Select_Report_Vehicle_and_Select_Mark_Delivered_Successfully_for_diversion_dispatch() throws Throwable {

        try {
            driver.findElement(By.xpath("(//span[text()='Action'])[2]")).click();
            Thread.sleep(3000);
            TmsDiversionPage.reportVehicle().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("(//span[text()='Action'])[2]")).click();
            Thread.sleep(3000);
            TmsDiversionPage.markDelivered().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orangeOkBtn().click();
            Thread.sleep(3000);
            TmsDiversionPage.orderListTab().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
