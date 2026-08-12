package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pageObjects.DemandOrderPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class DOBulkUploadStepdef extends base {

    DemandOrderPage demandOrderPage;

    @Given("Click freight order and click DO")
    public void click_freight_order_and_click_do()throws Throwable {

        try {
            //LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            //browser("firefox", Constant.userOneProd, Constant.passOneProd);
            initializeDriver();

        } catch (Exception e) {
            e.printStackTrace();
        }
        demandOrderPage = new DemandOrderPage(driver);
        Utils.waitForSeconds(driver, 7);
        demandOrderPage.freightOrderForDemand().click();
        Utils.waitForSeconds(driver, 3);
        demandOrderPage.demandOrderTab().click();
        Utils.waitForSeconds(driver, 2);
    }

    @When("Click three dot and upload DO CSV file")
    public void click_three_dot_and_upload_do_csv_file()throws Throwable {

        demandOrderPage.iconButtonForDemand().click();
        Utils.waitForSeconds(driver, 5);
        demandOrderPage.bulkUploadForDemand().click();
        Utils.waitForSeconds(driver, 2);
        //demandOrderPage.chooseFileForDemand().click();
        WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
        upload.sendKeys("/Users/vijayaragavan/Desktop/tms-automation/resources/Demand Bulk Upload CSV /Bulk upload. - demand.csv");
        //upload.sendKeys(System.getProperty("user.dir") + "/resources/Demand Bulk Upload CSV /Bulk upload. - demand.csv");
        Utils.waitForSeconds(driver, 2);
    }

    @Then("Track the DO status")
    public void track_the_do_status() throws Throwable{

        demandOrderPage.submitButtonForDemand().click();
        Utils.waitForSeconds(driver, 2);
        demandOrderPage.trackButtonForDemand().click();
        Thread.sleep(3000);
        driver.navigate().refresh();
        Thread.sleep(3000);
        driver.navigate().refresh();
        Utils.waitForSeconds(driver, 2);
        driver.navigate().refresh();

    }

}
