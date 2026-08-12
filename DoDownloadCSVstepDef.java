package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.DodownloadCSVPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;

public class DoDownloadCSVstepDef extends base {

    Actions act;
    DodownloadCSVPage dodownloadCSVPage;

    @Given("^Goto freight order and go to So$")
    public void goto_freight_order_and_goto_so() throws Throwable {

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
        dodownloadCSVPage = new DodownloadCSVPage(driver);
        Thread.sleep(10000);
        dodownloadCSVPage.freightOrderForDO().click();
        Thread.sleep(2000);
        dodownloadCSVPage.soButtonForDO().click();
        Thread.sleep(2000);

    }

    @And("^Click on create demand and goto ammonia click button$")
    public void click_on_create_demand_and_got0_ammonia_click_button() throws Throwable {

        dodownloadCSVPage.createDoButton().click();
        Thread.sleep(2000);
        dodownloadCSVPage.checkBoxForDO().click();
        Thread.sleep(2000);

    }

    @And("^Send the values in material name and product quantity$")
    public void send_the_values_in_material_name_and_product_quantity() throws Throwable {

        Thread.sleep(2000);
        dodownloadCSVPage.materialNameForDO().sendKeys("AMMONIA", Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
        Thread.sleep(2000);
        dodownloadCSVPage.productQuantityForDO().sendKeys("5");
        Thread.sleep(2000);

    }

    @And("^Goto dispatch by and send the values and click on create DO button$")
    public void goto_dispatch_by_and_send_the_values_and_click_on_create_DO_button() throws Throwable {

        dodownloadCSVPage.dispatchByForDo().click();
        Thread.sleep(2000);
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        }
        catch(IndexOutOfBoundsException e){
            e.printStackTrace();
        }
        WebElement AM = driver.findElement(By.xpath("//h6[.='AM']"));
        WebElement PM = driver.findElement(By.xpath("//h6[.='PM']"));
        if (AM.getAttribute("class").contains("toolbarBtnSelected")) {
            PM.click();
        } else {
            String text = driver.findElement(By.cssSelector("span[class*='clockNumberSelected']")).getText();
            int i = Integer.parseInt(text);
            WebElement src = driver.findElement(By.cssSelector("div.MuiPickersClock-pin"));
            act = new Actions(driver);
            if (!text.equals("12")) {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0 + i);
                act.dragAndDrop(src, tar).perform();
            } else {
                WebElement tar = driver.findElements(By.cssSelector("span[class*='MuiPickersClockNumber']")).get(0);
                act.dragAndDrop(src, tar).perform();
            }
        }
        dodownloadCSVPage.dateAndTimeOkForDo().click();
        Thread.sleep(3000);
        dodownloadCSVPage.createDO2().click();
    }


    @And("^Click on success ok button for DO and click on icon button and download CSV file$")
    public void click_on_success_ok_buttonP_for_DO_and_click_on_icon_button_and_download_CSV_file()throws Throwable{

        dodownloadCSVPage.popUpOkButton1().click();
        Thread.sleep(3000);
        dodownloadCSVPage.pendingButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.approveButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.inProgressButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.completedButtonForDO().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.deletedButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.expiredButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.iconButtonForDo().click();
        Thread.sleep(2000);
        dodownloadCSVPage.downloadCsvForDo().click();

    }
}
