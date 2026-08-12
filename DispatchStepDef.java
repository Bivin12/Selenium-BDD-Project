package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import pageObjects.DispatchPage;
import pageObjects.LogsPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;

import java.io.IOException;

public class DispatchStepDef extends base {

    DispatchPage dispatchPage;

    LogsPage logsPage;

    public DispatchStepDef() throws IOException, InterruptedException {
        { dispatchPage = new DispatchPage(driver);}
    }

    @Given("Goto dispatch and click on search button")
    public void goto_dispatch_and_click_on_search_button() throws InterruptedException {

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

        dispatchPage = new DispatchPage(driver);
        logsPage = new LogsPage(driver);
        Thread.sleep(5000);
        dispatchPage.dispatchIcon().click();
        Thread.sleep(7000);
        dispatchPage.fromDateDis().click();
        Thread.sleep(2000);
        dispatchPage.okDate().click();
        Thread.sleep(3000);
        dispatchPage.toDateDis().click();
        dispatchPage.okDate().click();
        Thread.sleep(3000);
        dispatchPage.searchButtonForDis().click();
        Thread.sleep(8000);

    }
    @When("Click on three dots goto advance filter button")
    public void click_on_three_dots_goto_advance_filter_button() throws InterruptedException {

        dispatchPage.threeDotForDis().click();
        Thread.sleep(3000);
        dispatchPage.advanceFilter().click();
        Thread.sleep(3000);

    }
    @Then("Goto transporter name and origin name and click on apply filter")
    public void goto_transporter_name_and_origin_name_and_click_on_apply_filter() throws InterruptedException {

        dispatchPage.transportName().sendKeys("Delex Cargo");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        dispatchPage.originForDis().sendKeys("amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.applyFilter().click();
        Thread.sleep(5000);

    }
    @Then("Goto inbound click on filter and send the value")
    public void goto_inbound_click_on_filter_and_send_the_value() throws InterruptedException {

        dispatchPage.inboundForDis().click();
        Thread.sleep(4000);
        dispatchPage.filterButton().sendKeys("Order Code", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        dispatchPage.passOrderCode().sendKeys("ORD-1669-922827-6124440");
        Thread.sleep(2000);
        dispatchPage.searchButton().click();
        Thread.sleep(5000);
        dispatchPage.clearButtonForDis().click();
        Thread.sleep(3000);
        dispatchPage.filterForInbound().click();
        Thread.sleep(2000);
        dispatchPage.vehicleAssigned().sendKeys("Yes", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        dispatchPage.transportName().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.pickupPoint().sendKeys("amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.dropPoint().sendKeys("Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.enterLane().sendKeys("Noida1-amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.fromDate().click();
        Thread.sleep(2000);
        dispatchPage.okDate().click();
        Thread.sleep(2000);
        dispatchPage.toDate().click();
        Thread.sleep(2000);
        dispatchPage.okDate().click();
        Thread.sleep(2000);

    }
    @Then("Click on apply filter and goto filter again and click on clear button")
    public void click_on_apply_filter_and_goto_filter_again_and_click_on_clear_button() throws InterruptedException {

        dispatchPage.applyFilter().click();
        Thread.sleep(7000);
        dispatchPage.filterForInbound().click();
        Thread.sleep(3000);
        dispatchPage.clearButton().click();
        Thread.sleep(3000);
        dispatchPage.closeButtonForDis().click();
        Thread.sleep(3000);
        dispatchPage.inboundForDis().click();
        Thread.sleep(5000);
    }
    @Then("Goto next and previous page in inbound")
    public void goto_next_and_previous_page_in_inbound() throws InterruptedException {

        dispatchPage.nextPage().click();
        Thread.sleep(5000);
        dispatchPage.nextPage().click();
        Thread.sleep(5000);
        dispatchPage.previousPage().click();
        Thread.sleep(5000);
    }
    @Then("Click on dispatch and goto filter and pass the values")
    public void click_on_dispatch_and_goto_filter_and_pass_the_values() throws InterruptedException {

        dispatchPage.dispatchButton().click();
        Thread.sleep(7000);
        dispatchPage.filterButton().sendKeys("Order Code", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        dispatchPage.passOrderCode().sendKeys("ORD-1669-922827-6124440");
        Thread.sleep(2000);
        dispatchPage.searchButton().click();
        Thread.sleep(7000);
        dispatchPage.clearButtonForDis().click();
        Thread.sleep(2000);
        dispatchPage.filterForInbound().click();
        Thread.sleep(2000);
        dispatchPage.transporterNameForDis().sendKeys("Priyanka test Transporter");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.pickupPoint().sendKeys("amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.dropPoint().sendKeys("Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.enterLane().sendKeys("Noida1-amritsar1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        dispatchPage.fromDate().click();
        Thread.sleep(2000);
        dispatchPage.okDate().click();
        Thread.sleep(2000);
        dispatchPage.toDate().click();
        Thread.sleep(2000);
        dispatchPage.okDate().click();
        Thread.sleep(2000);

    }
    @Then("Goto apply filter and goto filter and goto clear and close the button")
    public void goto_apply_filter_and_goto_filter_and_goto_clear_and_close_the_button() throws InterruptedException {

        dispatchPage.applyFilter().click();
        Thread.sleep(7000);
        dispatchPage.filterForInbound().click();
        Thread.sleep(3000);
        dispatchPage.clearButton().click();
        Thread.sleep(3000);
        dispatchPage.closeButtonForDis().click();
        Thread.sleep(3000);
        dispatchPage.dispatchButton().click();
        Thread.sleep(3000);
    }
    @Then("Goto next and previous page in dispatch")
    public void goto_next_and_previous_page_in_dispatch() throws InterruptedException {

        dispatchPage.nextPage().click();
        Thread.sleep(5000);
        dispatchPage.nextPage().click();
        Thread.sleep(5000);
        dispatchPage.previousPage().click();
        Thread.sleep(5000);

    }
}
