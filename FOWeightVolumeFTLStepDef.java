package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.TMSYMSDiversionPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.time.Duration;

public class FOWeightVolumeFTLStepDef extends base {

    String orderCode;
    Actions act;
    TMSYMSDiversionPage TmsDiversionPage;

    @Given("Create FO With FTL")
    public void create_fo_with_ftl() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("live")) {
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
        } else if (driver.getCurrentUrl().contains("site")) {
            TmsDiversionPage.selectLane().sendKeys("Air Temple-Jabalpur");
            Thread.sleep(3000);
            TmsDiversionPage.chooseLane().click();
        } else if (driver.getCurrentUrl().contains("tech")) {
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
        Thread.sleep(5000);
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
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
        if (driver.getCurrentUrl().contains("tech")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
            TmsDiversionPage.chooseMaterial().click();
        } else if (driver.getCurrentUrl().contains("site")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
            TmsDiversionPage.chooseMaterial().click();
        } else {
            TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
            TmsDiversionPage.chooseMaterial().click();
        }
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        TmsDiversionPage.chooseUOM().get(0).click();
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(35000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
            Thread.sleep(3000);
        } else {
            driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
            Thread.sleep(3000);
        }
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(orderCode);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        TmsDiversionPage.detailsBtn().click();
        Thread.sleep(3000);
    }

    @When("Add One Shipment With Weight and Volume")
    public void add_one_shipment_with_weight_and_volume() throws InterruptedException {
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(1).click();
        TmsDiversionPage.placementDate().click();
        Thread.sleep(5000);
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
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
        driver.findElement(By.xpath("//input[@placeholder='Enter Volume']")).sendKeys("1000");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Enter Weight']")).sendKeys("1000");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("button.btn.btn-blue")).click();
        Thread.sleep(2000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(2000);
        Actions act = new Actions(driver);
        Thread.sleep(7000);
        act.moveToElement(driver.findElement(By.xpath("(//*[local-name()='svg'])[6]"))).perform();
        Thread.sleep(9000);
        act.moveToElement(driver.findElement(By.xpath("(//*[local-name()='svg'])[7]"))).perform();
    }

    @When("Place the Vehicle in Dispatch Inbound")
    public void place_the_vehicle_in_dispatch_inbound() throws InterruptedException {
        TmsDiversionPage.dispatchTab().click();
        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("tech")) {
            driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        }
        Thread.sleep(3000);
        TmsDiversionPage.inboundTab().click();
        driver.findElement(By.cssSelector("div[class*='dropdown-indicator']")).click();
        Thread.sleep(6000);
        driver.findElement(By.xpath("//div[text()='Order Code']")).click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("input[placeholder='Search']")).sendKeys(orderCode);
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button.btn.mr-2.btn-gray")).click();
        Thread.sleep(3000);
        TmsDiversionPage.gateIN().click();
        driver.findElements(By.xpath("//input[@type='checkbox']")).get(0).click();
        Thread.sleep(3000);
        driver.findElements(By.xpath("//input[@type='checkbox']")).get(1).click();
        TmsDiversionPage.blueBtn().click();
        TmsDiversionPage.vehicleNumber().sendKeys("TN04AB" + Utils.Random());
        Thread.sleep(3000);
        driver.findElements(By.cssSelector(".ok-btn")).get(1).click();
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
        Thread.sleep(5000);
        TmsDiversionPage.orangeOkBtn().click();
    }

    @Then("Verify the status in Order Listing for Weight and Volume Utilisation")
    public void verify_the_status_in_order_listing_for_weight_and_volume_utilisation() throws InterruptedException {
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(orderCode);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        TmsDiversionPage.detailsBtn().click();
        Thread.sleep(3000);
        act.moveToElement(driver.findElement(By.xpath("(//*[local-name()='svg'])[6]"))).perform();
        Thread.sleep(9000);
        act.moveToElement(driver.findElement(By.xpath("(//*[local-name()='svg'])[7]"))).perform();
        Thread.sleep(9000);
    }
}