package stepDefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pageObjects.LocationPage;
import resources.SendMailWithAttachedReport;
import resources.Utils;
import resources.base;

import java.util.List;

public class LocationStepDef extends base {

    LocationPage locationPage;
    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public LocationStepDef() {
        locationPage = new LocationPage(driver);
    }

    @And("^Click on the Location tab and now click on the Create location button")
    public void Click_on_the_location_tab_and_now_click_on_the_create_location_button() throws Throwable {
        try {
            locationPage.masterPlatformLinkForLocation().click();

            locationPage.createLocationIcon().click();

            locationPage.createLocationBtn().click();
            Assert.assertTrue("Create location popup is opened successfully.",
                    locationPage.createLocationName().isDisplayed());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Enter values (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void enter_values(String searchAddress, String locationName, String consignee, String integrationId, String averageLoadingTime,
                             String locationType, String areaOffice, String taluka, String zone, String district, String city, String pincode, String stateName, String country, String tagLocation, String operation) throws Throwable {

        locationPage.searchAddress().sendKeys(searchAddress, Keys.ARROW_DOWN,Keys.ENTER,Keys.ARROW_DOWN,Keys.ENTER);
        Thread.sleep(1000);
        Utils.waitForElementVisible(driver, locationPage.masterPlatformLinkForLocation(), 1);
        //locationPage.createLocationName().sendKeys(locationName, Keys.DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 1);
        locationPage.getCreateConsignee().sendKeys(consignee);
        List<WebElement> options = locationPage.suggestionForLoc();
        for (WebElement o : options) {
            String text = o.getText();
            if (text.equals("testtes1t")) {
                o.click();
                break;
            }}
        Thread.sleep(1000);
        Utils.waitForSeconds(driver, 1);
        locationPage.createIntegrationCode().sendKeys(integrationId + Utils.RandomValue());
        Utils.waitForSeconds(driver, 1);
        locationPage.loadTime().sendKeys(averageLoadingTime);
        Utils.waitForSeconds(driver, 1);
        locationPage.locationType().sendKeys(locationType, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 1);
        locationPage.areaOffice().sendKeys(areaOffice);
        locationPage.taluka().sendKeys(taluka);
        locationPage.zone().sendKeys(zone);
        locationPage.district().sendKeys(district);
        locationPage.city().sendKeys(city, Keys.ARROW_DOWN, Keys.ENTER);
        locationPage.pinCode().sendKeys(pincode);
        locationPage.stateName().sendKeys(stateName, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        locationPage.country().sendKeys(country);
        locationPage.createBtn().click();
        Select s3 = new Select(driver.findElement(By.xpath("//div[text()='Select Operation type']/following-sibling::div/div/input")));
        s3.selectByVisibleText("PICKUP");
        Utils.waitForElementVisible(driver, locationPage.masterPlatformLinkForLocation(), 2);
    }
    @Then("^Verify that the location is created successfully$")
    public void verify_that_the_location_is_created_successfully() throws Throwable {
        try {
            locationPage.createBtn().click();
            Utils.waitForSeconds(driver, 1);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        finally  {
            Utils.waitForSeconds(driver, 3);
            getScreenshotPath("LocationSc1", driver);
            SendMailWithAttachedReport.sendReportEmail();
        }}
    @And("^Send mail to the location recipients")
    public void Send_mail_to_the_location_recipients() {
        SendMailWithAttachedReport.sendReportEmail();
    }

}

