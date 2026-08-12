package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.BillingPage;
import pageObjects.LogIn;
import pageObjects.SODOPartnerPage;
import pageObjects.TMSYMSDiversionPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class FOFTLPTLStepDef extends base {
    LogIn tmsLoginPage;
    SODOPartnerPage soTestPage;
    String orderCode;
    BillingPage billingPage;
    TMSYMSDiversionPage TmsDiversionPage;
    Actions act;

    /* PTL FO */
    @Given("Create FO For PTL and LogOut TMS")
    public void create_fo_for_ptl_and_log_out_tms() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("chrome", Constant.userOneProd, Constant.passOneProd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        tmsLoginPage = new LogIn(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        soTestPage = new SODOPartnerPage(driver);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        TmsDiversionPage.selectFreight().click();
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
        TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
        TmsDiversionPage.chooseMaterial().click();
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        WebElement chooseUOM = TmsDiversionPage.chooseUOM().get(0);
        javaScriptClick(chooseUOM);
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(39000);
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        Thread.sleep(3000);
        TmsDiversionPage.logOutTMS().get(0).click();
        TmsDiversionPage.logOutTMS().get(1).click();
    }

    @When("Assign Vehicle in Partner and LogOut Partner")
    public void assign_vehicle_in_partner_and_log_out_partner() throws InterruptedException {
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            TmsDiversionPage.userName().sendKeys("priyankatestcourier@gmail.com");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(5000);
            TmsDiversionPage.PMSLogin().click();
            Thread.sleep(5000);
            TmsDiversionPage.userName().sendKeys("priyankatestcourier@gmail.com");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        }
        TmsDiversionPage.logIn().click();
        Thread.sleep(5000);
        javaScriptClick(TmsDiversionPage.PMS());
        Thread.sleep(5000);
        TmsDiversionPage.PMSOptions().click();
        Thread.sleep(10000);
        TmsDiversionPage.selectField().click();
        Thread.sleep(3000);
        TmsDiversionPage.orderCode().click();
        Thread.sleep(3000);
        TmsDiversionPage.searchField().sendKeys(orderCode);
        Thread.sleep(3000);
        TmsDiversionPage.searchIcon().click();
        TmsDiversionPage.viewBtn().click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[text()='Action']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[text()='Assign Vehicle']")).click();
        driver.findElements(By.cssSelector("button.btn.btn-blue")).get(1).click();
        TmsDiversionPage.YMSVehicleNumber().sendKeys("TN03AB" + Utils.Random());
        TmsDiversionPage.YMSDriverName().sendKeys("Tamizh" + Utils.Random());
        TmsDiversionPage.YMSDriverNumber().sendKeys("9940697" + Utils.Random());
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(20000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[text()='Priyanka test Transporter']")).click();
        TmsDiversionPage.PMSlogOut().click();
    }

    @Then("LogOn TMS and Place order and Deliver the Shipment")
    public void log_on_tms_and_place_order_and_deliver_the_shipment() throws InterruptedException {
        if (driver.getCurrentUrl().contains("live")) {
            TmsDiversionPage.TMSMainPage().get(0).click();
            Thread.sleep(3000);
            TmsDiversionPage.userName().sendKeys("tamizh");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://yms.gobolt.ai/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(5000);
            TmsDiversionPage.userName().sendKeys("tamilgobolt");
            TmsDiversionPage.passWord().sendKeys("Tamil@123#");
        }
        Thread.sleep(3000 );
        soTestPage.loginBtn().click();
        Thread.sleep(3000);
        soTestPage.enterTMS().click();
        Thread.sleep(3000);
        TmsDiversionPage.dispatchTab().click();
        TmsDiversionPage.inboundTab().click();
        Thread.sleep(3000);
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
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(5000);
        billingPage.orangeOkBtn().click();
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
        TmsDiversionPage.checkBox().click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(3000);
        TmsDiversionPage.successBox().click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(orderCode);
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
        Thread.sleep(3000);
    }

    /* FTL FO */
    @Given("Create FO For FTL and LogOut TMS")
    public void create_fo_for_ftl_and_log_out_tms() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            browser("chrome", Constant.userOneProd, Constant.passOneProd);
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        tmsLoginPage = new LogIn(driver);
        TmsDiversionPage = new TMSYMSDiversionPage(driver);
        soTestPage = new SODOPartnerPage(driver);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        TmsDiversionPage.selectFreight().click();
        driver.findElement(By.xpath("//div[text()='FTL']")).click();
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
        TmsDiversionPage.selectMaterial().sendKeys("Decathalon_TShirts_Winter");
        TmsDiversionPage.chooseMaterial().click();
        TmsDiversionPage.selectUOM().get(4).click();
        Thread.sleep(3000);
        WebElement chooseUOM = TmsDiversionPage.chooseUOM().get(0);
        javaScriptClick(chooseUOM);
        TmsDiversionPage.chooseQuantity().sendKeys("10");
        Thread.sleep(3000);
        TmsDiversionPage.blueBtn().click();
        Thread.sleep(39000);
        String code = TmsDiversionPage.successMsg().getText();
        String codeWithBrackets = code.split(" ")[2];
        String removeBracket = codeWithBrackets.replace("(", "");
        orderCode = removeBracket.replace(")", "");
        System.out.println(orderCode);
        Thread.sleep(5000);
        driver.findElement(By.cssSelector("button.btn.btn-orange.ok-btn")).click();
        Thread.sleep(3000);
        TmsDiversionPage.logOutTMS().get(0).click();
        TmsDiversionPage.logOutTMS().get(1).click();
    }

    @When("Assign Vehicle In Partner and LogOut")
    public void assign_vehicle_in_partner_and_log_out() throws InterruptedException {
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            TmsDiversionPage.userName().sendKeys("priyankatestcourier@gmail.com");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(5000);
            TmsDiversionPage.PMSLogin().click();
            Thread.sleep(5000);
            TmsDiversionPage.userName().sendKeys("priyankatestcourier@gmail.com");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        }
        TmsDiversionPage.logIn().click();
        Thread.sleep(5000);
        javaScriptClick(TmsDiversionPage.PMS());
        Thread.sleep(5000);
        TmsDiversionPage.PMSOptions().click();
        Thread.sleep(10000);
        TmsDiversionPage.selectField().click();
        Thread.sleep(3000);
        TmsDiversionPage.orderCode().click();
        Thread.sleep(3000);
        TmsDiversionPage.searchField().sendKeys(orderCode);
        Thread.sleep(3000);
        TmsDiversionPage.searchIcon().click();
        TmsDiversionPage.viewBtn().click();
        Thread.sleep(2000);
        driver.findElements(By.cssSelector("button.btn.btn-blue")).get(1).click();
        TmsDiversionPage.YMSVehicleNumber().sendKeys("TN03AB" + Utils.Random());
        TmsDiversionPage.YMSDriverName().sendKeys("Tamizh" + Utils.Random());
        TmsDiversionPage.YMSDriverNumber().sendKeys("9940697" + Utils.Random());
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(20000);
        TmsDiversionPage.orangeOkBtn().click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[text()='Priyanka test Transporter']")).click();
        TmsDiversionPage.PMSlogOut().click();
    }

    @Then("LogOn TMS and Place order and Dispatch and Deliver the Shipment")
    public void log_on_tms_and_place_order_and_dispatch_and_deliver_the_shipment() throws InterruptedException {
        if (driver.getCurrentUrl().contains("live")) {
            TmsDiversionPage.TMSMainPage().get(0).click();
            Thread.sleep(3000);
            TmsDiversionPage.userName().sendKeys("tamizh");
            TmsDiversionPage.passWord().sendKeys("Test@123");
        } else {
            driver.navigate().to("https://yms.gobolt.ai/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(5000);
            TmsDiversionPage.userName().sendKeys("tamilgobolt");
            TmsDiversionPage.passWord().sendKeys("Tamil@123#");
        }
        Thread.sleep(3000 );
        soTestPage.loginBtn().click();
        Thread.sleep(3000);
        soTestPage.enterTMS().click();
        Thread.sleep(3000);
        TmsDiversionPage.dispatchTab().click();
        TmsDiversionPage.inboundTab().click();
        Thread.sleep(3000);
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
        driver.findElements(By.cssSelector("button.btn.btn-orange.ok-btn")).get(1).click();
        TmsDiversionPage.sourceType().click();
        Thread.sleep(2000);
        javaScriptClick(TmsDiversionPage.chooseSourceType());
        Thread.sleep(3000);
        TmsDiversionPage.selectAssets().click();
        TmsDiversionPage.chooseAssets().click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(5000);
        TmsDiversionPage.blueBtns().get(2).click();
        Thread.sleep(5000);
        billingPage.orangeOkBtn().click();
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
        TmsDiversionPage.checkBox().click();
        Thread.sleep(3000);
        TmsDiversionPage.blueBtns().get(1).click();
        Thread.sleep(3000);
        TmsDiversionPage.successBox().click();
        Thread.sleep(4000);
        driver.findElement(By.cssSelector("ul[class^='MuiList-root MuiList-padding']>div:nth-of-type(7)")).click();
        Thread.sleep(3000);
        TmsDiversionPage.orderListTab().click();
        Thread.sleep(3000);
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        Utils.waitForSeconds(driver, 2);
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(orderCode);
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
        Thread.sleep(3000);
    }
}