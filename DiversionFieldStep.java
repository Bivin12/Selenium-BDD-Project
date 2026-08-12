package stepDefinitions;

import io.cucumber.java.en.*;
import pageObjects.DiversionPage;
import pageObjects.LogsPage;
import resources.*;

public class DiversionFieldStep extends base {
    DiversionPage diversionPage;

    public DiversionFieldStep() {
        diversionPage = new DiversionPage(driver);
    }

    @Given("^Click on diversion tab and choose fields for diversion request$")
    public void click_on_diversion_tab_and_choose_fields_for_diversion_request() throws Throwable {

        try {
            LoadProperties.properties("/src/main/java/resources/Credentials.properties");
            if (base.env.equals("live")) {
                browser("firefox", Constant.userDev1, Constant.passDev1);
            } else if (base.env.equals("ai")) {
                browser("firefox", Constant.userSevenProd, Constant.passSevenProd);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        diversionPage = new DiversionPage(driver);
        diversionPage.diversionTab().get(0).click();
        diversionPage.diversionIcon().click();
        diversionPage.diversionreqSelFiel().click();
        diversionPage.reqId().click();
        diversionPage.searchBox().sendKeys("RQI-1669-956490-039133");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        diversionPage.diversionreqSelFiel().click();
        diversionPage.diversionFO().click();
        diversionPage.searchBox().sendKeys("ORD-1669-905269-2614313");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
    }

    @When("^Click on diversion tab and choose fields for in progress$")
    public void click_on_diversion_tab_and_choose_fields_for_in_progress() throws Throwable {

        diversionPage.inProgressTab().click();
        Thread.sleep(2000);
        diversionPage.diversionreqSelFiel().click();
        diversionPage.reqId().click();
        Thread.sleep(4000);
        diversionPage.searchBox().sendKeys("RQI-1669-903889-1580953");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        diversionPage.diversionreqSelFiel().click();
        diversionPage.oldfrtOrder().click();
        diversionPage.searchBox().sendKeys("ORD-1669-903773-9531099");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        Thread.sleep(2000);
    }

    @And("^Click on diversion tab and choose fields for completed$")
    public void click_on_diversion_tab_and_choose_fields_for_completed() throws Throwable {

        diversionPage.completedHeader().click();
        Thread.sleep(2000);
        diversionPage.diversionreqSelFiel().click();
        diversionPage.reqId().click();
        Thread.sleep(2000);
        diversionPage.searchBox().sendKeys("RQI-1642-687259-2464482");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        Thread.sleep(2000);
        diversionPage.diversionreqSelFiel().click();
        diversionPage.newFrtOrder().click();
        Thread.sleep(2000);
        diversionPage.searchBox().sendKeys("ORD-1642-687323-0040872");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        Thread.sleep(2000);

    }

    @Then("^Click on diversion tab and choose fields for rejected$")
    public void click_on_diversion_tab_and_choose_fields_for_rejected() throws Throwable {

        diversionPage.rejectedHeader().click();
        diversionPage.diversionreqSelFiel().click();
        diversionPage.frtOrder().click();
        diversionPage.searchBox().sendKeys("ORD-1669-202936-2763518");
        diversionPage.searchBtn().click();
        Thread.sleep(4000);
        diversionPage.clearBtn().click();
        Thread.sleep(2000);
        diversionPage.diversionreqSelFiel().click();
        diversionPage.transporterIcon().click();
        diversionPage.searchBox().sendKeys("Safexpress");
        diversionPage.searchBtn().click();
        Thread.sleep(2000);
        diversionPage.clearBtn().click();
        Thread.sleep(2000);
        driver.quit();
    }
}

