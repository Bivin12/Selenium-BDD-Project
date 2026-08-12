package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.ConstraintTouchPointPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

import java.io.IOException;
import java.util.List;

public class ConstraintTouchPointStepDef extends base {

    ConstraintTouchPointPage constraintTouchPointPage;

    public ConstraintTouchPointStepDef() throws IOException, InterruptedException{

    }

    @Given("^Click on procurement tab$")
    public void Click_on_procurement_tab()throws Throwable{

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

        }catch (Exception e) {
            e.printStackTrace();
        }

        constraintTouchPointPage = new ConstraintTouchPointPage(driver);
        constraintTouchPointPage.procurementTab().click();
        Thread.sleep(2000);
    }

    @And("^Click the contract creation button$")
    public void click_the_contract_creation_button()throws Throwable{

        constraintTouchPointPage.contractCreationBtn().click();
        Thread.sleep(2000);

    }

    @And("^Send the values for constraints(.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void send_the_values_for_constraints(String freightType, String enterLane, String transporter, String transportMode, String vehicleTy, String validityFrom, String validityTo, String detentionThreshold, String referenceId)throws Throwable{

        constraintTouchPointPage.freightType().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 2);
        constraintTouchPointPage.laneTab().sendKeys(enterLane);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        constraintTouchPointPage.transporterNameForFtl().sendKeys(transporter);
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Utils.waitForSeconds(driver, 2);
        constraintTouchPointPage.vehicleType().sendKeys(vehicleTy, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 5);
        constraintTouchPointPage.validityFrom().click();
        List<WebElement> allDates = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement ele : allDates) {
            String date = ele.getText();
            if (date.equalsIgnoreCase("30")) {
                ele.click();
                break;
            }
        }
        Utils.waitForSeconds(driver, 2);
        constraintTouchPointPage.dateOk().click();
        Utils.waitForSeconds(driver, 2);
        constraintTouchPointPage.validity2ForContract().click();
        List<WebElement> allDate2 = driver.findElements(By.xpath("(//p[contains(@class,'MuiTypography')])[7]"));
        for (WebElement elt : allDate2) {
            String dt = elt.getText();
            if (dt.equalsIgnoreCase("31")) {
                elt.click();
                break;
            }
        }
        constraintTouchPointPage.okDate2().click();
        constraintTouchPointPage.detentionThreshold().sendKeys(detentionThreshold);
        constraintTouchPointPage.referenceId().sendKeys(referenceId + Utils.RandomValue());
    }

    @And("^Goto Creation button and click on ok button$")
    public void goto_Creation_button_and_click_on_ok_button()throws Throwable{

        Utils.waitForSeconds(driver, 2);
        constraintTouchPointPage.createButtonForContract().click();
        Utils.waitForSeconds(driver, 2);
        Assert.assertTrue("Success!", constraintTouchPointPage.messageCreationForContract().isDisplayed());
        constraintTouchPointPage.popUpOkButs().click();
        Utils.waitForSeconds(driver, 5);


    }

    @And("^Click on constraint button and goto add constraint button$")
    public void click_on_constraint_button_and_goto_add_constraint_button()throws Throwable{

        /*constraintTouchPointPage.approveButton().click();
        Thread.sleep(2000);*/
        constraintTouchPointPage.constraintButton().click();
        Thread.sleep(2000);
        constraintTouchPointPage.addConstraint().click();
        Thread.sleep(2000);
    }

    @And("^Goto constraint name and pass the values$")
    public void goto_constraint_name_and_pass_the_values()throws Throwable{

        constraintTouchPointPage.constraintName().sendKeys("Vehicle Overload Constraint", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.constraintType().sendKeys("Hard", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.valueType().sendKeys("Variable", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.nameOfVariable().sendKeys("Vehicle Weight Utilisation", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.operator().sendKeys("Less Than Equals", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.value().sendKeys("60");
        Thread.sleep(2000);
        constraintTouchPointPage.uOm().sendKeys("%", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);

    }

    @And("^Goto add constraint again and pass the values$")
    public void goto_add_constraint_again_and_pass_the_values()throws Throwable{

        constraintTouchPointPage.addConstraint().click();
        Thread.sleep(2000);
        constraintTouchPointPage.constraintName().sendKeys("Additional Touchpoint Constraint", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.constraintType().sendKeys("Soft", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.valueType().sendKeys("Fixed", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.nameOfVariable().sendKeys("Number of Touch Points", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.operator().sendKeys("Equals", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.value2().sendKeys("100");
        Thread.sleep(2000);
        constraintTouchPointPage.uOm().sendKeys("NA", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.doneButton().click();
        Thread.sleep(2000);
        constraintTouchPointPage.successOk().click();
        Thread.sleep(2000);
        constraintTouchPointPage.viewButton().click();
        Thread.sleep(2000);
        constraintTouchPointPage.approveButton().click();
        Thread.sleep(2000);
        constraintTouchPointPage.successOk().click();
        Thread.sleep(2000);
    }

    @And("^Goto freight order and pass the values for contract constraint$")
    public void Goto_freight_order_and_pass_the_values_for_contract_constraint()throws Throwable{

        constraintTouchPointPage.freightOrder().click();
        Thread.sleep(2000);
        constraintTouchPointPage.freightType().sendKeys("FTL", Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.SearchLane().sendKeys("amritsar1-Noida1");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        constraintTouchPointPage.referenceId().sendKeys("test");
        Thread.sleep(2000);
        constraintTouchPointPage.transporterName().sendKeys("Delex Cargo");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(2000);
        constraintTouchPointPage.vehicleType().sendKeys("Tanker", Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        constraintTouchPointPage.lanePriceForShipment().sendKeys("1000");
        Thread.sleep(2000);
        constraintTouchPointPage.nextButton().click();
        Thread.sleep(3000);

    }

    @And("^Click on shipment and pass the value of weight and click on raise order$")
    public void Click_on_shipment_and_pass_the_value_of_weight_and_click_on_raise_order()throws Throwable{

        constraintTouchPointPage.shipmentButton().click();
        Thread.sleep(2000);
        constraintTouchPointPage.placementDateAndTime().click();
        driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1).click();
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            Actions act = new Actions(driver);
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        constraintTouchPointPage.dateAndTimeOkButton().click();
        Utils.waitForSeconds(driver, 3);
        constraintTouchPointPage.weightForConstraint().sendKeys("99999");
        Thread.sleep(2000);
        constraintTouchPointPage.raiseOrder().click();
        Thread.sleep(10000);
    }
}
