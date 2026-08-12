package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import pageObjects.FreightOrderNewPage;
import pageObjects.PeriodicBillingPage;
import pageObjects.PeriodicGenerateBillPage;
import pageObjects.SODOPartnerPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class GenerateBillingStep extends base {

    FreightOrderNewPage freightOrderNewPage;
    PeriodicBillingPage periodicBillingPage;
    PeriodicGenerateBillPage periodicGenerateBillPage;
    SODOPartnerPage soTestPage;

    public static String orderCodeFtl;

    public GenerateBillingStep() {
        freightOrderNewPage = new FreightOrderNewPage(driver);
    }

    @Given("^Click on payments click on freight reconciliation then upload POD for single lane$")
    public void click_on_payments_click_on_freight_reconciliation_then_upload_POD_for_single_lane() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userLiveCustom, Constant.passLiveCustom);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTechCustom, Constant.passTechCustom);
            } else {
                browser("chrome", Constant.userSiteCustom, Constant.passSiteCustom);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        periodicGenerateBillPage = new PeriodicGenerateBillPage(driver);
        periodicBillingPage = new PeriodicBillingPage(driver);
        soTestPage = new SODOPartnerPage(driver);
        Thread.sleep(2000);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.reconcilTab2().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.reconcilBillIcon2().click();
        Thread.sleep(5000);
    }

    @And("^Click on payment click on freight reconciliation and update for single lane$")
    public void click_on_payment_click_on_freight_reconciliation_and_update_for_single_lane() throws Throwable {

        periodicBillingPage.reconcilFilter().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.podStatusField().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.pendingStatus().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.applyFilterPeriodic().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.updatePeriodic().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.podOrangeBtn().click();
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.uploadPOD().click();
        Utils.waitForSeconds(driver, 2);
        periodicBillingPage.uploadFile().sendKeys(System.getProperty("user.dir") + "/resources/POD.png");
        Utils.waitForSeconds(driver, 1);
        periodicBillingPage.saveBtn().click();
        Utils.waitForSeconds(driver, 6);
        periodicBillingPage.orangeOkBtn().click();
        Utils.waitForSeconds(driver, 1);
    }

    @When("^Click on generate bill and logout TMS$")
    public void click_on_generate_bill_and_logout_TMS() throws Throwable {

        periodicGenerateBillPage.generateBill().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        soTestPage.logOut().get(0).click();
        Thread.sleep(1000);
        soTestPage.logOut().get(1).click();
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("ai")) {
            Thread.sleep(3000);
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("test7878@mail.com");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("gargs@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        soTestPage.loginBtn().click();
        Thread.sleep(5000);
        javaScriptClick(soTestPage.PMS());
        Thread.sleep(4000);
    }

    @And("^Log in PMS view frieght billing and add approver (.+)$")
    public void log_in_PMS_view_frieght_billing_and_add_approver(String ship) throws Throwable {

        periodicGenerateBillPage.freightPaymentIcon().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.addReason().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.shipment().sendKeys(ship, Keys.TAB, Keys.TAB);
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("live")) {
            periodicGenerateBillPage.disputeReason().click();
            Thread.sleep(1000);
            periodicGenerateBillPage.loading().click();
            Thread.sleep(1000);
        } else {
            driver.findElement(By.xpath("//div[text()='Select Dispute Reason']")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//div[text()='Invalid Variable Freight Charge']")).click();
            Thread.sleep(1000);
        }
        periodicGenerateBillPage.comments().sendKeys("test");
        Thread.sleep(1000);
        periodicGenerateBillPage.submit().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);

    }

    @And("^Dispute the order logout from PMS then login TMS$")
    public void dispute_the_order_logout_from_PMS_then_login_TMS() throws Throwable {

        periodicGenerateBillPage.dispute().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.logInIconPartner().click();
        Utils.waitForSeconds(driver, 2);
        periodicGenerateBillPage.logOutPartner().click();
        Utils.waitForSeconds(driver, 3);
        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://auth.gobolt.live/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginLiv().click();
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInUserName().sendKeys("customlive@yopmail.com");
            Utils.waitForSeconds(driver, 2);
            periodicGenerateBillPage.tmsLogInPassword().sendKeys("Test@123");
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        } else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("sujata123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @And("^Click on freight billing in dispute mark resolved then logout TMS$")
    public void click_on_freight_billing_in_dispute_mark_resolved_then_logout_TMS() throws Throwable {

        Thread.sleep(8000);
        periodicGenerateBillPage.tmsImage().get(0).click();
        Utils.waitForSeconds(driver, 4);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.disputedHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.resolve().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
    }

    @And("^Login PMS accept the order now logout PMS again login TMS$")
    public void login_PMS_accept_the_order_now_logout_PMS_again_login_TMS() throws Throwable {

        soTestPage.logOut().get(0).click();
        Thread.sleep(1000);
        soTestPage.logOut().get(1).click();
        Thread.sleep(1000);
        if (driver.getCurrentUrl().contains("ai")) {
            driver.navigate().to("https://app.gobolt.partners/");
            driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("test7878@mail.com");
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Test@123");
        } else {
            driver.navigate().to("https://partners.gobolt.live/");
            Thread.sleep(3000);
            soTestPage.partnersLogin().click();
            Thread.sleep(3000);
            soTestPage.userName().sendKeys("gargs@yopmail.com");
            soTestPage.passWord().sendKeys("Test@123");
        }
        soTestPage.loginBtn().click();
        Thread.sleep(4000);
        javaScriptClick(soTestPage.PMS());
        Thread.sleep(1000);
        periodicGenerateBillPage.freightPaymentIcon().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.accept().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.logInIconPartner().click();
        Utils.waitForSeconds(driver, 2);
        periodicGenerateBillPage.logOutPartner().click();
        Utils.waitForSeconds(driver, 3);
        if (driver.getCurrentUrl().contains("live")) {
            driver.navigate().to("https://auth.gobolt.live/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginLiv().click();
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInUserName().sendKeys("customlive@yopmail.com");
            Utils.waitForSeconds(driver, 2);
            periodicGenerateBillPage.tmsLogInPassword().sendKeys("Test@123");
            Thread.sleep(3000);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        } else {
            driver.navigate().to("https://tms.gobolt.ai/");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogin().click();
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginUseNameProd().sendKeys("sujata123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLoginPasswordProd().sendKeys("Test@123");
            Utils.waitForSeconds(driver, 3);
            periodicGenerateBillPage.tmsLogInButton().click();
            Utils.waitForSeconds(driver, 3);
        }
    }

    @And("^Add approver for freight billing then approve the order single lane(.+), (.+)$")
    public void add_approver_for_freight_billing_then_approve_the_order_single_lane(String approver, String approver2) throws Throwable {

        Thread.sleep(7000);
        periodicGenerateBillPage.tmsImage().get(0).click();
        Thread.sleep(4000);
        periodicGenerateBillPage.paymentIconGen().click();
        Thread.sleep(2000);
        periodicGenerateBillPage.frtBill().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.acceptedHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.addApprover().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approvers().click();
        Thread.sleep(1000);
        if (driver.getCurrentUrl().contains("live")) {
            periodicGenerateBillPage.customLive().sendKeys(approver, Keys.TAB);
        } else {
            periodicGenerateBillPage.customLive().sendKeys(approver2, Keys.TAB);
        }
        Thread.sleep(2000);
        periodicGenerateBillPage.add().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.awaitingApproval().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approveBtn().click();
        Thread.sleep(3000);
        periodicGenerateBillPage.approveBtn().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.approveProceed().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
        Thread.sleep(1000);
    }

    @Then("^Click pay then check payment successfully done$")
    public void click_pay_then_check_payment_successfully_done() throws Throwable {

        periodicGenerateBillPage.approveHeader().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.checkbox().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.viewFrt().click();
        Thread.sleep(1000);
        periodicGenerateBillPage.pay().click();
        Thread.sleep(5000);
        periodicGenerateBillPage.okBtn().click();
    }
}