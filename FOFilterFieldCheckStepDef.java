package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import pageObjects.BillingPage;
import pageObjects.FOFilterFieldCheckPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;
import java.util.Arrays;
import java.util.List;

public class FOFilterFieldCheckStepDef extends base {

    BillingPage billingPage;

    FOFilterFieldCheckPage FoFilterField;

    @Given("Click on FO and Go to Order Listing")
    public void click_on_fo_and_go_to_order_listing() throws InterruptedException {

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

        billingPage = new BillingPage(driver);
        FoFilterField = new FOFilterFieldCheckPage(driver);
        Thread.sleep(3000);
        FoFilterField.FO().click();
        billingPage.orderListing().click();
    }

    @When("Click on Filter and Check the OrderStatus Field")
    public void click_on_filter_and_check_the_order_status_field() throws InterruptedException {
        billingPage.filtersBtn().get(0).click();
        Thread.sleep(2000);

        List<String> li = Arrays.asList("Pending", "Confirmed", "Origin_Arrived", "Placed", "Dispatched", "Destination_Arrived", "Reported", "Reported", "Cancelled", "Billed");

        for (int i = 0; i < li.size(); i++) {
            String orderStatus = li.get(i);
            Thread.sleep(2000);
            driver.findElement(By.xpath("//label[.='Order Status']//following-sibling::div")).click();
            WebElement status = driver.findElement(By.xpath("//div[text()=" + "'" + orderStatus + "'" + "]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", status);
            Thread.sleep(2000);
            status.click();
            Thread.sleep(2000);
            FoFilterField.applyFilter().click();
            Thread.sleep(3000);
            billingPage.filtersBtn().get(0).click();
        }
        Thread.sleep(1000);
        FoFilterField.clear().click();
    }

    @When("Check the Freight Types")
    public void check_the_freight_types() throws InterruptedException {

        List<String> li = Arrays.asList("PTL", "FTL");
        for (int i = 0; i < li.size(); i++) {
            String freightType = li.get(i);
            driver.findElement(By.xpath("//label[.='Freight Type']//following-sibling::div")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//label[.='Freight Type']//following::div[text()=" + "'" + freightType + "'" + "]")).click();
            Thread.sleep(2000);
            FoFilterField.applyFilter().click();
            Thread.sleep(3000);
            billingPage.filtersBtn().get(0).click();
        }
        Thread.sleep(1000);
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check vehicle Number and Vehicle Assigned Field")
    public void check_vehicle_number_and_vehicle_assigned_field() throws InterruptedException {
        FoFilterField.selVehicle().sendKeys("TN");
        FoFilterField.chooseVehicle().get(0).click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        Thread.sleep(1000);
        FoFilterField.clear().click();
        Thread.sleep(2000);
        List<String> li = Arrays.asList("Yes", "No");
        for (int i = 0; i < li.size(); i++) {
            String vehicleAssigned = li.get(i);
            driver.findElement(By.xpath("//label[.='Vehicle Assigned']//following-sibling::div")).click();
            driver.findElement(By.xpath("//div[text()=" + "'" + vehicleAssigned + "'" + "]")).click();
            FoFilterField.applyFilter().click();
            Thread.sleep(3000);
            billingPage.filtersBtn().get(0).click();
        }
        Thread.sleep(1000);
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Transporter Field")
    public void check_the_transporter_field() throws InterruptedException {
        FoFilterField.chooseTransporter().sendKeys("priyanka test tra");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        Thread.sleep(1000);
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the pickup and drop point Field")
    public void check_the_pickup_and_drop_point_field() throws InterruptedException {

        FoFilterField.pickUp().sendKeys("damtal");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.selDrop().sendKeys("bangalore");
        Thread.sleep(2000);
        FoFilterField.chooseDrop().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the lane Field")
    public void check_the_lane_field() throws InterruptedException {

        FoFilterField.chooseLane().sendKeys("damtal-ban");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @Then("Check the from and to date Field")
    public void check_the_from_and_to_date_field() throws InterruptedException {

        FoFilterField.fromDate().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.toDate().get(0).click();
        Thread.sleep(2000);
        FoFilterField.nextDaySel().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    /* FO SO Filter Field */

    @Given("Click on FO and Go to SO")
    public void click_on_fo_and_go_to_so() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userTwoProd, Constant.passTwoProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        FoFilterField = new FOFilterFieldCheckPage(driver);
        Thread.sleep(3000);
        FoFilterField.FO().click();
    }

    @When("Click on SO Filter and see the Filter Fields")
    public void click_on_so_filter_and_see_the_filter_fields() {
        FoFilterField.SO().click();
        billingPage.filtersBtn().get(0).click();
    }

    @When("Check the Product name and sku Field")
    public void check_the_product_name_and_sku_field() throws InterruptedException {
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Consignee Name Field")
    public void check_the_consignee_name_field() throws InterruptedException {
        FoFilterField.chooseConsignee().sendKeys("megha");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check Zone and District Fields")
    public void check_zone_and_district_fields() throws InterruptedException {
        FoFilterField.zone().sendKeys("karnal");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.District().sendKeys("karnal");
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Block and Location Field")
    public void check_the_block_and_location_field() throws InterruptedException {
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        Thread.sleep(2000);
        FoFilterField.block().click();
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.Location().sendKeys("Damtal");
        Thread.sleep(3000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Maximum and minimum distance Fields")
    public void check_the_maximum_and_minimum_distance_fields() throws InterruptedException {
        FoFilterField.minDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.maxDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @Then("Check the From and To Date Fields")
    public void check_the_from_and_to_date_fields() throws InterruptedException {
        FoFilterField.fromDate().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.toDate().get(0).click();
        Thread.sleep(2000);
        FoFilterField.nextDaySel().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(2000);
        FoFilterField.SO().click();
        Thread.sleep(2000);
        FoFilterField.soNextPage().click();
        Thread.sleep(2000);
        FoFilterField.soPreviousPage().click();
        Thread.sleep(2000);
        FoFilterField.holdTab().click();
        Thread.sleep(2000);
        FoFilterField.expiredTab().click();
        Thread.sleep(2000);
        FoFilterField.completedTab().click();
        Thread.sleep(2000);
        FoFilterField.pending().click();
    }

    /* FO STO Filter */

    @Given("Click on FO and Go to STO")
    public void click_on_fo_and_go_to_sto() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev2, Constant.passDev2);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userThreeProd, Constant.passThreeProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        FoFilterField = new FOFilterFieldCheckPage(driver);
        Thread.sleep(3000);
        FoFilterField.FO().click();
    }

    @When("Click on STO Filter and see the Filter Fields")
    public void click_on_sto_filter_and_see_the_filter_fields() {
        FoFilterField.STO().click();
        billingPage.filtersBtn().get(0).click();
    }

    @When("Check the Product name and sku Field of STO")
    public void check_the_product_name_and_sku_field_of_sto() throws InterruptedException {
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Consignee Name Field of STO")
    public void check_the_consignee_name_field_of_sto() throws InterruptedException {
        FoFilterField.chooseConsignee().sendKeys("megha");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check Zone and District Fields of STO")
    public void check_zone_and_district_fields_of_sto() throws InterruptedException {
        FoFilterField.zone().sendKeys("karnal");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.District().sendKeys("karnal");
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Block and Location Field of STO")
    public void check_the_block_and_location_field_of_sto() throws InterruptedException {
        FoFilterField.block().sendKeys("karnal");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.Location().sendKeys("Damtal");
        Thread.sleep(3000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Maximum and minimum distance Fields of STO")
    public void check_the_maximum_and_minimum_distance_fields_of_sto() throws InterruptedException {
        FoFilterField.minDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.maxDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the From and To Date Fields of STO")
    public void check_the_from_and_to_date_fields_of_sto() throws InterruptedException {
        FoFilterField.fromDate().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.toDate().get(0).click();
        Thread.sleep(2000);
        FoFilterField.nextDaySel().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
    }

    @Then("Verify the Next Page and Previous Page and Hold, Expired and Completed Tab")
    public void verify_the_next_page_and_previous_page_and_hold_expired_and_completed_tab() throws InterruptedException {
        Thread.sleep(2000);
        FoFilterField.STO().click();
        Thread.sleep(2000);
        FoFilterField.soNextPage().click();
        Thread.sleep(2000);
        FoFilterField.soPreviousPage().click();
        Thread.sleep(2000);
        FoFilterField.holdTab().click();
        Thread.sleep(2000);
        FoFilterField.expiredTab().click();
        Thread.sleep(2000);
        FoFilterField.completedTab().click();
        Thread.sleep(2000);
        FoFilterField.pending().click();
    }

    /* FO PO Filter */

    @Given("Click on FO and Go to PO")
    public void click_on_fo_and_go_to_po() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev3, Constant.passDev3);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userFourProd, Constant.passFourProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        FoFilterField = new FOFilterFieldCheckPage(driver);
        Thread.sleep(3000);
        FoFilterField.FO().click();
    }

    @When("Click on PO Filter and see the Filter Fields")
    public void click_on_po_filter_and_see_the_filter_fields() {
        FoFilterField.PO().click();
        billingPage.filtersBtn().get(0).click();
    }

    @When("Check the Product name and sku Field of PO")
    public void check_the_product_name_and_sku_field_of_po() throws InterruptedException {
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Consignee Name Field of PO")
    public void check_the_consignee_name_field_of_po() throws InterruptedException {
        FoFilterField.chooseConsignee().sendKeys("megha");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check Zone and District Fields of PO")
    public void check_zone_and_district_fields_of_po() throws InterruptedException {
        FoFilterField.zone().sendKeys("karnal");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.District().sendKeys("karnal");
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Block and Location Field of PO")
    public void check_the_block_and_location_field_of_po() throws InterruptedException {
        FoFilterField.block().sendKeys("karnal");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.Location().sendKeys("Damtal");
        Thread.sleep(3000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Maximum and minimum distance Fields of PO")
    public void check_the_maximum_and_minimum_distance_fields_of_po() throws InterruptedException {
        FoFilterField.minDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.maxDist().sendKeys("100");
        Thread.sleep(3000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the From and To Date Fields of PO")
    public void check_the_from_and_to_date_fields_of_po() throws InterruptedException {
        FoFilterField.fromDate().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.toDate().get(0).click();
        Thread.sleep(2000);
        FoFilterField.nextDaySel().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
    }

    @Then("Verify the Next Page and Previous Page and Hold, Expired and Completed Tab for PO")
    public void verify_the_next_page_and_previous_page_and_hold_expired_and_completed_tab_for_po() throws InterruptedException {
        Thread.sleep(2000);
        FoFilterField.PO().click();
        Thread.sleep(2000);
        FoFilterField.soNextPage().click();
        Thread.sleep(3000);
        FoFilterField.POPreviousPage().click();
        Thread.sleep(2000);
        FoFilterField.holdTab().click();
        Thread.sleep(2000);
        FoFilterField.expiredTab().click();
        Thread.sleep(2000);
        FoFilterField.completedTab().click();
        Thread.sleep(2000);
        FoFilterField.pending().click();
    }

    /* DO Filter */

    @Given("Click on FO and Go to DO")
    public void click_on_fo_and_go_to_do() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev4, Constant.passDev4);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userFiveProd, Constant.passFiveProd);
            } else if (base.env.equals("tech")) {
                browser("firefox", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        billingPage = new BillingPage(driver);
        FoFilterField = new FOFilterFieldCheckPage(driver);
        Thread.sleep(3000);
        FoFilterField.FO().click();
    }

    @When("Click on DO Filter and see the Filter Fields")
    public void click_on_do_filter_and_see_the_filter_fields() {
        FoFilterField.DO().click();
        billingPage.filtersBtn().get(0).click();
    }

    @When("Check the Product name and sku Field of DO")
    public void check_the_product_name_and_sku_field_of_do() throws InterruptedException {
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the Consignee Name and Location Field of DO")
    public void check_the_consignee_name_and_location_field_of_do() throws InterruptedException {
        FoFilterField.chooseConsignee().sendKeys("megha");
        Thread.sleep(2000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.Location().sendKeys("Damtal");
        Thread.sleep(3000);
        FoFilterField.select().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
    }

    @When("Check the From and To Date Fields of DO")
    public void check_the_from_and_to_date_fields_of_do() throws InterruptedException {
        FoFilterField.fromDate().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.toDate().get(0).click();
        Thread.sleep(2000);
        FoFilterField.nextDaySel().get(0).click();
        Thread.sleep(3000);
        FoFilterField.okDate().click();
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
    }

    @When("Check the Source Order and Source Order Type")
    public void check_the_source_order_and_source_order_type() throws InterruptedException {
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        FoFilterField.source().sendKeys("s0-sept-27");
        Thread.sleep(2000);
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
        billingPage.filtersBtn().get(0).click();
        FoFilterField.clear().click();
        Thread.sleep(2000);
        List<String> li = Arrays.asList("SO", "STO", "PO");
        for (int i = 0; i < li.size(); i++) {
            String sourceOrderType = li.get(i);
            driver.findElement(By.xpath("//label[.='Source Order Type']//following-sibling::div")).click();
            Thread.sleep(2000);
            driver.findElement(By.xpath("//label[.='Source Order Type']//following::div[text()=" + "'" + sourceOrderType + "'" + "]")).click();
            Thread.sleep(2000);
            FoFilterField.applyFilter().click();
            Thread.sleep(3000);
            billingPage.filtersBtn().get(0).click();
            Thread.sleep(3000);
        }
        FoFilterField.clear().click();
        FoFilterField.productName().sendKeys("AMMONIA");
        Thread.sleep(2000);
        FoFilterField.selProductName().click();
        FoFilterField.applyFilter().click();
        Thread.sleep(3000);
    }

    @Then("Verify the Next Page and Previous Page and Approved, Modify-Request, In-Progress, Completed, Deleted and Expired Tab for DO")
    public void verify_the_next_page_and_previous_page_and_approved_modify_request_in_progress_completed_deleted_and_expired_tab_for_do() throws InterruptedException {
        FoFilterField.DO().click();
        Thread.sleep(2000);
        FoFilterField.approved().click();
        Thread.sleep(2000);
        FoFilterField.modifyReq().click();
        Thread.sleep(2000);
        FoFilterField.inProgress().click();
        Thread.sleep(2000);
        FoFilterField.completedTab().click();
        Thread.sleep(2000);
        FoFilterField.deleted().click();
        Thread.sleep(2000);
        FoFilterField.expiredTab().click();
        Thread.sleep(2000);
        FoFilterField.pending().click();
    }
}