package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import pageObjects.BillingPage;
import pageObjects.LogIn;
import pageObjects.TMSYMSDiversionPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;
import java.time.Duration;
import java.util.List;

public class BillPercentCalStepDef extends base {

    LogIn tmsLoginPage;
    BillingPage billingPage;
    TMSYMSDiversionPage TmsDiversionPage;
    Actions act;
    String orderCode;
    String newOrderCode;
    JavascriptExecutor js;


    @Given("On TMS Freight Create Raise Order and Add Shipment and Raise Order")
    public void on_tms_freight_create_raise_order_and_add_shipment_and_raise_order() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev2, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            }
            else browser("chrome", Constant.userSite, Constant.passSite);
        }catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        tmsLoginPage = new LogIn(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        TmsDiversionPage.selectFreight().click();
        TmsDiversionPage.chooseFreight().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectLane().sendKeys("Noida1-amritsar1");
        TmsDiversionPage.chooseLane().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectTransporter().sendKeys("Priyanka test Transporter");
        TmsDiversionPage.chooseTransporter().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectVehicle().click();
        driver.findElement(By.xpath("//*[text()='Tanker']")).click();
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

        if(driver.getCurrentUrl().contains("site")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
        } else if (driver.getCurrentUrl().contains("tech")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
        } else {
            TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
        }
        TmsDiversionPage.chooseMaterial().click();
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        WebElement chooseUOM = TmsDiversionPage.chooseUOM().get(0);
        javaScriptClick(chooseUOM);
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(37000);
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

    @Given("Click Dispatch Management Inbound and Click GateIN")
    public void click_dispatch_management_inbound_and_click_gate_in() throws Throwable {

        TmsDiversionPage.dispatchTab().click();
        TmsDiversionPage.inboundTab().click();
        Thread.sleep(2000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(4000);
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
    }

    @When("Enter Vehicle Number, Driver Name, Driver Number and Place Order")
    public void enter_vehicle_number_driver_name_driver_number_and_place_order() throws Throwable {

        TmsDiversionPage.vehicleNumber().sendKeys("TN03AB" + Utils.Random());
        Thread.sleep(3000);
        driver.findElements(By.cssSelector(".ok-btn")).get(1).click();
        TmsDiversionPage.sourceType().click();
        Thread.sleep(2000);
        javaScriptClick(TmsDiversionPage.chooseSourceType());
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

    @When("GoTo Dispatch tab and Click Dispatch and Add Invoice value and No of Packages in Shipment")
    public void go_to_dispatch_tab_and_click_dispatch_and_add_invoice_value_and_no_of_packages_in_shipment() throws Throwable {

        Thread.sleep(3000);
        TmsDiversionPage.dispatchTab().click();
        Thread.sleep(5000);
        driver.findElements(By.xpath("//span[text()='Dispatch']")).get(1).click();
        Thread.sleep(3000);
        TmsDiversionPage.gateOUT().get(0).click();
        Thread.sleep(3000);
        TmsDiversionPage.dispatch().click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("(//*[local-name()='svg'])[12]")).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter Invoice Value']")).sendKeys("3");
        driver.findElement(By.xpath("//input[@placeholder='Enter Number of Packages']")).sendKeys("5");

    }

    @When("Start Trip and Dispatched")
    public void start_trip_and_dispatched() throws Throwable {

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
    }

    @When("In Freight Tab, Click Order Listing and Report Vehicle and Mark as Delivered in Action")
    public void in_freight_tab_click_order_listing_and_report_vehicle_and_mark_as_delivered_in_action() throws Throwable {

        driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(newOrderCode);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        Thread.sleep(4000);
        TmsDiversionPage.detailsBtn().click();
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
        TmsDiversionPage.orderListTab().click();

    }

    @When("Click Freight Payment and Generate TMS Bill in Freight Reconciliation")
    public void click_freight_payment_and_generate_tms_bill_in_freight_reconciliation() throws Throwable {

        billingPage.filtersBtn().get(0).click();
        billingPage.selectOrderStatus().click();
        WebElement chooseStatus = billingPage.chooseOrderStatus();
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", chooseStatus);
        chooseStatus.click();
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();
        billingPage.filtersBtn().get(0).click();
        Thread.sleep(3000);
        WebElement transporterName = billingPage.transporterNameSearch();
        js.executeScript("arguments[0].scrollIntoView()", transporterName);
        transporterName.sendKeys("priyanka");
        List<WebElement> transporters = billingPage.chooseTransporter();
        for (WebElement trans : transporters) {
            if (trans.getText().contains("test Transporter")) {
                trans.click();
                break;
            }
        }
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();

    }

    @When("LogOut from TMS and LogOn to Partners and Accept the Bill in Partners")
    public void log_out_from_tms_and_log_on_to_partners_and_accept_the_bill_in_partners() throws Throwable {

        Thread.sleep(3000);
        orderCode = billingPage.getOrderCode().get(0).getText();
        System.out.println(orderCode);
        billingPage.freightPayments().click();
        billingPage.filterBtn().click();
        Thread.sleep(5000);
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(3000);
        billingPage.reconcileBill().click();
        Thread.sleep(5000);
        billingPage.orangeIconBtn().click();
        Thread.sleep(3000);
        billingPage.uploadPOD().click();
        try {
            if (driver.findElement(By.xpath("//span[text()='Proceed']")).isDisplayed()) {
                Thread.sleep(3000);
                driver.findElement(By.xpath("//span[text()='Proceed']")).click();
            }
        } catch (NoSuchElementException e) {

        }
        billingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Thread.sleep(3000);
        billingPage.bluesBtn().get(1).click();
        Thread.sleep(15000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(3000);
        WebElement generateBill = billingPage.blueBtn();
        js.executeScript("arguments[0].scrollIntoView()", generateBill);
        generateBill.click();
        Thread.sleep(9000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("//*[text()='Freight Billing']")).click();
        Thread.sleep(3000);
        billingPage.filterBtn().click();
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        billingPage.TMSlogOutIcon().click();
        billingPage.logOutOption().click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            System.out.println("Prod");
        } else if(driver.getCurrentUrl().contains("live")){
            driver.navigate().to("https://partners.gobolt.live/");
            billingPage.partnerLogin().click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            billingPage.partnerLogin().click();
        } else {
            driver.navigate().to("https://partners.gobolt.site/");
            billingPage.partnerLogin().click();
        }
        Thread.sleep(5000);
        billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
        billingPage.passWord().sendKeys("Test@123");
        billingPage.logIn().click();
        Thread.sleep(3000);
        javaScriptClick(billingPage.PMSOnPartners());
        Thread.sleep(3000);
        billingPage.freightPaymentsOnPartners().get(0).click();
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        driver.findElement(By.cssSelector("input[placeholder='Enter order code']")).sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(5000);
        billingPage.viewOnOrder().click();
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-blue.mr-2")).click();
        Thread.sleep(3000);
        billingPage.orangeOkBtn().click();

    }

    @When("LogOut from Partners and LogOn to TMS")
    public void log_out_from_partners_and_log_on_to_tms() throws Throwable {

        billingPage.partnerLogOutIcon().click();
        Thread.sleep(3000);
        billingPage.TMSLogout().click();
        if (driver.getCurrentUrl().contains("live")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamizh");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamil.s");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamizh1");
            billingPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://tms.gobolt.ai/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
        }
        billingPage.logIn().click();
        Thread.sleep(3000);
        javaScriptClick(billingPage.TMS());
        billingPage.freightPayments().click();
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        Thread.sleep(3000);
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(4000);
        billingPage.accepted().click();
        Thread.sleep(4000);
    }

    @Then("Add Approvers and Check the Bill Percentage in Awaiting Approval")
    public void add_approvers_and_check_the_bill_percentage_in_awaiting_approval() throws Throwable {
        Thread.sleep(4000);
        billingPage.viewOnOrder().click();
        Thread.sleep(5000);
        billingPage.orangeBtn().click();
        Thread.sleep(4000);
        billingPage.selectApprovers().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            driver.switchTo().activeElement().sendKeys("tamizh" + Keys.ENTER);
            Thread.sleep(3000);
        } else {
            driver.switchTo().activeElement().sendKeys("tamil" + Keys.ENTER);
            Thread.sleep(3000);
        }
        billingPage.blueBtn().click();
        Thread.sleep(3000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(4000);
        billingPage.awaitingApproval().click();
        driver.quit();
    }

    /* PTL */

    @Given("TMS Freight Create Raise Order and Add to Shipment and Raise the Order")
    public void tms_freight_create_raise_order_and_add_to_shipment_and_raise_the_order() throws InterruptedException {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userFourProd, Constant.passFourProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            }
            else {
                browser("chrome", Constant.userSite, Constant.userSite);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        tmsLoginPage = new LogIn(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        /*TmsDiversionPage.selectFreight().click();
        driver.findElement(By.xpath("//div[text()='PTL']")).click();
        Thread.sleep(3000);
        TmsDiversionPage.selectLane().sendKeys("Noida1-amritsar1");
        TmsDiversionPage.chooseLane().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[text()='Select Transportation Mode']")).click();
        driver.findElement(By.xpath("//div[text()='Surface']")).click();
        Thread.sleep(3000);
        TmsDiversionPage.selectTransporter().sendKeys("Priyanka test Transporter");
        TmsDiversionPage.chooseTransporter().click();
        Thread.sleep(3000);
        TmsDiversionPage.lanePrice().sendKeys("2000");
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(3000);
        javaScriptClick(TmsDiversionPage.shipment());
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
        driver.findElement(By.xpath("//input[@placeholder='Enter Weight']")).sendKeys("1");
        if(driver.getCurrentUrl().contains("site")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
        } else if (driver.getCurrentUrl().contains("tech")) {
            TmsDiversionPage.selectMaterial().sendKeys("Cylinder");
        } else {
            TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
        }
        TmsDiversionPage.chooseMaterial().click();
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        WebElement chooseUOM = TmsDiversionPage.chooseUOM().get(0);
        javaScriptClick(chooseUOM);
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(36000);
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        Thread.sleep(3000);*/
    }

    @Given("On Dispatch Management click on Inbound and Click GateIN")
    public void on_dispatch_management_click_on_inbound_and_click_gate_in() throws InterruptedException {

        /*TmsDiversionPage.dispatchTab().click();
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
        TmsDiversionPage.blueBtn().click();*/
    }

    @When("Enter the details for create an vehicle and Place Order")
    public void enter_the_details_for_create_an_vehicle_and_place_order() throws InterruptedException {

        /*TmsDiversionPage.vehicleNumber().sendKeys("TN03AB" + Utils.Random());
        Thread.sleep(3000);
        TmsDiversionPage.orangeOkBtn().click();
        TmsDiversionPage.sourceType().click();
        Thread.sleep(2000);
        javaScriptClick(TmsDiversionPage.chooseSourceType());
        Thread.sleep(3000);
        TmsDiversionPage.selectAssets().click();
        TmsDiversionPage.chooseAssets().click();
        Thread.sleep(3000);
        TmsDiversionPage.selectVehicle().click();
        driver.findElement(By.xpath("//div[contains(text(),'LargeTruck')]")).click();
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
        billingPage.orangeOkBtn().click();*/
    }

    @When("GoTo Dispatch tab and Click Dispatch and Add Invoice value and No of Packages in Shipment after start the trip")
    public void go_to_dispatch_tab_and_click_dispatch_and_add_invoice_value_and_no_of_packages_in_shipment_after_start_the_trip() throws InterruptedException {

        /*Thread.sleep(3000);
        TmsDiversionPage.dispatchTab().click();
        Thread.sleep(4000);
        driver.findElements(By.xpath("//span[text()='Dispatch']")).get(1).click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("button.btn.btn-orange")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@placeholder='Enter Transporter Name']")).sendKeys("Priyanka test Transporter");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[contains(text(),'Priyanka')]")).click();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        Thread.sleep(2000);
        TmsDiversionPage.gateOUT().get(0).click();
        Thread.sleep(3000);
        TmsDiversionPage.dispatch().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//*[local-name()='svg'])[10]")).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter Invoice Value']")).sendKeys("3");
        driver.findElement(By.xpath("//input[@placeholder='Enter Number of Packages']")).sendKeys("5");
        Thread.sleep(2000);
        TmsDiversionPage.checkBox().click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(6000);
        String code = TmsDiversionPage.successDispatch().getText();
        String codeWithBrackets = code.split(" ")[1];
        String removeBracket = codeWithBrackets.replace("(", "");
        newOrderCode = removeBracket.replace(")", "");
        System.out.println(newOrderCode);
        TmsDiversionPage.successBox().click();
        Thread.sleep(4000);*/
    }

    @When("Click on Freight Tab, In that Click Order Listing and Report Vehicle and Mark as Delivered in Action")
    public void click_on_freight_tab_in_that_click_order_listing_and_report_vehicle_and_mark_as_delivered_in_action() throws InterruptedException {

        /*driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(newOrderCode);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        Thread.sleep(3000);
        TmsDiversionPage.detailsBtn().click();
        Thread.sleep(3000);
        TmsDiversionPage.actionButton().click();
        Thread.sleep(3000);
        TmsDiversionPage.reportVehicle().click();
        Thread.sleep(3000);
        TmsDiversionPage.orangeBtn().click();
        Thread.sleep(5000);
        javaScriptClick(TmsDiversionPage.orangeOkBtn());
        Thread.sleep(3000);
        TmsDiversionPage.actionButton().click();
        Thread.sleep(3000);
        TmsDiversionPage.markDelivered().click();
        Thread.sleep(3000);
        TmsDiversionPage.orangeBtn().click();
        Thread.sleep(7000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(3000);*/
        TmsDiversionPage.orderListTab().click();

    }

    @When("On Freight Payment Generate TMS Bill in Freight Reconciliation")
    public void on_freight_payment_generate_tms_bill_in_freight_reconciliation() throws InterruptedException {

        billingPage.filtersBtn().get(0).click();
        billingPage.selectOrderStatus().click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[text()='Delivered']")).click();
        Thread.sleep(2000);
        billingPage.applyFilterBtn().click();
        billingPage.filtersBtn().get(0).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Enter Transporter Name']")).sendKeys("Priyanka Test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();

    }

    @When("LogOut TMS and LogOn to Partners after accept the bill in partners and back to TMS")
    public void log_out_tms_and_log_on_to_partners_after_accept_the_bill_in_partners_and_back_to_tms() throws InterruptedException {

        Thread.sleep(3000);
        orderCode = billingPage.getOrderCode().get(0).getText();
        System.out.println(orderCode);
        billingPage.freightPayments().click();
        billingPage.filterBtn().click();
        Thread.sleep(5000);
        billingPage.enterOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();
        Thread.sleep(3000);
        billingPage.reconcileBill().click();
        Thread.sleep(5000);
        billingPage.orangeIconBtn().click();
        billingPage.uploadPOD().click();
        try {
            if (driver.findElement(By.xpath("//span[text()='Proceed']")).isDisplayed()) {
                Thread.sleep(3000);
                driver.findElement(By.xpath("//span[text()='Proceed']")).click();
            }
        } catch (NoSuchElementException e) {

        }
        billingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Thread.sleep(3000);
        billingPage.bluesBtn().get(1).click();
        Thread.sleep(15000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(3000);
        WebElement generateBill = billingPage.blueBtn();
        js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", generateBill);
        generateBill.click();
        Thread.sleep(13000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//div[@class='MuiListItemText-root']//child::span[.='Freight Billing']")).click();
        Thread.sleep(3000);
        billingPage.filterBtn().click();
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(3000);
        javaScriptClick(billingPage.TMSlogOutIcon());
        billingPage.logOutOption().click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            System.out.println("Prod");
        } else if(driver.getCurrentUrl().contains("live")){
            driver.navigate().to("https://partners.gobolt.live/");
            billingPage.partnerLogin().click();
        } else if (driver.getCurrentUrl().contains("tech")) {
            driver.navigate().to("https://partners.gobolt.tech/");
            billingPage.partnerLogin().click();
        } else {
            driver.navigate().to("https://partners.gobolt.site/");
            billingPage.partnerLogin().click();
        }
        Thread.sleep(5000);
        billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
        billingPage.passWord().sendKeys("Test@123");
        billingPage.logIn().click();
        Thread.sleep(7000);
        billingPage.PMSOnPartners().click();
        Thread.sleep(3000);
        billingPage.freightPaymentsOnPartners().get(0).click();
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder='Enter order code']")).sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(5000);
        javaScriptClick(billingPage.viewOnOrder());
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("button.btn.btn-blue.mr-2")).click();
        Thread.sleep(4000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(4000);
        billingPage.partnerLogOutIcon().click();
        Thread.sleep(3000);
        billingPage.TMSLogout().click();
        if (driver.getCurrentUrl().contains("live")) {
            Thread.sleep(2000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamizh");
            billingPage.passWord().sendKeys("Test@123");
        } else if(driver.getCurrentUrl().contains("site")) {
            Thread.sleep(2000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamil.s");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")) {
            Thread.sleep(2000);
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamizh1");
            billingPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Thread.sleep(5000);
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
        }
        billingPage.logIn().click();
        Thread.sleep(5000);
        billingPage.TMS().click();
        billingPage.freightPayments().click();
        billingPage.freightBillingOnPartners().click();
        Thread.sleep(3000);
        billingPage.filterBtn().click();
        Thread.sleep(3000);
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(4000);
        billingPage.accepted().click();
    }

    @Then("Adding Approvers and verify the Bill Percentage in Awaiting Approval")
    public void adding_approvers_and_verify_the_bill_percentage_in_awaiting_approval() throws InterruptedException {

        billingPage.viewOnOrder().click();
        Thread.sleep(5000);
        billingPage.orangeBtn().click();
        Thread.sleep(4000);
        billingPage.selectApprovers().click();
        Thread.sleep(3000);
        if (driver.getCurrentUrl().contains("live")) {
            driver.switchTo().activeElement().sendKeys("tamizh" + Keys.ENTER);
            Thread.sleep(3000);
        } else {
            driver.switchTo().activeElement().sendKeys("tamil" + Keys.ENTER);
            Thread.sleep(3000);
        }
        billingPage.blueBtn().click();
        Thread.sleep(3000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(4000);
        driver.findElement(By.xpath("//div[@class='MuiListItemText-root']//child::span[text()='Freight Reconciliation']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@class='MuiListItemText-root']//child::span[text()='Freight Billing']")).click();
        Thread.sleep(2000);
        billingPage.awaitingApproval().click();
        driver.quit();
    }
}