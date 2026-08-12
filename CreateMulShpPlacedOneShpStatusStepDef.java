package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.BillingPage;
import pageObjects.MultipleShipmentPage;
import pageObjects.TMSYMSDiversionPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class CreateMulShpPlacedOneShpStatusStepDef extends base {

    String orderCode;
    TMSYMSDiversionPage TmsDiversionPage;
    MultipleShipmentPage Multipleshipmentpage;
    Actions act;
    String newOrderCode;
    BillingPage billingPage;

    @Given("Create FO With Multiple Shipments")
    public void create_fo_with_multiple_shipments() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userTwoProd, Constant.passTwoProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        billingPage = new BillingPage(driver);
        Multipleshipmentpage = new MultipleShipmentPage(driver);
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        TmsDiversionPage.selectFreight().click();
        TmsDiversionPage.chooseFreight().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            TmsDiversionPage.selectLane().sendKeys("noida1-am");
            TmsDiversionPage.chooseLane().click();
        } else {
            TmsDiversionPage.selectLane().sendKeys("noida1-am");
            TmsDiversionPage.chooseLane().click();
        }
        Thread.sleep(3000);
        TmsDiversionPage.selectTransporter().sendKeys("priyanka test");
        TmsDiversionPage.chooseTransporter().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectVehicle().click();
        Multipleshipmentpage.chooseVehicle().click();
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
        Thread.sleep(3000);
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.shipment().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("input[placeholder='Enter Placement Date']")).get(1).click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        AM = driver.findElement(By.xpath("//h6[.='AM']"));
        PM = driver.findElement(By.xpath("//h6[.='PM']"));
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
        Thread.sleep(3000);
        Multipleshipmentpage.selectMaterial().get(1).sendKeys("Decathalon_TShirts_Winter");
        Thread.sleep(3000);
        TmsDiversionPage.chooseMaterial().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectUOM().get(9).click();
        Thread.sleep(3000);
        TmsDiversionPage.chooseUOM().get(1).click();
        Thread.sleep(3000);
        Multipleshipmentpage.enterQuantity().get(3).sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.shipment().click();
        driver.findElements(By.cssSelector("input[placeholder='Enter Placement Date']")).get(2).click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement Am = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement Pm = driver.findElement(By.xpath("//h6[.='PM']"));
        if (Am.getAttribute("class").contains("toolbarBtnSelected")) {
            Pm.click();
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
        Thread.sleep(3000);
        Multipleshipmentpage.selectMaterial().get(2).sendKeys("Decathalon_TShirts_Winter");
        Thread.sleep(3000);
        TmsDiversionPage.chooseMaterial().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectUOM().get(14).click();
        Thread.sleep(3000);
        TmsDiversionPage.chooseUOM().get(2).click();
        Multipleshipmentpage.enterQuantity().get(5).sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(40000);
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        Multipleshipmentpage.orangeOkBtn().click();
        Thread.sleep(3000);
    }

    @When("Go to Dispatch and Place any one Shipment")
    public void go_to_dispatch_and_place_any_one_shipment() throws InterruptedException {
        TmsDiversionPage.dispatchTab().click();
        if (driver.getCurrentUrl().contains("tech")) {
            driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        }
        TmsDiversionPage.inboundTab().click();
        Thread.sleep(3000);
        Multipleshipmentpage.mulShpDropDown().click();
        Thread.sleep(6000);
        Multipleshipmentpage.orderCode().click();
        Thread.sleep(8000);
        Multipleshipmentpage.searchOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button.btn.mr-2.btn-gray")).click();
        Thread.sleep(3000);
        TmsDiversionPage.gateIN().click();
        Multipleshipmentpage.checkBox().get(0).click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        TmsDiversionPage.vehicleNumber().sendKeys("TN03AB" + Utils.Random());
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//button[@type='button'])[11]")).click();
        TmsDiversionPage.sourceType().click();
        Thread.sleep(2000);
        TmsDiversionPage.chooseSourceType().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectAssets().click();
        TmsDiversionPage.chooseAssets().click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        TmsDiversionPage.driverName().sendKeys("Tamizh" + Utils.Random());
        TmsDiversionPage.driverNumber().sendKeys("9941392" + Utils.Random());
        Thread.sleep(5000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(8000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(3000);
    }

    @Then("Verify the Order Status in FO Order Listing")
    public void verify_the_order_status_in_fo_order_listing() throws InterruptedException {
        driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        Multipleshipmentpage.orangesBtn().get(0).click();
        Thread.sleep(10000);
        Multipleshipmentpage.enterOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        Multipleshipmentpage.searchBtn().click();
        TmsDiversionPage.detailsBtn().click();
        Thread.sleep(3000);
    }
}