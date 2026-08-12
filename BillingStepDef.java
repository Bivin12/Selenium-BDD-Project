package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.BillingPage;
import pageObjects.LogIn;
import resources.Constant;
import resources.LoadProperties;
import resources.base;

import java.time.Duration;
import java.util.List;

public class BillingStepDef extends base {

    String orderCode;
    JavascriptExecutor js;
    BillingPage billingPage;
    LogIn tmsLoginPage;

    @Given("^On TMS FreightOrders Go to OrderListing In that Filter the Order status Delivered$")
    public void on_TMS_FreightOrders_Go_to_OrderListing_In_that_Filter_the_Order_Status_Delivered() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if(base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            }
            else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        tmsLoginPage = new LogIn(driver);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        billingPage.orderListing().click();
        billingPage.filtersBtn().get(0).click();
        billingPage.selectOrderStatus().click();
        billingPage.chooseOrderStatus().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@placeholder='Enter Transporter Name']")).sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();
    }

    @Given("^Get the OrderCode Of the delivered one after that move onto freight payments$")
    public void get_the_OrderCode_Of_the_delivered_one_after_that_move_onto_freight_payments() throws Throwable {
        Thread.sleep(7000);
        orderCode = billingPage.getOrderCode().get(0).getText();
        System.out.println(orderCode);
        billingPage.freightPayments().click();
        billingPage.filterBtn().click();
        Thread.sleep(5000);
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();

    }

    @When("^On Freight Reconciliation Menu Apply Filter on that OrderCode and Upload a POD$")
    public void on_Freight_Reconciliation_Menu_Apply_Filter_on_that_OrderCode_and_Upload_a_POD() throws Throwable {

        billingPage.reconcileBill().click();
        Thread.sleep(2000);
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
        Thread.sleep(6000);
        billingPage.bluesBtn().get(1).click();
        Thread.sleep(10000);
        billingPage.orangeOkBtn().click();
    }

    @When("^Generate a Bill once the POD Uploaded Successfully and move on to FreightBilling$")
    public void generate_a_Bill_once_the_POD_Uploaded_Successfully_and_move_on_to_FreightBilling() throws Throwable {

        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Generate Bill']")).click();
        Thread.sleep(4000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[text()='Freight Billing']")).click();
    }

    @When("^Apply the Filter on OrderCode and View on the PendingBill status and LogOut on TMS$")
    public void apply_the_Filter_on_OrderCode_and_View_on_the_PendingBill_status_and_LogOut_on_TMS() throws Throwable {

        Thread.sleep(3000);
        billingPage.filterBtn().click();
        billingPage.enterOrderCode().sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        billingPage.TMSlogOutIcon().click();
        Thread.sleep(3000);
        billingPage.logOutOption().click();
        Thread.sleep(3000);
    }

    @When("^Go to partners and Login on it with partner's credentials after Go to Freight Billing on Freight Payments$")
    public void go_to_partners_and_Login_on_it_with_partner_s_credentials_after_Go_to_Freight_Billing_on_Freight_Payments() throws Throwable {
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            Thread.sleep(3000);
            WebElement loginPMS = driver.findElement(By.xpath("//a[contains(text(),'Login')]"));
            javaScriptClick(loginPMS);
            System.out.println("Prod");
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if(driver.getCurrentUrl().contains("live")){
            driver.navigate().to("https://partners.gobolt.live/");
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        }else if (driver.getCurrentUrl().contains("tech")){
            driver.navigate().to("https://partners.gobolt.tech/");
            billingPage.partnerLogin().click();
            billingPage.userName().sendKeys("testys@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        else {
            driver.navigate().to("https://partners.gobolt.site/");
            billingPage.partnerLogin().click();
            billingPage.userName().sendKeys("testuh@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        Thread.sleep(5000);
        billingPage.logIn().click();
        Thread.sleep(5000);
        javaScriptClick(billingPage.PMS());
        Thread.sleep(4000);
        driver.findElement(By.xpath("//span[text()='Payments']")).click();
        billingPage.freightBillingOnPartners().click();
    }

    @When("^view on that order and Dispute it and fill the reasons to submit and after view the disputed status$")
    public void view_on_that_order_and_Dispute_it_and_fill_the_reasons_to_submit_and_after_view_the_disputed_status() throws Throwable {

        billingPage.filterBtn().click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("input[placeholder='Enter order code']")).sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        javaScriptClick(billingPage.viewOnOrder());
        Thread.sleep(5000);
        billingPage.orangeBtn().click();
        Thread.sleep(6000);
        billingPage.selectReasonsForDispute().get(0).click();
        driver.findElements(By.xpath("//div[starts-with(text(),'SHP')]")).get(1).click();
        driver.findElement(By.xpath("//div[text()='Select Dispute Reason']")).click();
        billingPage.chooseReason().click();
        billingPage.disputeComments().sendKeys("Extra Charges");
        billingPage.bluesBtn().get(1).click();
        billingPage.orangeOkBtn().click();
        billingPage.disputed().click();
    }

    @When("^LogOut On Partners and Back to LogOn to TMS and Edit the order and Update the Bill and to Resolve it$")
    public void logout_On_Partners_and_Back_to_LogOn_to_TMS_and_Edit_the_order_and_Update_the_Bill_and_to_Resolve_it() throws Throwable {

        Thread.sleep(3000);
        billingPage.partnerLogOutIcon().click();
        Thread.sleep(3000);
        billingPage.TMSLogout().click();
        if (driver.getCurrentUrl().contains("live")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamizh");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("site")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamil.s");
            billingPage.passWord().sendKeys("Test@123");
        } else if(driver.getCurrentUrl().contains("tech")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamizh1");
            billingPage.passWord().sendKeys("Test@123");
        }
        else {
            driver.navigate().to("https://tms.gobolt.ai/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
        }
        billingPage.logIn().click();
        Thread.sleep(5000);
        WebElement TMS = driver.findElement(By.xpath("//*[text()='Transport Management Solution']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()", TMS);
        billingPage.freightPayments().click();
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        billingPage.enterOrderCode().sendKeys(orderCode);
        Thread.sleep(3000);
        billingPage.applyFilterBtn().click();
        billingPage.disputed().click();
        billingPage.viewOnOrder().click();
        Thread.sleep(5000);
        billingPage.orangesBtn().get(0).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("(//input[@placeholder='0.00'])[2]")).sendKeys("100");
        Thread.sleep(3000);
        billingPage.blueBtn().click();
        Thread.sleep(3000);
        billingPage.orangeOkBtn().click();
        Thread.sleep(4000);
        billingPage.mBlueBtn().click();
        billingPage.orangeOkBtn().click();
    }

    @Then("^Again LogOut On TMS and LogOn To to Partners and Accept the Bill and LogOut$")
    public void again_LogOut_On_TMS_and_LogOn_To_to_Partners_and_Accept_the_Bill_and_LogOut() throws Throwable {

        billingPage.TMSlogOutIcon().click();
        billingPage.logOutOption().click();
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            System.out.println("Prod");
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if(driver.getCurrentUrl().contains("live")){
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("priyankatestcourier@gmail.com");
            billingPage.passWord().sendKeys("Test@123");
        } else if (driver.getCurrentUrl().contains("tech")){
            driver.navigate().to("https://partners.gobolt.tech/");
            billingPage.partnerLogin().click();
            billingPage.userName().sendKeys("testys@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        else{
            driver.navigate().to("https://partners.gobolt.site/");
            Thread.sleep(3000);
            billingPage.partnerLogin().click();
            billingPage.userName().sendKeys("testuh@mail.com");
            billingPage.passWord().sendKeys("Test@123");
        }
        billingPage.logIn().click();
        Thread.sleep(6000);
        WebElement pms = driver.findElement(By.xpath("//*[text()='Partner Management Solution']"));

        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
        w.until(ExpectedConditions.visibilityOf(pms));
        w.until(ExpectedConditions.elementToBeClickable(pms)).click();
        Thread.sleep(3000);
        if(driver.getCurrentUrl().contains("site")) {
            driver.findElement(By.xpath("//span[text()='Payments']")).click();
        }
        else {
            WebElement freightPay = driver.findElement(By.xpath("//span[text()='Payments']"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click()", freightPay);
        }
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        driver.findElement(By.cssSelector("input[placeholder='Enter order code']")).sendKeys(orderCode);
        billingPage.applyFilterBtn().click();
        Thread.sleep(3000);
        billingPage.viewOnOrder().click();
        Thread.sleep(3000);
        billingPage.mBlueBtn().click();
        billingPage.orangeOkBtn().click();
    }

    @Then("Back To TMS and Verify the accept status and add approvers and goto awaiting approval and click ThreeDot and choose Bulk Approve")
    public void Back_To_TMS_and_Verify_the_accept_status_and_add_approvers_and_goto_awaiting_approval_and_click_ThreeDot_and_choose_Bulk_Approve() throws Throwable {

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
        } else if(driver.getCurrentUrl().contains("tech")) {
            billingPage.TMSLoginOptions().click();
            Thread.sleep(3000);
            billingPage.userName().sendKeys("tamizh1");
            billingPage.passWord().sendKeys("Test@123");
        }
        else {
            driver.navigate().to("https://tms.gobolt.ai/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(5000);
            billingPage.userName().sendKeys("tamilgobolt");
            billingPage.passWord().sendKeys("Tamil@123#");
        }
        billingPage.logIn().click();
        Thread.sleep(3000);
        WebElement TMS = driver.findElement(By.xpath("//*[text()='Transport Management Solution']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()", TMS);
        billingPage.freightPayments().click();
        billingPage.freightBillingOnPartners().click();
        billingPage.filterBtn().click();
        Thread.sleep(3000);
        billingPage.enterOrderCode().click();
        driver.switchTo().activeElement().sendKeys(orderCode + Keys.ENTER);
        billingPage.applyFilterBtn().click();
        billingPage.accepted().click();
        billingPage.viewOnOrder().click();
        Thread.sleep(9000);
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
        Thread.sleep(3000);
        billingPage.freightBillingOnPartners().click();
        Thread.sleep(3000);
        billingPage.awaitingApproval().click();
        driver.findElements(By.cssSelector("button.btn.btn-orange")).get(0).click();
        driver.findElement(By.xpath("//input[@placeholder='Enter Order Code']")).sendKeys(orderCode);
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button.btn.btn-blue.w-100")).click();
        billingPage.orangeIconBtn().click();
        billingPage.bulkApprove().click();
        billingPage.checkBox().click();
        billingPage.bulkBlue().click();
        Thread.sleep(5000);
        billingPage.orangesBtn().get(1).click();
        Thread.sleep(5000);
        javaScriptClick(billingPage.orangeOkBtn());
        Thread.sleep(5000);
        billingPage.bulkBack().click();
        Thread.sleep(5000);
        billingPage.approved().click();
    }

    @Then("^Verify the approved status and Pay the Bill$")
    public void verify_the_approved_status_and_Pay_the_Bill() throws Throwable {

        billingPage.checkBox().click();
        Thread.sleep(5000);
        billingPage.bulkBlue().click();
        Thread.sleep(5000);
        billingPage.bluesBtn().get(1).click();
        Thread.sleep(5000);
        billingPage.orangeOkBtn().click();
        driver.quit();
    }
}