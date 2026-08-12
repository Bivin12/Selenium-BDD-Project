package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.junit.Cucumber;
import org.checkerframework.checker.units.qual.K;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.AnalyticsPage;
import pageObjects.VehicleChangePage;
import resources.*;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RunWith(Cucumber.class)
public class AnalyticsStepDef extends base {

    AnalyticsPage analyticsPage;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public AnalyticsStepDef() throws IOException, InterruptedException {

        analyticsPage = new AnalyticsPage(driver);
    }

    @Given("^Click on analytics open the page$")
    public void click_on_analytics_open_the_page() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        analyticsPage = new AnalyticsPage(driver);
        Utils.waitForSeconds(driver, 7);
        driver.manage().window().maximize();
        analyticsPage.analyticsTab().click();
        Utils.waitForSeconds(driver, 2);
    }

    @And("^Click on placement efficieny click on filter and download csv (.+), (.+)$")
    public void click_on_placement_efficiency_click_on_filter_and_download_csv(String transporter, String searchLane) throws Throwable {


        try {
            driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
            Thread.sleep(2000);
            driver.manage().window().maximize();
            Thread.sleep(2000);
            Actions act = new Actions(driver);
            act.sendKeys(Keys.PAGE_UP).build().perform();
            analyticsPage.placementEfficiency().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.fromDate().click();
            analyticsPage.dateOk().click();
            analyticsPage.toDate().click();
            analyticsPage.dateOk().click();
            Thread.sleep(2000);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.transportForAnalytics().sendKeys(transporter);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.laneForAnalytics().sendKeys(searchLane);
            List<WebElement> opt = analyticsPage.laneSuggestForAnalytics();
            for (WebElement au : opt) {
                String txt = au.getText();
                if (txt.equals("Noida1-amritsar1")) {
                    au.click();
                    Utils.waitForSeconds(driver, 3);
                    break;
                }
            }
            analyticsPage.destinationForPlacement().sendKeys("amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Thread.sleep(2000);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 15);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on in Transit efficieny click on filter and download csv(.+), (.+)$")
    public void click_on_in_transit_efficiency_click_on_filter_and_download_csv(String transporter2, String destination2) throws Throwable {


        try {
            analyticsPage.analyticsTab().click();
            analyticsPage.inTransitEfficiency().click();
            Utils.waitForSeconds(driver, 5);
            JavascriptExecutor js = (JavascriptExecutor)driver;
            js.executeScript("window.scrollBy(0,70)");
            Thread.sleep(3000);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 5);
            analyticsPage.transportForAnalytics().sendKeys("Priyanka test Transporter");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            analyticsPage.destinationForTransit().sendKeys("amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 5);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 15);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click in Ontime despatch report click on filter and download csv (.+), (.+)$")
    public void click_on_ontime_dispatch_report_click_on_filter_and_download_csv(String transporter3, String destination3) throws Throwable {


        try {
            analyticsPage.onTimeDispatchReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.transportForOnTimeDispatch().sendKeys("Priyanka test Transporter");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.originForOnTimeDispatch().sendKeys("Noida1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @And("^Click on shortage damage report click on filter and download csv (.+), (.+)$")
    public void click_on_shortage_damage_report_click_on_filter_and_download_csv(String transporter4, String destination4) throws Throwable {

        try {
            analyticsPage.shortageDamageReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.transportForShortageDamageReport().sendKeys("Priyanka test Transporter");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.destinationForShortageDamageReport().sendKeys("amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on forward tracking click on filter and download csv (.+), (.+)$")
    public void click_on_forward_tracking_click_on_filter_and_download_csv(String transporter5, String searchLane2) throws Throwable {


        try {
            analyticsPage.forwardTracking().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.transportForForwardTracking().sendKeys("Testing QA Transporter");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.searchLaneForForwardTracking().sendKeys("Damtal-Bangalore");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on vehicle placement report click on filter and download csv (.+), (.+)$")
    public void click_on_vehicle_placement_report_click_on_filter_and_download_csv(String transporter6, String searchLane3) throws Throwable {


        try {
            analyticsPage.vehiclePlacementReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.transportNameForVehiclePlacement().sendKeys(transporter6);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            analyticsPage.laneForVehiclePlacement().sendKeys("Noida1-amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click on loadability report click on filter and download csv (.+), (.+)$")
    public void click_on_loadability_report_click_on_filter_and_download_csv(String transporter7, String origin) throws Throwable {

        try {
            analyticsPage.loadAbilityReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.transportNameForLoadAbilityReport().sendKeys(transporter7);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.originForLoadAbility().sendKeys("Noida1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on detention report click on filter and download csv (.+), (.+)$")
    public void click_on_detention_report_click_on_filter_and_download_csv(String transporter8, String destination5) throws Throwable {

        try {
            analyticsPage.detentionReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.transportForDetention().sendKeys(transporter8);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.destinationForDetention().sendKeys("amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on sob report click on filter and download csv (.+), (.+)$")
    public void click_on_sob_report_click_on_filter_and_download_csv(String transporter9, String searchLane4) throws Throwable {

        try {
            analyticsPage.sobReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.transportNameForSob().sendKeys(transporter9);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.laneForSob().sendKeys("Noida1-amritsar1");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Thread.sleep(10000);
            analyticsPage.freightOrderContribution().click();
            Thread.sleep(10000);
            analyticsPage.iconButtonForAnalytics2().click();
            analyticsPage.downloadCsvFile().click();
            Thread.sleep(10000);
            analyticsPage.vehicleContribute().click();
            analyticsPage.iconButtonForAnalytics2().click();
            analyticsPage.downloadCsvFile().click();
            Thread.sleep(10000);
            analyticsPage.volumeAndWeightCon().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on delivery report click on filter and download csv (.+)$")
    public void click_on_delivery_report_click_on_filter_and_download_csv(String transporter9) throws Throwable {


        try {
            analyticsPage.deliveryReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.laneForDeliveryReport().sendKeys("Safexpress");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 15);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.partnerReport().click();
            Thread.sleep(10000);
            analyticsPage.iconButtonForAnalytics2().click();
            analyticsPage.downloadCsvFile().click();
            Thread.sleep(10000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on freight order report and click on filter and download csv (.+)$")
    public void click_on_freight_order_report_and_click_on_filter_and_download_csv(String transporter10) throws Throwable {


        try {
            analyticsPage.freightOrderReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.transportForFreightOrder().sendKeys("Safexpress");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on freight payment report and click on filter and download csv (.+)$")
    public void click_on_freight_payment_report_and_click_on_filter_and_download_csv(String transporter11) throws Throwable {


        try {
            analyticsPage.FreightPaymentReport().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.advanceFilterButton().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.transportForFreightPayment().sendKeys(transporter11);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.applyFilterForAnalytics().click();
            Utils.waitForSeconds(driver, 10);
            analyticsPage.iconButtonForAnalytics2().click();
            Utils.waitForSeconds(driver, 3);
            analyticsPage.downloadCsvFile().click();
            Utils.waitForSeconds(driver, 10);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}