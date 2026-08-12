package stepDefinitions;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import pageObjects.FODMStatusPage;
import pageObjects.HomePage;
import pageObjects.LandingPage;
import pageObjects.LogIn;
import resources.SendMailWithAttachedReport;
import resources.Utils;
import resources.base;

public class hooks extends base {
    Logger log = LogManager.getLogger(hooks.class);

    FODMStatusPage foDispatchMStatusPage;

    HomePage homePage;
    Boolean dunit = false;

    String usernameDev = "tamizh";
    String passwordDev = "Test@123";
    String usernameProd = "tamilgobolt";
    String passwordProd = "Tamil@123#";
    String urlWeb = "https://tms.gobolt.ai/";
    String location = "All";
    String ymsUrl = "https://yms.gobolt.dev/";

    /*  @Before */
    public void afterAll() {
        if (!dunit) {
            Runtime.getRuntime().addShutdownHook(new Thread() {
                public void run()  {

                    SendMailWithAttachedReport.sendReportEmail();
                }
            });
            dunit = true;
        }
    }
    /* @Before */
    public void before() throws IOException, InterruptedException {

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get(urlWeb);

        try {
            LogIn tmsLoginPage = new LogIn(driver);
            if (tmsLoginPage.tmsLoginBtn().size() != 0) {
                tmsLoginPage.tmsLoginBtn().get(0).click();
                tmsLoginPage.username().sendKeys(usernameDev);
                tmsLoginPage.password().sendKeys(passwordDev);

            } else if (tmsLoginPage.tmsProdLoginBtn().size() != 0) {
                tmsLoginPage.tmsProdLoginBtn().get(0).click();
                tmsLoginPage.username().sendKeys(usernameProd);
                tmsLoginPage.password().sendKeys(passwordProd);
            }
            tmsLoginPage.loginBtn().click();

            log.info("--User logged in successfully.--");
        } catch (Exception e) {
            log.info(e.getMessage());
        }
        LandingPage clientDashboardPage = new LandingPage(driver);
        String dashboardText = clientDashboardPage.clientDashboard().getText();
        if (clientDashboardPage.clientDashboard().isDisplayed()
                || dashboardText.equalsIgnoreCase("Transport Management Solution")) {
            log.info(dashboardText + "--User is redirected to client Dashboard page successfully--");
            clientDashboardPage.clientDashboardLinkToHome().click();
            HomePage hpDashbaord = clientDashboardPage.tmsDashboardPage(driver);
            hpDashbaord.selectLocationSearchField().sendKeys(location);
            hpDashbaord.selectAll().click();
            hpDashbaord.continueButton().click();
            log.info("Location is selected successfully.");
            Utils.waitForSeconds(driver, 2);
            Assert.assertTrue("--User is redirected to the tms Dashboard page successfully.-- ",
                    hpDashbaord.clientDashboardLinkToHome().isDisplayed());
        } else {
            log.fatal("--User has not redirected to the home dashboard page");
        }
    }
    /* @After */
    public void afterAll(Scenario scenario) throws IOException {

        if (scenario.isFailed()) {
            //  scenario.embed(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES), "image/png");
        }}
    /*@After
    public void afterTmsCompletion(){

        LandingPage clientDashboardPage = new LandingPage(driver);
        HomePage hpDashbaord = clientDashboardPage.tmsDashboardPage(driver);

        hpDashbaord.logoutIcon().click();
        hpDashbaord.logoutOfTms().click();}

        /*
         * In case of passing else {
         * scenario.embed(((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES),
         * "image/png"); }
         */

//         driver.close();
//         driver.quit();
}