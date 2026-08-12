package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import pageObjects.AuctionFTLPage;
import pageObjects.AuctionScheduledPage;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

public class AuctionScheduledStepDef extends base {

    AuctionScheduledPage auctionScheduledPage;
    AuctionFTLPage auction;
    Actions act;

    @Given("Click Auction and Fill the Lane Detail and Auction Detail")
    public void click_auction_and_fill_the_lane_detail_and_auction_detail() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")){
                browser("chrome", Constant.userDev, Constant.passDev);
            }
            else if (base.env.equals("ai")) {
                browser("chrome", Constant.userThreeProd, Constant.passThreeProd);
            } else if (base.env.equals("tech")) {
                browser("chrome",Constant.userTech,Constant.passTech);
            }
            else {
                browser("chrome",Constant.userSite,Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        auctionScheduledPage = new AuctionScheduledPage(driver);
        auction = new AuctionFTLPage(driver);
        auction.auctionTab().click();
        auction.createAuctionButton().click();
        auction.searchLaneButton().sendKeys("Air Temple-Lucknow 2");
        Thread.sleep(3000);
        auctionScheduledPage.chooseLane().click();
        Thread.sleep(2000);
        auctionScheduledPage.pickUpPoint().click();
        Thread.sleep(2000);
        auctionScheduledPage.selectPickUpPoint().click();
        Thread.sleep(2000);
        auctionScheduledPage.dropPoints().click();
        Thread.sleep(2000);
        auctionScheduledPage.selectDropPoint().click();
        Thread.sleep(2000);
        auctionScheduledPage.freightType().click();
        auctionScheduledPage.FTL().click();
        auctionScheduledPage.vehicleType().click();
        Thread.sleep(2000);
        if (driver.getCurrentUrl().contains("live")) {
            auctionScheduledPage.selectVehicle().click();
        }else {
            driver.findElement(By.xpath("//*[text()='TATA407']")).click();
        }
        Thread.sleep(4000);
        auctionScheduledPage.numberOfVehicle().sendKeys("1");
        auction.placementDateAndTimeAuction().click();
        Thread.sleep(3000);
        String text = driver.findElement(By.cssSelector("button[class$='daySelected']>span[class^='MuiIconButton']>p")).getText();
        System.out.println(text);
        int i = Integer.valueOf(text);
        if (text.equals("30") || text.equals("31")) {
            driver.findElements(By.cssSelector("button[class*='CalendarHeader']")).get(1).click();
            driver.findElements(By.cssSelector("button[class$='kersDay-day']")).get(0).click();
        } else {
            driver.findElements(By.xpath("//button[contains(@class,'daySelected')]//following::button")).get(0).click();
        }
    }

    @When("Start Bidding and LogOut TMS")
    public void start_bidding_and_log_out_tms() throws Throwable {
        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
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
        auction.dateOkButtonPlacement().click();
        auction.ceilingPriceButton().sendKeys("1000");
        auction.durationButton().sendKeys("3");
        auctionScheduledPage.scheduledType().click();
        auctionScheduledPage.selectScheduled().click();
        auctionScheduledPage.scheduledDateAndTime().click();
        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        Thread.sleep(3000);
        WebElement pointer = driver.findElement(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']"));
        act = new Actions(driver);
        act.click(pointer).perform();
        Thread.sleep(2000);
        String minutes = driver.findElement(By.cssSelector("span>h3[class*='toolbarBtnSelected']")).getText();
        System.out.println(minutes);
        int min = Integer.valueOf(minutes);
        if (min >= 15 && min <= 30) {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .toLeftOf(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();

        } else if (min >= 50 && min < 55) {
            WebElement tar = driver.findElement(By.xpath("//span[text()='55']"));
            act.dragAndDrop(pointer, tar).perform();
        }
        else if(min>=35) {
            if(min >=35 && min <=40) {
                WebElement tar = driver.findElement(By.xpath("//span[text()='45']"));
                act.dragAndDrop(pointer, tar).perform();
            }
            else {
                WebElement tar = driver.findElement(By.xpath("//span[text()='50']"));
                act.dragAndDrop(pointer, tar).perform();
            }
        }
        else {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .near(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();
            System.out.println("Hii");
        }
        Thread.sleep(2000);
        auction.dateOkButtonPlacement().click();
        Thread.sleep(2000);
        auctionScheduledPage.blueBtn().click();
        Thread.sleep(6000);
        javaScriptClick(auctionScheduledPage.orangeOkBtn());
        Thread.sleep(2000);
        auction.logInIcon().click();
        auction.logOutButton().click();
    }

    @When("LogOn Partners and Click Auction Management")
    public void log_on_partners_and_click_auction_management() throws Throwable {
        Thread.sleep(2000);
        //auction.partnerLoginLiv().click();
        driver.findElement(By.xpath("//a[contains(text(),'Login')]")).click();
        Thread.sleep(2000);
        auction.userNamePartner().sendKeys("safexpress@gmail.com");
        auction.passwordPartner().sendKeys("Test@123");
        auction.loginBtnPartner().click();
        Thread.sleep(5000);
        auctionScheduledPage.PMS().click();
    }

    @Then("Verify in Scheduled Tab, Running Tab and Closed\\/Completed Tab")
    public void verify_in_scheduled_tab_running_tab_and_closed_completed_tab() throws Throwable {
        Thread.sleep(2000);
        auction.auctionManagement().click();
        Thread.sleep(200000);
        auctionScheduledPage.runningMenu().click();
        Utils.waitForSeconds(driver, 65);
        auctionScheduledPage.closedMenu().click();
    }

    /*AuctionPTLWithPerKG criteria */
    @Given("Click on Auction in that choose Lane and Freight Type PTL")
    public void click_on_auction_in_that_choose_lane_and_freight_type_ptl() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")){
                browser("chrome", Constant.userDev, Constant.passDev);
            }
            else if (base.env.equals("ai")) {
                browser("chrome", Constant.userThreeProd, Constant.passThreeProd);
            }else if (base.env.equals("tech")) {
                browser("chrome",Constant.userTech,Constant.passTech);
            }
            else {
                browser("chrome",Constant.userSite,Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        auction = new AuctionFTLPage(driver);
        auctionScheduledPage = new AuctionScheduledPage(driver);
        auction.auctionTab().click();
        auction.createAuctionButton().click();
        auction.searchLaneButton().sendKeys("Air Temple-Lucknow 2");
        Thread.sleep(3000);
        auctionScheduledPage.chooseLane().click();
        Thread.sleep(2000);
        auctionScheduledPage.pickUpPoint().click();
        auctionScheduledPage.selectPickUpPoint().click();
        Thread.sleep(2000);
        auctionScheduledPage.dropPoints().click();
        auctionScheduledPage.selectDropPoint().click();
        auctionScheduledPage.freightType().click();
        auctionScheduledPage.PTL().click();
        auctionScheduledPage.transportMode().click();
        auctionScheduledPage.selectTransport().click();
        Thread.sleep(2000);
        auctionScheduledPage.enterWeight().sendKeys("1");
        Thread.sleep(2000);
        auctionScheduledPage.enterVolume().sendKeys("1");
        auction.placementDateAndTimeAuction().click();
        Thread.sleep(2000);
        String text = driver.findElement(By.cssSelector("button[class$='daySelected']>span[class^='MuiIconButton']>p")).getText();
        System.out.println(text);
        int i = Integer.valueOf(text);
        if (text.equals("30") || text.equals("31")) {
            driver.findElements(By.cssSelector("button[class*='CalendarHeader']")).get(1).click();
            driver.findElements(By.cssSelector("button[class$='kersDay-day']")).get(0).click();
        } else {
            driver.findElements(By.xpath("//button[contains(@class,'daySelected')]//following::button")).get(0).click();
        }
    }

    @When("Start Bidding with PerKG criteria and LogOut TMS")
    public void start_bidding_with_per_kg_criteria_and_log_out_tms() throws Throwable {
        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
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
        auction.dateOkButtonPlacement().click();
        auction.ceilingPriceButton().sendKeys("1000");
        auctionScheduledPage.biddingField().click();
        auctionScheduledPage.perKG().click();
        auction.durationButton().sendKeys("3");
        auctionScheduledPage.scheduledType().click();
        auctionScheduledPage.selectScheduled().click();
        auctionScheduledPage.scheduledDateAndTime().click();

        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        Thread.sleep(3000);
        WebElement pointer = driver.findElement(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']"));
        act = new Actions(driver);
        act.click(pointer).perform();
        Thread.sleep(2000);
        String minutes = driver.findElement(By.cssSelector("span>h3[class*='toolbarBtnSelected']")).getText();
        System.out.println(minutes);
        int min = Integer.valueOf(minutes);
        if (min >= 15 && min <= 30) {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .toLeftOf(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();
        } else if (min >= 50 && min < 55) {
            WebElement tar = driver.findElement(By.xpath("//span[text()='55']"));
            act.dragAndDrop(pointer, tar).perform();
        }
        else if(min>=35) {
            if(min >=35 && min <=40) {
                WebElement tar = driver.findElement(By.xpath("//span[text()='45']"));
                act.dragAndDrop(pointer, tar).perform();
            }
            else {
                WebElement tar = driver.findElement(By.xpath("//span[text()='50']"));
                act.dragAndDrop(pointer, tar).perform();
            }
        }
        else {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .near(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();
            System.out.println("Hii");
        }
        Thread.sleep(2000);
        auction.dateOkButtonPlacement().click();
        Thread.sleep(2000);
        auctionScheduledPage.blueBtn().click();
        Thread.sleep(5000);
        auctionScheduledPage.orangeOkBtn().click();
        Thread.sleep(2000);
        auction.logInIcon().click();
        auction.logOutButton().click();
    }

    @When("Logon to Partners and click the Auction Management tab")
    public void logon_to_partners_and_click_the_auction_management_tab() throws Throwable {
        Thread.sleep(2000);
        auction.partnerLoginLiv().click();
        Thread.sleep(2000);
        auction.userNamePartner().sendKeys("safexpress@gmail.com");
        auction.passwordPartner().sendKeys("Test@123");
        auction.loginBtnPartner().click();
        Thread.sleep(4000);
        auctionScheduledPage.PMS().click();
    }

    @Then("Verify the Scheduled status on Scheduled Tab")
    public void verify_the_scheduled_status_on_scheduled_tab() throws Throwable {
        Thread.sleep(2000);
        auction.auctionManagement().click();
        Thread.sleep(200000);
        auctionScheduledPage.runningMenu().click();
        Utils.waitForSeconds(driver, 65);
        auctionScheduledPage.closedMenu().click();
    }

    /*AuctionPTLWithFixedCriteria*/

    @Given("Click on Auction and choose the Lane and Freight Type PTL")
    public void click_on_auction_and_choose_the_lane_and_freight_type_ptl() throws Throwable {
        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")){
                browser("chrome", Constant.userDev, Constant.passDev);
            }
            else if (base.env.equals("ai")) {
                browser("chrome", Constant.userThreeProd, Constant.passThreeProd);
            }
            else if (base.env.equals("tech")) {
                browser("chrome",Constant.userTech,Constant.passTech);
            }
            else {
                browser("chrome",Constant.userSite,Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        auction = new AuctionFTLPage(driver);
        auctionScheduledPage = new AuctionScheduledPage(driver);
        auction.auctionTab().click();
        auction.createAuctionButton().click();
        auction.searchLaneButton().sendKeys("Air Temple-Lucknow 2");
        Thread.sleep(3000);
        auctionScheduledPage.chooseLane().click();
        Thread.sleep(2000);
        auctionScheduledPage.pickUpPoint().click();
        auctionScheduledPage.selectPickUpPoint().click();
        Thread.sleep(2000);
        auctionScheduledPage.dropPoints().click();
        auctionScheduledPage.selectDropPoint().click();
        auctionScheduledPage.freightType().click();
        auctionScheduledPage.PTL().click();
        auctionScheduledPage.transportMode().click();
        auctionScheduledPage.selectTransport().click();
        Thread.sleep(2000);
        auctionScheduledPage.enterWeight().sendKeys("1");
        Thread.sleep(2000);
        auctionScheduledPage.enterVolume().sendKeys("1");
        auction.placementDateAndTimeAuction().click();
        String text = driver.findElement(By.cssSelector("button[class$='daySelected']>span[class^='MuiIconButton']>p")).getText();
        System.out.println(text);
        int i = Integer.valueOf(text);
        if (text.equals("30") || text.equals("31")) {
            driver.findElements(By.cssSelector("button[class*='CalendarHeader']")).get(1).click();
            driver.findElements(By.cssSelector("button[class$='kersDay-day']")).get(0).click();
        } else {
            driver.findElements(By.xpath("//button[contains(@class,'daySelected')]//following::button")).get(0).click();
        }
    }

    @When("Start Bidding with Fixed criteria and LogOut on TMS")
    public void start_bidding_with_fixed_criteria_and_log_out_on_tms() throws Throwable {
        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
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
        auction.dateOkButtonPlacement().click();
        auction.ceilingPriceButton().sendKeys("1000");
        auctionScheduledPage.biddingField().click();
        driver.findElement(By.xpath("//div[text()='Fixed']")).click();
        auction.durationButton().sendKeys("3");
        auctionScheduledPage.scheduledType().click();
        auctionScheduledPage.selectScheduled().click();
        auctionScheduledPage.scheduledDateAndTime().click();
        try {
            javaScriptClick(driver.findElements(By.cssSelector("div[role='tablist']>button")).get(1));
        } catch (IndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        Thread.sleep(3000);
        WebElement pointer = driver.findElement(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']"));
        act = new Actions(driver);
        act.click(pointer).perform();
        Thread.sleep(2000);
        String minutes = driver.findElement(By.cssSelector("span>h3[class*='toolbarBtnSelected']")).getText();
        System.out.println(minutes);
        int min = Integer.valueOf(minutes);
        if (min >= 15 && min <= 30) {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .toLeftOf(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();
        } else if (min >= 50 && min < 55) {
            WebElement tar = driver.findElement(By.xpath("//span[text()='55']"));
            act.dragAndDrop(pointer, tar).perform();
        }
        else if(min>=35) {
            if(min >=35 && min <=40) {
                WebElement tar = driver.findElement(By.xpath("//span[text()='45']"));
                act.dragAndDrop(pointer, tar).perform();
            }
            else {
                WebElement tar = driver.findElement(By.xpath("//span[text()='50']"));
                act.dragAndDrop(pointer, tar).perform();
            }
        }
        else {
            WebElement tar = driver.findElement(RelativeLocator.with(By.xpath("//div[contains(@class,'thumb')]//following::span"))
                    .near(By.cssSelector("div[class*='MuiPickersClockPointer-thumb']")));
            act.dragAndDrop(pointer, tar).perform();
            System.out.println("Hii");
        }
        Thread.sleep(2000);
        auction.dateOkButtonPlacement().click();
        Thread.sleep(2000);
        auctionScheduledPage.blueBtn().click();
        Thread.sleep(5000);
        auctionScheduledPage.orangeOkBtn().click();
        Thread.sleep(2000);
        auction.logInIcon().click();
        auction.logOutButton().click();
    }

    @When("LogOn to Partners and Click on auction management")
    public void log_on_to_partners_and_click_on_auction_management() throws Throwable {
        Thread.sleep(2000);
        auction.partnerLoginLiv().click();
        Thread.sleep(2000);
        auction.userNamePartner().sendKeys("safexpress@gmail.com");
        auction.passwordPartner().sendKeys("Test@123");
        auction.loginBtnPartner().click();
        Thread.sleep(4000);
        auctionScheduledPage.PMS().click();
    }

    @Then("Verify the Scheduled status")
    public void verify_the_scheduled_status() throws Throwable {
        Thread.sleep(2000);
        auction.auctionManagement().click();
        Thread.sleep(200000);
        auctionScheduledPage.runningMenu().click();
        Utils.waitForSeconds(driver, 65);
        auctionScheduledPage.closedMenu().click();
    }
}