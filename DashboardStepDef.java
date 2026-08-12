package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import pageObjects.DashboardPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;
import java.util.Arrays;
import java.util.List;

public class DashboardStepDef extends base {

    DashboardPage dashboardPage;

    @Given("Click Planning management and Tracking and FreightPayment")
    public void click_planning_management_and_tracking_and_freight_payment() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        dashboardPage = new DashboardPage(driver);
        Thread.sleep(3000);
        dashboardPage.dashboard().click();

        List<String> li = Arrays.asList("Planning Management", "Tracking", "Freight Payment");
        for (int i = 0; i < li.size(); i++) {
            String dashboard = li.get(i);
            Thread.sleep(5000);
            driver.findElement(By.xpath("//h4[text()=" + "'" + dashboard + "'" + "]")).click();
            Thread.sleep(4000);
            dashboardPage.dashboard().click();
        }
    }

    @When("Click GateIn on Inbound in Dashboard")
    public void click_gate_in_on_inbound_in_dashboard() throws InterruptedException {
        Thread.sleep(2000);
        dashboardPage.gateInOut().click();
        Thread.sleep(3000);
        dashboardPage.dashboard().click();
    }

    @When("Click and Dispatch and Gate Out on Dashboard")
    public void click_and_dispatch_and_gate_out_on_dashboard() throws InterruptedException {
        Thread.sleep(2000);
        dashboardPage.dispatch().click();
        Thread.sleep(2000);
        dashboardPage.gateInOut().click();
        Thread.sleep(3000);
        dashboardPage.dashboard().click();
    }

    @Then("Click Delayed on dashboard")
    public void click_delayed_on_dashboard() throws InterruptedException {
        Thread.sleep(2000);
        dashboardPage.trackBtn().click();
        Thread.sleep(5000);
        dashboardPage.trackPopUp().get(0).click();
        Thread.sleep(3000);
        dashboardPage.dashboard().click();
        Thread.sleep(2000);
        dashboardPage.delayed().click();
        driver.quit();
    }
}