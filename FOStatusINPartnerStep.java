package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.*;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class FOStatusINPartnerStep extends base {

    FOStatusINPartnerPage foStatusINPartnerPage;
    TMSYMSDiversionPage TmsDiversionPage;
    MultipleShipmentPage Multipleshipmentpage;
    Actions act;
    String orderCode;
    String vehicleNumber;
    String newShipmentCode;
    TMSDiverWithOrWithoutPage TMSDiverwithorwithoutPage;
    BillingPage billingPage;

    @Given("Create FO next to add shipment and Raise the Order")
    public void create_fo_next_to_add_shipment_and_raise_the_order() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            }
            else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        foStatusINPartnerPage = new FOStatusINPartnerPage(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        Multipleshipmentpage = new MultipleShipmentPage(driver);
        TMSDiverwithorwithoutPage = new TMSDiverWithOrWithoutPage(driver);
        billingPage = new BillingPage(driver);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        TmsDiversionPage.selectFreight().click();
        TmsDiversionPage.chooseFreight().click();
        TmsDiversionPage.selectTransporter().sendKeys("priyanka test transporter");
        Thread.sleep(2000);
        TmsDiversionPage.chooseTransporter().click();
        Thread.sleep(2000);
        TmsDiversionPage.selectLane().sendKeys("noida1-amri");
        Thread.sleep(2000);
        TmsDiversionPage.chooseLane().click();
        TmsDiversionPage.selectVehicle().click();
        Thread.sleep(2000);
        if(driver.getCurrentUrl().contains("live")) {
            driver.findElement(By.xpath("//*[text()='TANKER']")).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("//*[text()='Tanker']")).click();
        }
        Thread.sleep(2000);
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
    }

    @Given("Get the Order Code and Got to Dispatch's Inbound Gate In and place the order")
    public void get_the_order_code_and_got_to_dispatch_s_inbound_gate_in_and_place_the_order() throws Throwable {
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(30000);
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        Multipleshipmentpage.orangeOkBtn().click();
        Thread.sleep(3000);
        TmsDiversionPage.dispatchTab().click();
        TmsDiversionPage.inboundTab().click();
        Multipleshipmentpage.mulShpDropDown().click();
        Thread.sleep(3000);
        Multipleshipmentpage.orderCode().click();
        Thread.sleep(3000);
        Multipleshipmentpage.searchOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        TMSDiverwithorwithoutPage.withOrWithoutSearch().click();
        Thread.sleep(3000);
        TmsDiversionPage.gateIN().click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[type='checkbox']")).click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        TmsDiversionPage.vehicleNumber().sendKeys("TN03AB" + Utils.Random());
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
        Thread.sleep(8000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(3000);
    }

    @When("Go to dispatch and Gate Out and start the trip and Dispatch it")
    public void go_to_dispatch_and_gate_out_and_start_the_trip_and_dispatch_it() throws Throwable {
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
        Thread.sleep(5000);
        TmsDiversionPage.successBox().click();
        Thread.sleep(4000);
    }

    @When("Go to FO order listing and get the vehicle number and shipmentcode code")
    public void go_to_fo_order_listing_and_get_the_vehicle_number_and_shipmentcode_code() throws Throwable {
        foStatusINPartnerPage.freightTab().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.orderListing().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.filterBtns().get(0).click();
        Thread.sleep(2000);
        foStatusINPartnerPage.orderCodeField().sendKeys(orderCode);
        Thread.sleep(2000);
        foStatusINPartnerPage.applyFilterBtn().click();
        foStatusINPartnerPage.viewDetailBtn().click();
        vehicleNumber = driver.findElement(By.xpath("//*[text()='Vehicle Number']//following::div/div[contains(text(),'TN')]")).getText();
        String shipmentCode = driver.findElement(By.xpath("//*[contains(text(),'SHP')]")).getText();
        String codeOnly = shipmentCode.split(":")[1];
        newShipmentCode = codeOnly.replace(" ", "");
    }

    @When("logout on TMS and LogOn to Partners In that Go to order management")
    public void logout_on_tms_and_log_on_to_partners_in_that_go_to_order_management() throws Throwable {
        Thread.sleep(3000);
        TmsDiversionPage.logOutTMS().get(0).click();
        TmsDiversionPage.logOutTMS().get(1).click();
        Thread.sleep(3000);

        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("testys@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://partners.gobolt.site/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("testuh@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            System.out.println("Prod");
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        TmsDiversionPage.logIn().click();
        Thread.sleep(3000);
        javaScriptClick(TmsDiversionPage.PMS());
        Thread.sleep(5000);
        TmsDiversionPage.PMSOptions().click();
        Thread.sleep(2000);
    }

    @When("Filter the vehicle on INTransit and LogOut On Partners and LogOn To TMS")
    public void filter_the_vehicle_on_in_transit_and_log_out_on_partners_and_log_on_to_tms() throws Throwable {
        foStatusINPartnerPage.inTransit().click();
        foStatusINPartnerPage.filterBtn().click();
        driver.findElement(By.cssSelector("input[placeholder='Enter Vehicle Number']")).sendKeys(vehicleNumber);
        foStatusINPartnerPage.applyFilterBtn().click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("span[class='text-truncate']")).click();
        TmsDiversionPage.PMSlogOut().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            Thread.sleep(3000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamizh");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            Thread.sleep(3000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamizh1");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            Thread.sleep(3000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamil.s");
            billingPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
        }
        TmsDiversionPage.logIn().click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[text()='Transport Management Solution']")).click();
    }

    @Then("Deliver the order and back to Partner's order management")
    public void deliver_the_order_and_back_to_partner_s_order_management() throws Throwable {
        foStatusINPartnerPage.freightTab().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.orderListing().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.filterBtns().get(0).click();
        Thread.sleep(2000);
        foStatusINPartnerPage.orderCodeField().sendKeys(orderCode);
        Thread.sleep(2000);
        foStatusINPartnerPage.applyFilterBtn().click();
        foStatusINPartnerPage.viewDetailBtn().click();
        foStatusINPartnerPage.actionBtn().click();
        foStatusINPartnerPage.reportVehicle().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.submitBtn().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.orangeOkBtn().click();
        foStatusINPartnerPage.actionBtn().click();
        foStatusINPartnerPage.markDelivered().click();
        Thread.sleep(2000);
        foStatusINPartnerPage.submitBtn().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.orangeOkBtn().click();
        Thread.sleep(3000);
        TmsDiversionPage.logOutTMS().get(0).click();
        TmsDiversionPage.logOutTMS().get(1).click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("testys@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            driver.navigate().to("https://partners.gobolt.site/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("testuh@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            System.out.println("Prod");
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        TmsDiversionPage.logIn().click();
        Thread.sleep(3000);
        javaScriptClick(TmsDiversionPage.PMS());
        Thread.sleep(5000);
        TmsDiversionPage.PMSOptions().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.shipmentTrack().click();
    }

    @Then("View Track status on shipment Tracking and see the Order completed status")
    public void view_track_status_on_shipment_tracking_and_see_the_order_completed_status() throws Throwable {
        Multipleshipmentpage.mulShpDropDown().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.shipmentCodeSearch().click();
        Thread.sleep(3000);
        Multipleshipmentpage.searchOrderCode().sendKeys(newShipmentCode);
        Thread.sleep(3000);
        TMSDiverwithorwithoutPage.withOrWithoutSearch().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.completeOrders().click();
        Multipleshipmentpage.mulShpDropDown().click();
        Thread.sleep(3000);
        foStatusINPartnerPage.orderCodeSearch().click();
        Thread.sleep(3000);
        Multipleshipmentpage.searchOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        TMSDiverwithorwithoutPage.withOrWithoutSearch().click();
        Thread.sleep(3000);
    }
}