package stepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.FlipkartSearchPage;
import utilities.DriverManager;
import utilities.DriverUtilities;
import utilities.ExcelUtilities;
import utilities.FeatureData;

import java.io.IOException;

public class FlipkartSearch {

    FlipkartSearchPage fp=new FlipkartSearchPage();
    @Given("Navigate to flipkart to search page")
    public void navigate_to_flipkart_to_search_page() {

        //DriverUtilities.initiateDriver();
        DriverUtilities.openBrowser("https://www.flipkart.com/");
    }
    @When("search for product {string} in search page")
    public void search_for_product_in_search_page(String value) {

        System.out.println("hfdhgdhghgchfdgf   huma"+FeatureData.featureda.get().getT().getName());

        System.out.println("hfdhgdhghgchfdgf"+ FeatureData.featureda.get().getL().get(0).getName());

        System.out.print(DriverManager.getDriver());
         //entrting value in search
         fp.enterValue(value);
    }
    @Then("verify the count of product")
    public void verify_the_count_of_product() throws Exception {
     // fp.getNumberOfProduct();
        try {
            ExcelUtilities.updateExcel();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
