package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.BulkProcessPage;
import pageObjects.SODOPartnerPage;
import resources.Constant;
import resources.LoadProperties;
import resources.base;

public class BulkProcessStepDef extends base {

    SODOPartnerPage soTestPage;
    BulkProcessPage bulkProcess;

    Actions act;

    @Given("On Freight Order Click SO in that Choose Bulk Process")
    public void on_freight_order_click_so_in_that_choose_bulk_process() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        soTestPage = new SODOPartnerPage(driver);
        bulkProcess = new BulkProcessPage(driver);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        soTestPage.SO().click();
        Thread.sleep(3000);
        bulkProcess.threeDot().click();
        bulkProcess.bulkProcess().click();
        Thread.sleep(3000);
    }

    @When("Select Multiple Source and Create Demand for that Source")
    public void select_multiple_source_and_create_demand_for_that_source() throws InterruptedException {

        for (int i = 0; i < 2; i++) {
            Thread.sleep(2000);
            bulkProcess.chooseSource().get(i).click();
        }
        Thread.sleep(2000);
        bulkProcess.createDemand().click();
    }

    @When("Choose material and product quantity for all source")
    public void choose_material_and_product_quantity_for_all_source() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.materialName().get(0).click();
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("live")) {
            bulkProcess.chooseMaterial().click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("(//*[text()='ammonia'])[2]")).click();
        }
        Thread.sleep(2000);
        bulkProcess.productQuantity().get(0).sendKeys("1");
        bulkProcess.materialName().get(1).click();
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("live")) {
            bulkProcess.chooseMaterials().get(1).click();
        } else if (driver.getCurrentUrl().contains("ai")) {
            driver.findElement(By.xpath("//*[text()='chocolate']")).click();
        }
        Thread.sleep(6000);
        if (driver.getCurrentUrl().contains("live")) {
            bulkProcess.productQuantity().get(2).sendKeys("1");
        } else if (driver.getCurrentUrl().contains("ai")) {
            driver.findElements(By.xpath("//*[@placeholder='Product Qty']")).get(2).sendKeys("1");
        }
    }

    @Then("Select the Dispatch Date and click create demand button")
    public void select_the_dispatch_date_and_click_create_demand_button() throws InterruptedException {
        Thread.sleep(3000);
        bulkProcess.unCheck().get(2).click();
        Thread.sleep(2000);
        bulkProcess.unCheck().get(5).click();
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(1).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();
    }

    @Then("see the Success Popup")
    public void see_the_success_popup() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(2).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();
        Thread.sleep(2000);
        bulkProcess.createDemand().click();
        Thread.sleep(5000);
        bulkProcess.orangeBtn().click();
    }

    /*BulkProcessSTO*/

    @Given("On Freight Order Click STO in that Choose Bulk Process")
    public void on_freight_order_click_sto_in_that_choose_bulk_process() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userTwoProd, Constant.passTwoProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        soTestPage = new SODOPartnerPage(driver);
        bulkProcess = new BulkProcessPage(driver);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        driver.findElement(By.xpath("//span[text()='STO']")).click();
        Thread.sleep(3000);
        bulkProcess.threeDot().click();
        bulkProcess.bulkProcess().click();
        Thread.sleep(3000);
    }

    @When("Select Multiple Source and Create Demand for that STO")
    public void select_multiple_source_and_create_demand_for_that_sto() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            Thread.sleep(2000);
            bulkProcess.chooseSource().get(i).click();
        }
        Thread.sleep(2000);
        bulkProcess.createDemand().click();
    }

    @When("Choose material and product quantity for all STO")
    public void choose_material_and_product_quantity_for_all_sto() throws InterruptedException {
        if (driver.getCurrentUrl().contains("live")) {
            bulkProcess.unCheck().get(0).click();
            Thread.sleep(2000);
            bulkProcess.unCheck().get(1).click();
            Thread.sleep(2000);
        }
        bulkProcess.materialName().get(0).click();
        Thread.sleep(2000);
        bulkProcess.chooseMaterial().click();
        Thread.sleep(2000);
        bulkProcess.productQuantity().get(0).sendKeys("1");


        bulkProcess.unCheck().get(7).click();
        Thread.sleep(2000);
        bulkProcess.unCheck().get(8).click();

        Thread.sleep(2000);
        bulkProcess.materialName().get(5).click();
        Thread.sleep(2000);
        driver.findElements(By.xpath("//div[text()='DeCathalon_Elec_Cycle']")).get(1).click();
        Thread.sleep(2000);
        bulkProcess.productQuantity().get(6).sendKeys("1");
    }

    @Then("Select the Dispatch Date and click create demand button ON STO")
    public void select_the_dispatch_date_and_click_create_demand_button_on_sto() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(1).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();
    }

    @Then("see the Success Popup on STO")
    public void see_the_success_popup_on_sto() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(2).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();

        Thread.sleep(2000);
        bulkProcess.createDemand().click();
        Thread.sleep(5000);
        bulkProcess.orangeBtn().click();
    }

    /*Bulk Process PO*/

    @Given("On Freight Order Click PO in that Choose Bulk Process")
    public void on_freight_order_click_po_in_that_choose_bulk_process() throws InterruptedException {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("chrome", Constant.userOneProd, Constant.passOneProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("firefox", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        soTestPage = new SODOPartnerPage(driver);
        bulkProcess = new BulkProcessPage(driver);
        driver.findElement(By.xpath("//*[text()='Freight Orders']")).click();
        driver.findElement(By.xpath("//span[text()='PO']")).click();
        Thread.sleep(3000);

        bulkProcess.threeDot().click();
        bulkProcess.bulkProcess().click();
        Thread.sleep(3000);
    }

    @When("Select Multiple Source and Create Demand for that PO")
    public void select_multiple_source_and_create_demand_for_that_po() throws InterruptedException {
        for (int i = 0; i < 2; i++) {
            Thread.sleep(2000);
            bulkProcess.chooseSource().get(i).click();
        }
        Thread.sleep(2000);
        bulkProcess.createDemand().click();
    }

    @When("Choose material and product quantity for all PO")
    public void choose_material_and_product_quantity_for_all_po() throws InterruptedException {
        bulkProcess.unCheck().get(0).click();
        Thread.sleep(2000);
        bulkProcess.unCheck().get(1).click();

        Thread.sleep(2000);
        bulkProcess.materialName().get(0).click();
        Thread.sleep(2000);
        bulkProcess.chooseMaterial().click();
        Thread.sleep(2000);
        bulkProcess.productQuantity().get(0).sendKeys("1");


        bulkProcess.unCheck().get(6).click();
        Thread.sleep(2000);
        bulkProcess.unCheck().get(7).click();

        Thread.sleep(2000);
        bulkProcess.materialName().get(4).click();
        Thread.sleep(2000);
        bulkProcess.chooseMaterials().get(1).click();
        Thread.sleep(2000);
        bulkProcess.productQuantity().get(5).sendKeys("1");
    }

    @Then("Select the Dispatch Date and click create demand button ON PO")
    public void select_the_dispatch_date_and_click_create_demand_button_on_po() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(1).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();
    }

    @Then("see the Success Popup on PO")
    public void see_the_success_popup_on_po() throws InterruptedException {
        Thread.sleep(2000);
        bulkProcess.dispatchDate().get(2).click();
        try {
            driver.findElements(By.cssSelector("div[role='tablist']>button")).get(5).click();
        } catch (IndexOutOfBoundsException e) {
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
        soTestPage.okDate().click();
        Thread.sleep(2000);
        bulkProcess.createDemand().click();
        Thread.sleep(5000);
        bulkProcess.orangeBtn().click();
        driver.quit();
    }
}