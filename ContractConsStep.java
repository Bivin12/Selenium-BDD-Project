package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pageObjects.*;
import resources.Constant;
import resources.LoadProperties;
import resources.Utils;
import resources.base;

    /*private static String fileDownloadpath = "\\Desktop\\tms-automation\\Downloads";
    private String URL="https://file-examples.com/index.php/sample-documents-download/sample-doc-download/";


    @Test
    public void verifywithName(){
        driver.get(URL);
        driver.findElement(By.xpath("//*[@id='table-files']/tbody/tr[1]/td[3]/a")).click();
        Assert.assertTrue(isFileDownloaded(fileDownloadpath, "file-sample_100kB.doc"), "Failed to download Expected document");
    }*/
    public class ContractConsStep extends base {

        ContractConstraintPage contractConstraintPage;

        public ContractConsStep() {
            contractConstraintPage = new ContractConstraintPage(driver);
        }

        @Given("^Goto on procurement btn$")
        public void goto_on_procurement_btn() throws Throwable {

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

                contractConstraintPage = new ContractConstraintPage(driver);
                contractConstraintPage.procurementTab().click();
                Utils.waitForSeconds(driver, 1);
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        @When("^Click on filter and goto status and click on apply filter$")
        public void Click_on_filter_and_goto_status_and_click_on_apply_filter() throws Throwable {

            try {
                contractConstraintPage.filterButton().click();
                Thread.sleep(2000);
                contractConstraintPage.status().click();
                contractConstraintPage.statusPending().click();
                contractConstraintPage.applyFilter().click();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @And("^Click on three dots and download excel file$")
        public void click_on_three_dots_and_download_excel_file() throws Throwable {


            contractConstraintPage.dotTrans().click();
            Thread.sleep(2000);
            contractConstraintPage.downloadExcel().click();
            Thread.sleep(20000);


        }

        @And("^Click on filter apply status as Active then download csv$")
        public void click_on_filter_apply_status_as_Active_then_download_csv() throws Throwable{

            contractConstraintPage.filterButton().click();
            Thread.sleep(2000);
            contractConstraintPage.clearBtn().click();
            Thread.sleep(2000);
            contractConstraintPage.statusActive().sendKeys("ACTIVE", Keys.ARROW_DOWN, Keys.ENTER);
            Thread.sleep(2000);
            contractConstraintPage.applyFilter().click();
            contractConstraintPage.dotTrans().click();
            contractConstraintPage.downloadExcel().click();
            Thread.sleep(10000);
        }

        @And("^Click on filter apply status as terminated then download csv and view$")
        public void click_on_filter_apply_status_as_terminated_then_download_csv_and_view() throws Throwable {

            contractConstraintPage.filterButton().click();
            contractConstraintPage.clearBtn().click();
            Thread.sleep(2000);
            contractConstraintPage.statusActive().sendKeys("TERMINATED", Keys.ARROW_DOWN, Keys.ENTER);
            Thread.sleep(2000);
            contractConstraintPage.applyFilter().click();
            contractConstraintPage.dotTrans().click();
            contractConstraintPage.downloadExcel().click();
            Thread.sleep(10000);
        }

    }