package stepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.junit.Cucumber;
import org.junit.Assert;
import org.junit.runner.RunWith;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import pageObjects.LanePage;
import resources.Utils;
import resources.base;
import java.util.List;

import static resources.Utils.*;

@RunWith(Cucumber.class)
public class LaneStepDef extends base {

    LanePage lanePage;

    public LaneStepDef() {
        lanePage = new LanePage(driver);
    }
    @And("^Click on lane button$")
    public void click_on_lane_button() throws Throwable {
        try {
            lanePage.laneIcon().click();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @And("^Click on Create lane button$")
    public void click_on_Create_lane_button() throws Throwable {
        try {
            lanePage.createLaneBtn().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @When("^Enter options (.+), (.+), (.+), (.+)$")
    public void enter_and(String origin, String destination, String integrationId, String wayPoint) throws Throwable {

        lanePage.createOrigin().sendKeys(origin);
        List<WebElement> options = lanePage.suggestOrigin();
        for (WebElement o : options) {
            String text = o.getText();
            if (text.equals("Bangalore")) {
                o.click();
                break;
            }}

        lanePage.createDestination().sendKeys(destination);
        List<WebElement> opt = lanePage.suggestDestination();
        for (WebElement op : opt) {
            String name = op.getText();
            if (name.equals("Chennai address waytest1")) {
                op.click();
                break;
            }}
        lanePage.createIntegrationId().sendKeys(integrationId + Utils.RandomValue());
        lanePage.createWaypoint().sendKeys(wayPoint, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
    }

    @And("^Click on the create button$")
    public void click_on_the_Create_button() throws Throwable {
        try {
            lanePage.createBttn().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Then("^verify that the Lane is created successfully$")
    public void Verify_that_the_Lane_is_created_successfully() throws Throwable {
        try {
            waitForSeconds(driver, 5);
            Assert.assertTrue("Success page is not Displayed", lanePage.laneMessageTxt().isDisplayed());
            lanePage.popUpOkBtn().click();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

