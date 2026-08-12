package stepDefinitions;

import cucumber.api.junit.Cucumber;
import io.cucumber.java.en.*;
import io.cucumber.java.ja.前提;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import pageObjects.AuctionFTLPage;
import resources.*;

import java.io.IOException;
import java.security.Key;
import java.time.Duration;
import java.util.List;
import java.util.Random;

@RunWith(Cucumber.class)
public class AuctionFTLStepDef extends base {

    AuctionFTLPage auctionPage;

    public static String orderCodeAucFTL;
    public static String orderCodeAucPTL1;

    SendMailWithAttachedReport sendMailWithAttachedReport = new SendMailWithAttachedReport();

    public AuctionFTLStepDef() throws IOException, InterruptedException {
        {
            auctionPage = new AuctionFTLPage(driver);
        }
    }

    @Given("^Click the auction management button and click on create auction button$")
    public void click_the_auction_management_button_and_click_on_create_auction_button() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("chrome", Constant.userDev, Constant.passDev);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSixProd, Constant.passSixProd);
            } else if (base.env.equals("tech")) {
                browser("chrome", Constant.userTech, Constant.passTech);
            } else {
                browser("chrome", Constant.userSite, Constant.passSite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        auctionPage = new AuctionFTLPage(driver);
        Thread.sleep(5000);
        auctionPage.auctionTab().click();
        auctionPage.createAuctionButton().click();


    }

    @When("^Passing the values of lane (.+), (.+), (.+), (.+), (.+),(.+), (.+)$")
    public void passing_the_values_of_lane(String searchLane, String pickUpPoints, String dropPoints, String freightType, String transportationMode, String vehicleType, String numberOfVehicles) throws Throwable {

        try {

            if (driver.getCurrentUrl().contains("site")) {
                driver.findElement(By.xpath("//*[@placeholder='Enter Lane']")).sendKeys("Haridwar-Huda_Metro");
                driver.findElement(By.xpath("//*[text()='Haridwar-Huda_Metro']")).click();
            } else {
                auctionPage.searchLaneButton().sendKeys(searchLane);
                List<WebElement> opt = auctionPage.auctionLaneSuggest();
                for (WebElement au : opt) {
                    String txt = au.getText();
                    if (txt.equals("Haridwar-Huda_Metro&Station")) {
                        au.click();
                        Utils.waitForSeconds(driver, 3);
                        break;}}}

            if (driver.getCurrentUrl().contains("site")) {
                driver.findElement(By.xpath("//*[text()='Select Pickup Points']")).click();
                driver.findElement(By.xpath("//*[text()='Haridwar']")).click();
            } else {
                auctionPage.auctionPickUpPoints().sendKeys(pickUpPoints, Keys.ARROW_DOWN, Keys.TAB);
            }

            if (driver.getCurrentUrl().contains("site")) {
                driver.findElement(By.xpath("//*[text()='Select Drop Points']")).click();
                driver.findElement(By.xpath("//*[text()='Huda_Metro']")).click();
            } else {
                auctionPage.auctionDropPoints().sendKeys(dropPoints, Keys.TAB, Keys.TAB);
            }
            auctionPage.freightTypeForAuction().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            auctionPage.vehicleTypeForAuction().sendKeys(vehicleType, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            auctionPage.numberOfVehiclesForAuction().sendKeys(numberOfVehicles, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            auctionPage.placementDateAndTimeAuction().click();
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
            auctionPage.dateOkButtonPlacement().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Enter the value of auction detail (.+), (.+), (.+)$")
    public void enter_the_value_of_auction_detail(String ceilingPrice, String duration, String scheduleType) throws Throwable {

        try {
            auctionPage.ceilingPriceButton().sendKeys(ceilingPrice);
            Utils.waitForSeconds(driver, 1);
            auctionPage.durationButton().sendKeys(duration);
            Utils.waitForSeconds(driver, 1);
            auctionPage.scheduleTypeButton().sendKeys(scheduleType, Keys.ARROW_DOWN, Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("^Click on start button and click on popup ok button and click on login icon and logout button$")
    public void click_on_start_button_and_click_on_popup_ok_button_and_click_on_login_icon_and_logout_button() throws Throwable {

        try {
            auctionPage.startButton().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.popupOkButton().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.logInIcon().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.logOutButton().click();
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click the partner login and pass the user name and password and click on partner management image (.+), (.+)$")
    public void click_the_partner_login_and_pass_the_user_name_and_password_and_click_on_partner_management_image(String username, String password) throws Throwable {

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://partners.gobolt.live/");
                auctionPage.partnerLoginLiv().click();
                Utils.waitForSeconds(driver, 3);
                auctionPage.userNamePartner().sendKeys("delex@gmail.com");
                Utils.waitForSeconds(driver, 3);
                auctionPage.passwordPartner().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 3);
                auctionPage.loginBtnPartner().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 1);

            } else if (driver.getCurrentUrl().contains("ai")) {

                driver.navigate().to("https://app.gobolt.partners/");
                Thread.sleep(3000);
                auctionPage.partnerLoginButton().click();
                Utils.waitForSeconds(driver, 3);
                auctionPage.userNamePartner().sendKeys(username);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordPartner().sendKeys(password);
                Utils.waitForSeconds(driver, 1);
                auctionPage.loginBtnPartner().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 1);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://partners.gobolt.tech/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 2);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 10);
                driver.findElement(By.xpath("//*[contains(text(),'Partner Management Solution')]")).click();
                Utils.waitForSeconds(driver, 3);


            }
        } catch (
                Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click on auction button and click on running and click on auction view button and pass the bid value (.+)$")
    public void click_on_auction_button_and_click_on_running_and_click_on_auction_view_button_and_pass_the_bid_value
            (String bidValue) throws Throwable {


        try {
            Thread.sleep(5000);
            auctionPage.auctionManagement().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.runningAuction().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.auctionViewButton().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.bidPriceForAuction().sendKeys("1000");
            Utils.waitForSeconds(driver, 3);
            auctionPage.submitButtonForAuction().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.successOkButtonForBid().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.logInIconPartner().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.logOutPartner().click();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on logout from partner and login to tms login and pass the values (.+), (.+)$")
    public void click_on_logout_from_partner_and_login_to_tms_login_and_pass_the_values(String usernameTms, String
            passwordTms) throws Throwable {


        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://tms.gobolt.live/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginLiv().click();
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLogInUserName().sendKeys("vijayaragavan");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLogInPassword().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLogInButton().click();
                Thread.sleep(10000);
                driver.findElement(By.xpath("//*[text()='Transport Management Solution']")).click();
                Utils.waitForSeconds(driver, 5);
            }


            else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://tms.gobolt.tech/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("vijayraghav@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 7);
                auctionPage.loginButtonForPartnerTech().click();
                Thread.sleep(5000);
                driver.findElement(By.xpath("//*[text()='Transport Management Solution']")).click();
                Utils.waitForSeconds(driver, 5);}

              else if (driver.getCurrentUrl().contains("site")) {

                    driver.navigate().to("https://tms.gobolt.site/");
                    Utils.waitForSeconds(driver, 3);
                    auctionPage.tmsLoginTech().click();
                    Utils.waitForSeconds(driver, 2);
                    auctionPage.userNameSite().sendKeys("vijay1@yopmail.com");
                    Utils.waitForSeconds(driver, 2);
                    auctionPage.passwordSite().sendKeys("Test@123");
                    Utils.waitForSeconds(driver, 7);
                    auctionPage.loginButtonSite().click();
                    Thread.sleep(7000);
                    driver.findElement(By.xpath("//*[text()='Transport Management Solution']")).click();
                    Utils.waitForSeconds(driver, 5);
                }

              else  {
                Thread.sleep(5000);
                driver.navigate().to("https://tms.gobolt.ai/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys(usernameTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(passwordTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Click the auction management button and click the view button and click on terminate button$")
    public void click_the_auction_management_button_and_click_the_view_button_and_click_on_terminate_button() throws
            Throwable {


        try {
            auctionPage.auctionTab().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.bidViewButton().click();
            Utils.waitForSeconds(driver, 53);
            auctionPage.terminateButtonAuction().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.proceedButton().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.terminateSuccessOk().click();
            Utils.waitForSeconds(driver, 3);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto filter button and click on transit and search lane pass the value$")
    public void goto_filter_button_and_click_on_transit_and_search_lane_pass_the_value() throws Throwable {

        try {

            auctionPage.filterButtonFTLpro().click();
            Thread.sleep(2000);
            auctionPage.transitButtonFtl().click();
            driver.findElement(By.xpath("//*[text()='Scheduled']")).click();
            Thread.sleep(2000);
            auctionPage.enterLaneFtl().sendKeys("Haridwar-Huda_Metro&Station");
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto from date to date and click on apply filter button$")
    public void goto_from_date_to_date_and_click_on_apply_filter_button() throws Throwable {

        auctionPage.fromDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.toDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.applyFilterFtl().click();
        Thread.sleep(7000);
        auctionPage.filterButtonFTLpro().click();
        Thread.sleep(2000);
        auctionPage.clearButtonFtl().click();
        Thread.sleep(3000);
        auctionPage.transitButtonFtl().click();
        driver.findElement(By.xpath("//*[text()='Live']")).click();
        Thread.sleep(2000);
        auctionPage.enterLaneFtl().sendKeys("Haridwar-Huda_Metro&Station");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        auctionPage.fromDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.toDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.applyFilterFtl().click();
        Thread.sleep(7000);

    }

    @And("^Again goto filter button and transit and search lane send the values$")
    public void again_goto_filter_button_and_transit_and_search_lane_send_the_values() throws Throwable {

        auctionPage.filterButtonFTLpro().click();
        Thread.sleep(2000);
        auctionPage.clearButtonFtl().click();
        Thread.sleep(3000);
        auctionPage.transitButtonFtl().click();
        driver.findElement(By.xpath("//*[text()='Completed']")).click();
        Thread.sleep(2000);
        auctionPage.enterLaneFtl().sendKeys("Haridwar-Huda_Metro&Station");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        auctionPage.fromDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.toDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.applyFilterFtl().click();
        Thread.sleep(7000);

        auctionPage.filterButtonFTLpro().click();
        Thread.sleep(2000);
        auctionPage.clearButtonFtl().click();
        Thread.sleep(3000);
        auctionPage.transitButtonFtl().click();
        driver.findElement(By.xpath("//*[text()='Cancelled']")).click();
        Thread.sleep(2000);
        auctionPage.enterLaneFtl().sendKeys("Haridwar-Huda_Metro&Station");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        auctionPage.fromDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.toDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.applyFilterFtl().click();
        Thread.sleep(7000);
    }

    @And("^Finally goto clear and click on auction button$")
    public void finally_goto_clear_and_click_on_auction_button() throws Throwable {

        auctionPage.filterButtonFTLpro().click();
        Thread.sleep(2000);
        auctionPage.clearButtonFtl().click();
        Thread.sleep(3000);
        auctionPage.transitButtonFtl().click();
        driver.findElement(By.xpath("//*[text()='Closed']")).click();
        Thread.sleep(2000);
        auctionPage.enterLaneFtl().sendKeys("Haridwar-Huda_Metro&Station");
        driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        Thread.sleep(3000);
        auctionPage.fromDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.toDateFtl().click();
        auctionPage.dateOkButtonFtl().click();
        Thread.sleep(2000);
        auctionPage.applyFilterFtl().click();
        Thread.sleep(7000);
        auctionPage.auctionTab().click();
        Thread.sleep(2000);
        auctionPage.auctionListingFtl().click();
        Thread.sleep(3000);
        auctionPage.nextPageFtl().click();
        Thread.sleep(10000);
        auctionPage.nextPageFtl().click();
        Thread.sleep(10000);
        auctionPage.previousPageFtl().click();

    }


    //PTL
    @Given("^Goto the auction management button and goto create auction button for ptl and pass the values(.+), (.+), (.+), (.+)$")
    public void goto_the_auction_management_button_and_goto_create_auction_button_for_ptl_and_pass_the_values
    (String searchLane, String pickUpPoints, String dropPoints, String freightType) throws Throwable {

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

        auctionPage = new AuctionFTLPage(driver);
        Utils.waitForSeconds(driver, 10);
        auctionPage.auctionTabPTL().click();
        Utils.waitForSeconds(driver, 1);
        auctionPage.createAuctionButtonPTL().click();
        Utils.waitForSeconds(driver, 1);
        auctionPage.searchLaneButtonPTL().sendKeys(searchLane);
        List<WebElement> opt = auctionPage.auctionLaneSuggestPTL();
        for (WebElement auptl : opt) {
            String txt = auptl.getText();
            if (txt.equals("Haridwar-Huda_Metro&Station")) {
                auptl.click();
                Utils.waitForSeconds(driver, 1);
                break;
            }
        }
        /*if (driver.getCurrentUrl().contains("tech")) {
            driver.findElement(By.xpath("//*[text()='Select Pickup Points']")).click();
            driver.findElement(By.xpath("//*[text()='Haridwar']")).click();
        }*/

        if (driver.getCurrentUrl().contains("site")) {
            driver.findElement(By.xpath("//*[text()='Select Pickup Points']")).click();
            driver.findElement(By.xpath("//*[text()='Haridwar']")).click();
        } else {
            Utils.waitForSeconds(driver, 2);
            auctionPage.auctionPickUpPointsPTL().sendKeys(pickUpPoints, Keys.ARROW_DOWN, Keys.TAB);
        }
        Utils.waitForSeconds(driver, 2);
        auctionPage.auctionDropPointsPTL().sendKeys(dropPoints, Keys.TAB, Keys.TAB);
        Utils.waitForSeconds(driver, 1);
        auctionPage.freightTypeForAuctionPTL().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ENTER);
        Utils.waitForSeconds(driver, 1);

    }

    @And("^Goto the values of lane for ptl (.+)$")
    public void goto_the_values_of_lane_for_ptl(String transportModePTL) throws Throwable {

        try {
            auctionPage.transportModePTL().sendKeys(transportModePTL, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the value of auction detail for ptl (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void goto_the_value_of_auction_detail_for_ptl(String weight, String volume, String ceilingPrice, String
            biddingRate, String duration, String scheduleType) throws Throwable {

        try {
            auctionPage.weightForPTL().sendKeys(weight);
            Utils.waitForSeconds(driver, 1);
            auctionPage.volumeForPTL().sendKeys(volume);
            Utils.waitForSeconds(driver, 1);
            auctionPage.placementDateAndTimeAuctionPTL().click();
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
            auctionPage.dateOkButtonPlacementPTL().click();
            auctionPage.ceilingPriceButtonPTL().sendKeys(ceilingPrice);
            Utils.waitForSeconds(driver, 1);
            auctionPage.biddingRatePTL().sendKeys(biddingRate, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 1);
            auctionPage.durationButtonPTL().sendKeys(duration);
            Utils.waitForSeconds(driver, 1);
            auctionPage.scheduleTypeButtonPTL().sendKeys(scheduleType, Keys.ARROW_DOWN, Keys.ENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto start button and click on popup ok button and click on login icon and logout button for ptl$")
    public void goto_start_button_and_click_on_popup_ok_button_and_click_on_login_icon_and_logout_button_for_ptl() throws
            Throwable {

        try {
            auctionPage.startButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.popupOkButtonPTL().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.logInIconPTL().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.logOutButtonPTL().click();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the partner login and pass the user name and password and click on partner management image for ptl (.+), (.+)$")
    public void goto_the_partner_login_and_pass_the_user_name_and_password_and_click_on_partner_management_image_for_ptl
            (String username, String password) throws Throwable {

        try {
            if (driver.getCurrentUrl().contains("live")) {
                driver.navigate().to("https://partners.gobolt.live/");
                auctionPage.partnerLoginLiv().click();
                Utils.waitForSeconds(driver, 3);
                auctionPage.userNamePartnerPTL().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordPartnerPTL().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginBtnPartner().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[text()='Partner Management Solution']")).click();
                Utils.waitForSeconds(driver, 3);

            } else if (driver.getCurrentUrl().contains("ai")) {

                driver.navigate().to("https://app.gobolt.partners/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 3);
                auctionPage.userNameTmsPTL().sendKeys(username);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(password);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 3);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.cssSelector("img.img-fluid")).click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.cssSelector("img.img-fluid")).click();
                Utils.waitForSeconds(driver, 2);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto auction button and click on running and click on auction view button and pass the bid value (.+)$")
    public void goto_auction_button_and_click_on_running_and_click_on_auction_view_button_and_pass_the_bid_value
            (String bidValue) throws Throwable {

        try {
            Thread.sleep(2000);
            auctionPage.auctionManagementPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.runningAuctionPTL().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.auctionViewButtonPTL().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.bidPriceForAuctionPTL().sendKeys("2000");
            Utils.waitForSeconds(driver, 2);
            auctionPage.submitButtonForAuctionPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.successOkButtonForBidPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logInIconPartnerPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logOutPartnerPTL().click();
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Goto on logout from partner and login to tms login and pass the values (.+), (.+)$")
    public void goto_on_logout_from_partner_and_login_to_tms_login_and_pass_the_values(String usernameTms, String
            passwordTms) throws Throwable {


        try {

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://auth.gobolt.live/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginLiv().click();
                Thread.sleep(2000);
                auctionPage.tmsLogInUserNamePTL().sendKeys("vijayaragavan");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInPasswordPTL().sendKeys("Test@123");
                Thread.sleep(3000);
                auctionPage.tmsLogInButton().click();
                Thread.sleep(8000);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("vijayraghav@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 2);
                Thread.sleep(7000);
                auctionPage.tmsImagePTL().click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameSite().sendKeys("vijay1@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordSite().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 7);
                auctionPage.loginButtonSite().click();
                Thread.sleep(5000);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);
            }

            else  {

                driver.navigate().to("https://tms.gobolt.ai/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys(usernameTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(passwordTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.cssSelector("img.img-fluid")).click();
                Utils.waitForSeconds(driver, 5);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the auction management button and click the view button and click on terminate button$")
    public void goto_the_auction_management_button_and_click_the_view_button_and_click_on_terminate_button() throws
            Throwable {

        try {


            auctionPage.auctionTabPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.viewButtonPtlTerminate().click();
            Utils.waitForSeconds(driver, 50);
            auctionPage.terminateButtonAuctionPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.proceedButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.terminateSuccessOkPTL().click();
            Utils.waitForSeconds(driver, 2);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Given("^Goto the auction management button and goto create auction button$")
    public void goto_the_auction_management_button_and_goto_create_auction_button() throws Throwable {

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

        auctionPage = new AuctionFTLPage(driver);
        Utils.waitForSeconds(driver, 8);
        auctionPage.auctionTab2FTLpro().click();
        Utils.waitForSeconds(driver, 2);
        auctionPage.createAuction2FTLpro().click();
        Utils.waitForSeconds(driver, 2);

    }

    @And("^Send the values of the lane in auction(.+)$")
    public void send_the_values_of_the_lane_in_auction(String searchLane2) throws Throwable {

        try {
            auctionPage.enterLaneButtonFTLpro().sendKeys(searchLane2);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Send the values for pick up points (.+), (.+), (.+), (.+), (.+)$")
    public void send_the_values_for_pick_up_points(String pickupPoints2, String dropPoints2, String freightType, String vehicleType, String numberOfVehicles) throws Throwable {


        try {
            Utils.waitForSeconds(driver, 3);
            auctionPage.pickupPointsLaneFTLpro().sendKeys(pickupPoints2, Keys.ARROW_DOWN, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.xpath("//*[text()='Select Drop Points']")).click();
                driver.findElement(By.xpath("//*[text()='Sadar Bazar']")).click();
            } else {
                auctionPage.dropPointsLaneFTLpro().sendKeys(dropPoints2, Keys.ARROW_DOWN, Keys.TAB);
                Utils.waitForSeconds(driver, 3);
            }
            auctionPage.freightTypeLaneFTLpro().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            auctionPage.vehicleTypeLaneFTLpro().sendKeys(vehicleType, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            auctionPage.numberOfVehiclesFTLpro().sendKeys(numberOfVehicles, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            auctionPage.dateAndTimeForLaneFTLpro().click();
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
            auctionPage.dateOkButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Send the value for auction (.+), (.+), (.+)$")
    public void send_the_value_for_auction(String ceilingPrice, String duration, String scheduleType) throws
            Throwable {

        try {
            auctionPage.ceilingPriceFTLpro().sendKeys(ceilingPrice);
            Utils.waitForSeconds(driver, 2);
            auctionPage.durationTimeButtonFTLpro().sendKeys(duration);
            Utils.waitForSeconds(driver, 2);
            auctionPage.scheduleTypeFTLpro().sendKeys(scheduleType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            auctionPage.startButtonForAuctionFTLpro().click();
            Thread.sleep(4000);
            auctionPage.popupOkForAuctionCreationFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.logInIconButtonFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logOutIconButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click on partner login and pass the value (.+), (.+)$")
    public void click_on_partner_login_and_pass_the_value(String username, String password) throws Throwable {

        try {
            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://partners.gobolt.live/");
                Thread.sleep(5000);
                auctionPage.partnerLoginLiv().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameForPartnerFTLpro().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordForPartnerFTLpro().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginBtnPartner().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.cssSelector("img.img-fluid")).click();
                Utils.waitForSeconds(driver, 4);

            } else if (driver.getCurrentUrl().contains("ai")) {

                driver.navigate().to("https://app.gobolt.partners/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys(username);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(password);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                auctionPage.dashBoardTextPartner().click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.cssSelector("img.img-fluid")).click();
                Utils.waitForSeconds(driver, 4);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                auctionPage.dashBoardTextPartner().click();
                Utils.waitForSeconds(driver, 2);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click the auction button$")
    public void click_the_auction_button_and_bid_the_value() throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.auctionManagementButtonFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.runningAuctionInPartnerFTLpro().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto scheduled button and click on running action in partner and click view button(.+)$")
    public void goto_scheduled_button_and_click_on_running_action_in_partner_and_click_view_button(String bidValue) throws Throwable {

        try {
            auctionPage.viewButtonRunningFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.bidPriceButtonFTLpro().sendKeys("3000");
            Utils.waitForSeconds(driver, 2);
            auctionPage.submitButtonForBidFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.successOkForBidFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logInIconPartnerFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logOutPartnerButtonFTLpro().click();
            Utils.waitForSeconds(driver, 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click the tms login button and pass the values (.+), (.+)$")
    public void click_the_tms_login_button_and_pass_the_values(String usernameTms, String passwordTms) throws
            Throwable {

        try {

            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://auth.gobolt.live/");
                Thread.sleep(5000);
                auctionPage.tmsLoginLiv().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTmsFTLpro().sendKeys("vijayaragavan");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsFTLpro().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLogInButton().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("vijayraghav@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 2);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameSite().sendKeys("vijay1@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordSite().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 7);
                auctionPage.loginButtonSite().click();
                Thread.sleep(7000);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);
            }

            else  {

                driver.navigate().to("https://tms.gobolt.ai/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys(usernameTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(passwordTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click the raise order button and view order button and click on details button(.+)$")
    public void click_the_raise_order_button_and_view_order_button_and_click_on_details_button(String searchLane2) throws
            Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.auctionTab2FTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonFTLpro().sendKeys(searchLane2);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.applyFilterFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.viewBtnForRaiseOrderFTLpro().click();
            Utils.waitForSeconds(driver, 30);
            driver.navigate().refresh();
            Thread.sleep(3000);
            driver.navigate().refresh();
            Thread.sleep(7000);
            auctionPage.raiseOrderForShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.raiseOrderSuccessButtonFTLpro().click();
            Utils.waitForSeconds(driver, 7);
            auctionPage.filterButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.clearButtonFtl().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonFTLpro().sendKeys(searchLane2);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.applyFilterFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.viewButtonFtlPro().click();
            Utils.waitForSeconds(driver, 3);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 10);
            auctionPage.viewOrderForFtlPro().click();
            Utils.waitForSeconds(driver, 7);
            driver.navigate().refresh();
            Utils.waitForSeconds(driver, 3);
            auctionPage.detailsButtonForShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.shipmentButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.saveButtonForShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.operationSuccessOkFTLpro().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto dispatch management icon and click on inbound and click on filter and pass the value and apply filter (.+)$")
    public void goto_dispatch_management_icon_and_click_on_inbound_and_click_on_filter_and_pass_the_value_and_apply_filter
            (String searchLane2) throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.dispatchMgntButtonFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.inboundButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonFTLpro().sendKeys(searchLane2);
            auctionPage.laneSuggestButtonFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.applyFilterFTLpro().click();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto gatein and click on shipment code and place the shipment(.+), (.+), (.+), (.+)$")
    public void goto_gatein_and_click_on_shipment_code_and_place_the_shipment(String vehicleNumber, String driverName, String driverNumber, String sourceType) throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.gateInButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.shipmentCheckBoxFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.placeOrderButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.vehicleNumberFTLpro().sendKeys("VJ01AA" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            auctionPage.createVehicleFtlPro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.sourceTypeFTLpro().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            auctionPage.createButtonFTLpro().click();
            Thread.sleep(7000);
            auctionPage.driverNameForShipmentFTLpro().sendKeys(driverName);
            Utils.waitForSeconds(driver, 2);
            auctionPage.driverNoForShipmentFTLpro().sendKeys("989898" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 2);
            auctionPage.placeOrderShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.vehicleTrackFTLpro().click();
            Utils.waitForSeconds(driver, 4);
            String textValue = auctionPage.successBoxAucPTL().getText();
            String codeWithBrackets = textValue.split(" ")[1];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeAucFTL = removeBracket.replace(")", "");
            System.out.println(orderCodeAucFTL);
            auctionPage.orderPlacementSuccessButtonFTLpro().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto dispatch button and gate out button and provide details(.+), (.+)$")
    public void goto_dispatch_button_and_gate_out_button_and_provide_details(String orderCodeFTL, String
            referenceId) throws Throwable {

        try {
            auctionPage.dispatchButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.selectOrderCodeAucPTL1().sendKeys(orderCodeFTL, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchOrderCodeAucPTL1().sendKeys(orderCodeAucFTL);
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchBtnOrderCodeAucPTL1().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.gateOutButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.shipmentDispatchButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.referenceIdShipmentFTLpro().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 2);
            auctionPage.startTripCheckBoxFTLpro().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^check the dispatch created successfully and close the button$")
    public void check_the_dispatch_created_successfully_and_close_the_button() throws Throwable {

        try {
            auctionPage.dispatchButtonGateOutFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.messageCreationGateOutFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.successOkButtonGateOutFTLpro().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto freight order button and click on order listing and click the filter button$")
    public void goto_freight_order_button_and_click_on_order_listing_and_click_the_filter_button() throws Throwable {

        try {
            auctionPage.freightOrderButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.orderListingForShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterForListFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterEnterOrderCodePTL1().sendKeys(orderCodeAucFTL);
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto search lane and pass the value and apply filter and click details button (.+)$")
    public void goto_search_lane_and_pass_the_value_and_apply_filter_and_click_details_button(String searchLane2) throws
            Throwable {

        try {
            auctionPage.filterOrderButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.detailsButtonFinalFTLpro().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto action button and goto report vehicle then click on submit button and ok button$")
    public void goto_action_button_and_goto_report_vehicle_then_click_on_submit_button_and_ok_button() throws
            Throwable {

        try {
            auctionPage.actionBtnFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.reportVehicleBtnFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.submitButtonShipmentFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.reportSuccessOKButtonFTLpro().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto action again and click on mark delivered and click on submit button and click on delivered success ok button$")
    public void goto_action_again_and_click_on_mark_delivered_and_click_on_submit_button_and_click_on_delivered_success_ok_button
            () throws Throwable {

        try {
            auctionPage.clickActionAgainFTLpro().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.deliveredMarkButtonFTLpro().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.submitButtonFinal2FTLpro().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.reportSuccessOk2FTLpro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.backButtonFTLpro().click();
            Utils.waitForSeconds(driver, 4);
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Given("^Click the auction management button and click create auction button$")
    public void click_the_auction_management_button_and_click_create_auction_button() throws Throwable {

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
        auctionPage = new AuctionFTLPage(driver);
        Utils.waitForSeconds(driver, 10);
        auctionPage.auctionTabPTL().click();
        Utils.waitForSeconds(driver, 2);
        auctionPage.createAuctionPTL().click();
        Utils.waitForSeconds(driver, 2);

    }

    @And("^Pass the values of the lane in auction (.+), (.+), (.+), (.+)$")
    public void pass_the_values_of_the_lane_in_auction(String searchLane3, String pickupPoints3, String
            dropPoints3, String freightType) throws Throwable {

        try {
            auctionPage.enterLaneButtonPTL().sendKeys(searchLane3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.pickupPointsLanePTL().sendKeys(pickupPoints3, Keys.ARROW_DOWN, Keys.TAB);
            Utils.waitForSeconds(driver, 3);

            if (driver.getCurrentUrl().contains("tech")) {
                driver.findElement(By.xpath("//*[text()='Select Drop Points']")).click();
                driver.findElement(By.xpath("//*[text()='Sadar Bazar']")).click();
            } else {
                auctionPage.dropPointsLanePTL().sendKeys(dropPoints3, Keys.TAB, Keys.TAB);
                Utils.waitForSeconds(driver, 3);
            }
            auctionPage.freightTypeLanePTL().sendKeys(freightType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^click on mode of transport and pass the values (.+)$")
    public void click_on_mode_of_transport_and_pass_the_values(String mode) throws Throwable {

        try {
            auctionPage.transportModePTL().sendKeys(mode, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            auctionPage.dateAndTimeForLanePTL().click();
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
            auctionPage.dateOkButtonPTL().click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Pass the value for auction (.+), (.+), (.+), (.+), (.+), (.+)$")
    public void pass_the_value_for_auction(String weight, String volume, String ceilingPrice, String
            biddingRate, String duration, String scheduleType) throws Throwable {

        try {
            auctionPage.weightForPTLvo().sendKeys(weight);
            Utils.waitForSeconds(driver, 3);
            auctionPage.volumeForPTLvo().sendKeys(volume);
            Utils.waitForSeconds(driver, 3);
            auctionPage.ceilingPricePTL().sendKeys(ceilingPrice);
            Utils.waitForSeconds(driver, 3);
            auctionPage.biddingRatePTLvo().sendKeys(biddingRate, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            auctionPage.durationTimeButtonPTL().sendKeys(duration);
            Utils.waitForSeconds(driver, 3);
            auctionPage.scheduleTypePTL().sendKeys(scheduleType, Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 3);
            auctionPage.startButtonForAuctionPTL().click();
            Thread.sleep(5000);
            auctionPage.popupOkForAuctionCreationPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.logInIconButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.logOutIconButtonPTL().click();
            Utils.waitForSeconds(driver, 5);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto to partner login and send the value (.+), (.+)$")
    public void goto_to_partner_login_and_send_the_value(String username, String password) throws Throwable {

        try {
            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://partners.gobolt.live/");
                Thread.sleep(3000);
                auctionPage.partnerLoginLiv().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameForPartnerPTL().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordForPartnerPTL().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginBtnPartner().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 5);

            } else {

                Thread.sleep(3000);
                driver.navigate().to("https://app.gobolt.partners/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.partnerLogInIconButtonPTL().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameForPartnerPTL().sendKeys(username);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordForPartnerPTL().sendKeys(password);
                Utils.waitForSeconds(driver, 2);
                auctionPage.logInButtonPartnerPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 5);

            }
            if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("//*[@class='img-fluid']")).click();
                Utils.waitForSeconds(driver, 3);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Thread.sleep(3000);
                auctionPage.partnerLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("delexcargo@gmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 7);
                auctionPage.dashBoardTextPartner().click();
                Utils.waitForSeconds(driver, 2);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the auction button and bid the value$")
    public void goto_the_auction_button_and_bid_the_value() throws Throwable {

        try {

            auctionPage.auctionManagementButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.runningAuctionInPartnerPTL().click();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @And("^Click scheduled button and goto running action in partner and click view button (.+)$")
    public void click_scheduled_button_and_goto_running_action_in_partner_and_click_view_button(String bidValue) throws
            Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            auctionPage.viewButtonRunningPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.bidPriceButtonPTL().sendKeys("2000");
            Utils.waitForSeconds(driver, 3);
            auctionPage.submitButtonForBidPTL().click();
            Utils.waitForSeconds(driver, 4);
            auctionPage.successOkForBidPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.logInIconPartnerPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.logOutPartnerButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the tms login button and send the values (.+), (.+)$")
    public void goto_the_tms_login_button_and_send_the_values(String usernameTms, String passwordTms) throws
            Throwable {

        try {

            if (driver.getCurrentUrl().contains("live")) {

                driver.navigate().to("https://auth.gobolt.live/");
                Thread.sleep(5000);
                auctionPage.tmsLoginLiv().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys("vijayaragavan");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Thread.sleep(8000);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);

            } else if (driver.getCurrentUrl().contains("tech")) {

                driver.navigate().to("https://auth.gobolt.tech/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameTech().sendKeys("vijayraghav@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTech().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonForPartnerTech().click();
                Utils.waitForSeconds(driver, 6);
                auctionPage.loginTmsImagePTL().click();
                Utils.waitForSeconds(driver, 3);

            } else if (driver.getCurrentUrl().contains("site")) {

                driver.navigate().to("https://auth.gobolt.site/");
                Utils.waitForSeconds(driver, 3);
                auctionPage.tmsLoginTech().click();
                Utils.waitForSeconds(driver, 2);
                auctionPage.userNameSite().sendKeys("vijay1@yopmail.com");
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordSite().sendKeys("Test@123");
                Utils.waitForSeconds(driver, 7);
                auctionPage.loginButtonSite().click();
                Thread.sleep(5000);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);
            }
            else {

                driver.navigate().to("https://tms.gobolt.ai/");
                Utils.waitForSeconds(driver, 2);
                auctionPage.tmsLogInButtonPTLvo().click();
                Utils.waitForSeconds(driver, 5);
                auctionPage.userNameTmsPTL().sendKeys(usernameTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.passwordTmsPTL().sendKeys(passwordTms);
                Utils.waitForSeconds(driver, 2);
                auctionPage.loginButtonTmsPTL().click();
                Utils.waitForSeconds(driver, 7);
                driver.findElement(By.xpath("(//*[@class='img-fluid'])[1]")).click();
                Utils.waitForSeconds(driver, 5);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto the raise order button and view order button and click on details button (.+), (.+)$")
    public void goto_the_raise_order_button_and_view_order_button_and_click_on_details_button(String searchLane3, String weight) throws Throwable {

        try {
            auctionPage.auctionTabPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonPTLvo().sendKeys(searchLane3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.applyFilterPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.viewBtnForRaiseOrderPTL().click();
            Utils.waitForSeconds(driver, 55);
            driver.navigate().refresh();
            Thread.sleep(3000);
            driver.navigate().refresh();
            Thread.sleep(7000);
            auctionPage.raiseOrderForShipmentPTL().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.raiseOrderSuccessButtonPTL().click();
            Utils.waitForSeconds(driver, 7);
            auctionPage.filterButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.clearButtonFtl().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonPTLvo().sendKeys(searchLane3);
            driver.findElement(By.cssSelector("div[role='listbox'] li")).click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.applyFilterPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.viewButtonFtlProPtl().click();
            Utils.waitForSeconds(driver, 10);
            driver.navigate().refresh();
            Thread.sleep(5000);
            auctionPage.viewOrderForFtlProPtl().click();
            Utils.waitForSeconds(driver, 7);
            driver.navigate().refresh();
            Thread.sleep(5000);
            auctionPage.detailsButtonForShipmentPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.shipmentButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.weightForPTLShipment().sendKeys(weight);
            Utils.waitForSeconds(driver, 2);
            auctionPage.saveButtonForShipmentPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.operationSuccessOkPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click dispatch management icon and click on inbound and click on filter and pass the value and apply filter(.+)$")
    public void click_dispatch_management_icon_and_click_on_inbound_and_click_on_filter_and_pass_the_value_and_apply_filter
            (String searchLane3) throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.dispatchMgntButtonPTL().click();
            Utils.waitForSeconds(driver, 7);
            auctionPage.inboundButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.searchLaneButtonPTLvo().sendKeys(searchLane3);
            Utils.waitForSeconds(driver, 3);
            auctionPage.laneSuggestButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.applyFilterPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click gatein and click on shipment code and place the shipment(.+), (.+), (.+)$")
    public void click_gatein_and_click_on_shipment_code_and_place_the_shipment_Test(String vehicleNumber, String
            driverName, String driverNumber) throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.gateInButtonPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.shipmentCheckBoxPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.placeOrderButtonShipmentPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.vehicleNumberFTLpro().sendKeys("VY01AA" + Utils.Random());
            Utils.waitForSeconds(driver, 2);
            auctionPage.createVehicleFtlPro().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.vehicleTypePtlPro().sendKeys("Tanker", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            auctionPage.sourceTypeFTLpro().sendKeys("Market", Keys.ARROW_DOWN, Keys.ENTER);
            Utils.waitForSeconds(driver, 2);
            auctionPage.createButtonFTLpro().click();
            Thread.sleep(5000);
            auctionPage.driverNameForShipmentFTLpro().sendKeys(driverName);
            Utils.waitForSeconds(driver, 2);
            auctionPage.driverNoForShipmentFTLpro().sendKeys("989898" + Utils.RandomValue());
            Utils.waitForSeconds(driver, 2);
            auctionPage.placeOrderShipmentPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.vehicleTrackPTL().click();
            Utils.waitForSeconds(driver, 2);
            String textValue = auctionPage.successBoxAucPTL().getText();
            String codeWithBrackets = textValue.split(" ")[1];
            String removeBracket = codeWithBrackets.replace("(", "");
            orderCodeAucPTL1 = removeBracket.replace(")", "");
            System.out.println(orderCodeAucPTL1);
            auctionPage.orderPlacementSuccessButtonPTL().click();
            Utils.waitForSeconds(driver, 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click dispatch button and gate out button and provide details (.+), (.+)$")
    public void click_dispatch_button_and_gate_out_button_and_provide_details(String orderCodePTL, String
            referenceId) throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.dispatchButtonShipmentPTL().click();
            Utils.waitForSeconds(driver, 5);
            auctionPage.dispatchSearchPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.selectOrderCodeAucPTL1().sendKeys(orderCodePTL, Keys.TAB, Keys.TAB);
            Utils.waitForSeconds(driver, 1);
            auctionPage.searchOrderCodeAucPTL1().sendKeys(orderCodeAucPTL1);
            Utils.waitForSeconds(driver, 1);
            auctionPage.searchBtnOrderCodeAucPTL1().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.gateOutButtonShipmentPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.shipmentDispatchButtonPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.referenceIdShipmentPTL().sendKeys(referenceId);
            Utils.waitForSeconds(driver, 2);
            auctionPage.startTripCheckBoxPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Click the dispatch created successfully and close the button$")
    public void click_the_dispatch_created_successfully_and_close_thd_button() throws Throwable {

        try {
            Thread.sleep(3000);
            auctionPage.dispatchButtonGateOutPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.messageCreationGateOutPTL().click();
            Utils.waitForSeconds(driver, 2);
            auctionPage.successOkButtonGateOutPTL().click();
            Utils.waitForSeconds(driver, 4);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Go freight order button and click on order listing and click the filter button$")
    public void go_freight_order_button_and_click_on_order_listing_aand_click_the_filter_button() throws Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            auctionPage.freightOrderButtonShipmentPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.orderListingForShipmentPTL().click();
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterForListPTL().click();
            Utils.waitForSeconds(driver, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @And("^Go search lane and pass the value and apply filter and click details button (.+)$")
    public void go_search_lane_and_pass_the_value_and_apply_filter_and_click_details_button(String searchLane3) throws
            Throwable {

        try {
            Utils.waitForSeconds(driver, 3);
            auctionPage.filterEnterOrderCodePTL1().sendKeys(orderCodeAucPTL1);
            Utils.waitForSeconds(driver, 2);
            auctionPage.filterOrderButtonShipmentPTL().click();
            Utils.waitForSeconds(driver, 1);
            auctionPage.detailsButtonFinalPTL().click();
            Utils.waitForSeconds(driver, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @And("^Goto action button and goto report vehicle then click on submit button and ok button and mark delivered button and success button$")
    public void goto_action_button_and_goto_report_vehicle_then_click_on_submit_button_and_ok_button_and_mark_delivered_button_and_success_button
            () throws Throwable {

        Utils.waitForSeconds(driver, 10);
        auctionPage.actionBtnPTL().click();
        Utils.waitForSeconds(driver, 3);
        auctionPage.reportVehicleBtnPTL().click();
        Utils.waitForSeconds(driver, 3);
        auctionPage.submitButtonShipmentPTL().click();
        Utils.waitForSeconds(driver, 3);
        auctionPage.reportSuccessOKButtonPTL().click();
        Utils.waitForSeconds(driver, 4);
        auctionPage.clickActionAgainPTL().click();
        Utils.waitForSeconds(driver, 1);
        auctionPage.deliveredMarkButtonPTL().click();
        Utils.waitForSeconds(driver, 2);
        auctionPage.submitButtonFinal2PTL().click();
        Utils.waitForSeconds(driver, 1);
        auctionPage.reportSuccessOk2PTL().click();
        Utils.waitForSeconds(driver, 5);
        auctionPage.backButtonPTL().click();
        Utils.waitForSeconds(driver, 1);
        driver.quit();

    }
}