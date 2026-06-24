package com.Step_Definition;

import org.junit.Assert;
import org.testng.asserts.SoftAssert;

import com.Base_Class.BaseClass;
import com.Pom_Class.Api_Demo_Pom;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Api_Demo_Steps extends BaseClass {

	Api_Demo_Pom page=new Api_Demo_Pom(driver);
	SoftAssert softassert=new SoftAssert();
	
	
	@Given("User is in application")
	public void user_is_in_application() {
	    Assert.assertTrue(isDisplayed(page.PageTittleDisp));
	}
	@Given("user closes the sign-in page")
	public void user_closes_the_sign_in_page() {
	    click(page.closeBtn);
	}
	@Given("user enters the destination in search box")
	public void user_enters_the_destination_in_search_box() {
		click(page.Destination);
	   sendKeys(page.EnterDesti, "TajMahal");
	   click(page.searchresult);
	}
	@Given("user selects the dates")
	public void user_selects_the_dates() {
	    click(page.firstdate);
	    click(page.seconddate);
	    
	}
	@When("user clicks the search button")
	public void user_clicks_the_search_button() {
	   click(page.selectDatesBtn);
	}
	@Then("relevant results will be displayed")
	public void relevant_results_will_be_displayed() {
	   click(page.DestSearchBtn);
	}
	@Given("user opens the filter section")
	public void user_opens_the_filter_section() {
	    
	}
	@Given("user slides the min and max price range")
	public void user_slides_the_min_and_max_price_range() {
	   
	}
	@Given("user selects the property type")
	public void user_selects_the_property_type() {
	    
	}
	@Given("user selects the free cancellation")
	public void user_selects_the_free_cancellation() {
	   
	}
	@When("user user clicks the show results button")
	public void user_user_clicks_the_show_results_button() {
	   
	}
	@Then("results related to filter option will be displayed")
	public void results_related_to_filter_option_will_be_displayed() {
	   
	}
	@Then("user clicks the sort button")
	public void user_clicks_the_sort_button() {
	    
	}
	@When("the sort option is selected")
	public void the_sort_option_is_selected() {
	    
	}
	@Then("results for sort option will be displayed")
	public void results_for_sort_option_will_be_displayed() {
	    
	}
	
}
