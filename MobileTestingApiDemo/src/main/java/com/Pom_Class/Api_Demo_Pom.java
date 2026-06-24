package com.Pom_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

/**
 * 
 */
public class Api_Demo_Pom {

	public AndroidDriver driver;
	
	public Api_Demo_Pom(AndroidDriver driver) {
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver,Duration.ofSeconds(10)), this);
	}
//	Scenario-1
	@AndroidFindBy(uiAutomator  = "new UiSelector().resourceId(\"CROSS\")")
	public WebElement closeBtn;
	
	@AndroidFindBy(uiAutomator =  "new UiSelector().resourceId(\"stays-destination\")")
	public WebElement Destination;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.EditText\")")
	public WebElement EnterDesti;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"search_box_cta_test_tag\")")
	public WebElement DestSearchBtn;
	
	@AndroidFindBy(accessibility = "Booking.com")
	public WebElement PageTittleDisp;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(3)")
	public WebElement searchresult;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").instance(24)")
	public WebElement firstdate;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Button\").instance(25)")
	public WebElement seconddate;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.booking:id/facet_date_picker_confirm\")")
	public WebElement selectDatesBtn;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Filter\")")
	public WebElement  filterBtn;
	
}
