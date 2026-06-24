package com.Base_Class;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass {
	
	public static AndroidDriver driver;
	public static WebDriverWait wait;

	public static AndroidDriver LaunchBrowser() {
		try {
		UiAutomator2Options options=new UiAutomator2Options();
		options.setPlatformName("Android");
		options.setDeviceName("Pixel_Google");
		options.setAutomationName("UiAutomator2");
		options.setUdid("emulator-5554");
//		options.setCapability("browserName", "Chrome");
//		options.setCapability("appium:chromedriverAutodownload", true);
		
//		options.setApp("C:\\Users\\Admin\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
		options.setAppPackage("com.booking");
		options.setAppActivity(".startup.HomeActivity");
		
		options.setNoReset(false);
		options.setCapability("dontStopAppOnReset",true);
		
		options.setNewCommandTimeout(java.time.Duration.ofSeconds(300));
		
		
		URL url=new URL("http://127.0.0.1:4723");
		 driver=new AndroidDriver(url,options);
		 wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		 
		}catch (Exception e) {
			System.out.println("cause is :"+e.getCause());
			System.out.println("Message is :"+e.getMessage());
			e.printStackTrace();
		}
		return driver;
	}
	
	public static void maximize() {
		driver.manage().window().maximize();
	}
//quit browser 
	public static WebDriver closeBrowser() {
		driver.quit();
		return driver;
	}
//Click
	public void click(WebElement element ) {
		wait.until(ExpectedConditions.visibilityOf(element));
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}
//Sendkeys	
	public void sendKeys(WebElement element,String value) {
		 wait.until(ExpectedConditions.visibilityOf(element));
		 element.clear();
		element.sendKeys(value);
	}
//clear	
	public void clear(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.sendKeys(Keys.chord(Keys.CONTROL,"a"));
		element.sendKeys(Keys.DELETE);
	}
//	get txt
	public String getText(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element)).getText();
	}
//	get attribute
	public String getAttribute(WebElement element, String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		return element.getAttribute(value);
	}
//	get texts
	public List<String> getTexts(List<WebElement> elements) {
	    wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	    List<String> texts = new ArrayList<>();
	    for (WebElement element : elements) {
	        texts.add(element.getText());
	    }
	    return texts;
	}
//		Get Size
		public int getSize(List<WebElement> element) {
			return wait.until(ExpectedConditions.visibilityOfAllElements(element)).size();
			 
		}
//	Is Displayed
		public boolean isDisplayed(WebElement element) {
		    try {
		        wait.until(ExpectedConditions.visibilityOf(element));
		        return element.isDisplayed();
		    } catch (TimeoutException e) {
		        return false;
		    }
		}
		
//	Is Enaabled
		public boolean isEnabled(WebElement element) {
			wait.until(ExpectedConditions.visibilityOf(element));
			 return element.isEnabled();
		}
//		Is Selected
		public boolean isSelected(WebElement element) {
			wait.until(ExpectedConditions.visibilityOf(element));
			return element.isSelected();
		}
//		Is Element Present
		public boolean isElementPresent(By elements) {
			return driver.findElements(elements).size()>0;
		}
//	OTP
	  public String readOtpFromConsole() {
	        try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Enter OTP: ");
				return sc.nextLine();
			}
	    }
//	  usage otp
//	  String otp = readOtpFromConsole();
//	  sendKeys(page.otpField, otp);
//Dropdown
	public void selectDropdownByVisibleText(WebElement dropdown, String value) {
		wait.until(ExpectedConditions.visibilityOf(dropdown));
		wait.until(ExpectedConditions.elementToBeClickable(dropdown));
		new Select(dropdown).selectByVisibleText(value);
	}
	
	public void selectDropdownByValue( WebElement dropdown, String value) {
		wait.until(ExpectedConditions.visibilityOf(dropdown));
		wait.until(ExpectedConditions.elementToBeClickable(dropdown));
		Select select=new Select(dropdown);
		select.selectByValue(value);
	}
	
	public void selectDropdownByIndex(WebElement dropdown, int index) {
		wait.until(ExpectedConditions.visibilityOf(dropdown));
		wait.until(ExpectedConditions.elementToBeClickable(dropdown));
		Select select=new Select(dropdown);
		select.selectByIndex(index);
	}
//CheckBox
	public void selectCheckbox(WebElement checkbox) {
		if(!checkbox.isSelected()) {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		}
	}
	
	public void unselectCheckbox(WebElement checkbox) {
		if(checkbox.isSelected()) {
			wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
		}
	}
//RadioButton
	public void selectRadio(WebElement radio) {
		if(!radio.isSelected()) {
			radio.click();
		}
	}
// ACTIONS CLASS
	public void moveToElement(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	    new Actions(driver).moveToElement(element).click().perform();
	}
	public void hoverToElement(WebElement element1, WebElement element2) {
		wait.until(ExpectedConditions.visibilityOf(element1));
		wait.until(ExpectedConditions.visibilityOf(element2));
		new Actions(driver).moveToElement(element1).
		moveToElement(element2).
		click().
		build().perform();
	}
	public void slider(WebElement element, int value1, int value2) {
		wait.until(ExpectedConditions.visibilityOf(element));
		new Actions(driver).dragAndDropBy(element, value1, value2).perform();
	}
	
	public void dragAndDrop(WebElement element1, WebElement element2) {
		wait.until(ExpectedConditions.visibilityOf(element1));
		wait.until(ExpectedConditions.visibilityOf(element2));
		new Actions(driver).clickAndHold(element1).moveToElement(element2).release().perform();
	}

	public void doubleClick(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	    new Actions(driver).doubleClick(element).perform();
	}

	public void rightClick(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	    new Actions(driver).contextClick(element).perform();
	}
// JS CLICK 
	public void jsClick(WebElement element) {
	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", element);
	}
	public void jsSvgclick(WebElement element) {
		((JavascriptExecutor) driver)
        .executeScript("arguments[0].dispatchEvent(new MouseEvent('click',{bubbles: true}));", element);
	}
//	Scroll View
	public void scrollToElement(WebElement element) {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        element
	    );
	}
//Alerts	
	public void acceptAlert() {
	    wait.until(ExpectedConditions.alertIsPresent()).accept();
	}

	public void dismissAlert() {
	    wait.until(ExpectedConditions.alertIsPresent()).dismiss();
	}
	public void alertWithText(String value) {
		wait.until(ExpectedConditions.alertIsPresent()).sendKeys(value);
	}

// FRAMES
	public void switchToFrame(WebElement element) {
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
	}
	
	public void switchToParentFrame() {
		driver.switchTo().parentFrame();
	}
//Window Handling
//	parent window
	 public String getParentWindow() {
	        return driver.getWindowHandle();
	    }
//	 switch to child window
	  public void switchToChildWindow(String parentWindow) {
	        for (String window : driver.getWindowHandles()) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                break;
	            }
	        }
	    }
//	  switch back to parent
	  public void switchToParentWindow(String parentWindow) {
	        driver.switchTo().window(parentWindow);
	    }
//	  Close Current Window & Switch Back to Parent
	  public void closeCurrentWindowAndReturn(String parentWindow) {
	        driver.close();
	        driver.switchTo().window(parentWindow);
	    }
//	  Close All Child Windows (Keep Parent)
	  public void closeAllChildWindows(String parentWindow) {
	        for (String window : driver.getWindowHandles()) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                driver.close();
	            }
	        }
	        driver.switchTo().window(parentWindow);
	    }
	  
	  
//Upload
//	Works when <input type="file"> is present.
	public void uploadFile(WebElement upload, String filepath) {
		wait.until(ExpectedConditions.visibilityOf(upload));
		upload.sendKeys(filepath);
		
	}
//Upload using Robot (when input is hidden)
	public void uploadUsingRobot(WebElement upload,String filePath ) throws Exception {
		wait.until(ExpectedConditions.visibilityOf(upload));
		upload.click();
	    StringSelection selection = new StringSelection(filePath);
	    Toolkit.getDefaultToolkit().getSystemClipboard()
	            .setContents(selection, null);

	    Robot robot = new Robot();
	    robot.delay(3000);
	    
	    robot.keyPress(java.awt.event.KeyEvent.VK_CONTROL);
	    robot.keyPress(java.awt.event.KeyEvent.VK_V);
	    robot.keyRelease(java.awt.event.KeyEvent.VK_V);
	    robot.keyRelease(java.awt.event.KeyEvent.VK_CONTROL);
	    
	    robot.delay(500);
	    
	    robot.keyPress(java.awt.event.KeyEvent.VK_ENTER);
	    robot.keyRelease(java.awt.event.KeyEvent.VK_ENTER);
	}
//Download and verify
	public boolean verifyFileDownloaded(String downloadPath, String expectedFileName) {

	    File folder = new File(downloadPath);
	    File[] files = folder.listFiles();

	    if (files == null) {
	        return false;
	    }

	    for (File file : files) {
	        if (file.getName().equals(expectedFileName)) {
	            return true;
	        }
	    }
	    return false;
	}
	public void downloadAndVerify(WebElement element, String path, String fileName) {

	    wait.until(ExpectedConditions.elementToBeClickable(element)).click();

	    boolean status = verifyFileDownloaded(path, fileName);

	    if (status) {
	        System.out.println("File downloaded successfully");
	    } else {
	        System.out.println("File not downloaded");
	    }
	}
//Get Url
	public String getURL() {
		
		return driver.getCurrentUrl();
	}
	
//wait for url to load
	public void waitForURL(String text) {
		wait.until(ExpectedConditions.urlContains(text));
	}
//wait for visibility of element
	public void waitForVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	public void textToPresent(WebElement element, String value) {
		wait.until(ExpectedConditions.textToBePresentInElement(element, value));
	}
	
//	wait for visibility of elements
	public void waitForVisibilityOfElements(List<WebElement> elements) {
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}
//	wait for invisibility of element
	public void waitForInVisibility(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
		
	public void autoCompleteSuggestion(List<WebElement> suggestions, String option ) {
		wait.until(ExpectedConditions.visibilityOfAllElements(suggestions));
		List<WebElement> list =suggestions;
		for (WebElement item : list) {
			if(item.getText().equals(option)) {
				item.click();
				break;
			}
			
		}
	}
	
	 public static String takeScreenshot(WebDriver driver, String screenshotName) {
	        
	        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	        String filePath = System.getProperty("user.dir") + "/screenshots/" 
	                        + screenshotName + "_" + timeStamp + ".png";

	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File source = ts.getScreenshotAs(OutputType.FILE);
	        File destination = new File(filePath);

	        try {
	            FileUtils.copyFile(source, destination);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return filePath;
	    }
//	 Tap
	 public void tap(WebElement element) {

		    wait.until(ExpectedConditions.visibilityOf(element));

		    wait.until(ExpectedConditions.elementToBeClickable(element));

		    driver.executeScript("mobile: clickGesture", Map.of("elementId",((RemoteWebElement) element).getId()));
		}
//	Swipe Up
	 public void swipeUp() {

		    driver.executeScript(
		        "mobile: swipeGesture",
		        Map.of(
		            "left", 100,
		            "top", 100,
		            "width", 200,
		            "height", 600,
		            "direction", "up",
		            "percent", 0.75
		        )
		    );
		}
//	 Swipe Down
	 public void swipedown() {

		    driver.executeScript(
		        "mobile: scrollGesture",
		        Map.of(
		        		 "left", 100,
		                    "top", 400,
		                    "width", 800,
		                    "height", 1400,
		                    "direction", "down",
		                    "percent", 0.9
		        ));
		}
	 
//	 Long Press
		 public void longPress(WebElement element, int duration) {
			 wait.until( ExpectedConditions.visibilityOf(element));
			    driver.executeScript("mobile: longClickGesture",
			    		Map.of( "elementId", ((RemoteWebElement) element).getId(),"duration",duration));
			}
//	 Hide keyboard
	 public void hideKeyboard() {
		 wait.until(driver -> ((AndroidDriver) driver).isKeyboardShown());
		    driver.hideKeyboard();
		}
	 
//	 Open notifications
	 public void openNotifications() {
		 wait.until(driver -> ((AndroidDriver) driver).getSessionId() != null);
		    driver.openNotifications();
		}
//	 Run app in background
	 public void RunAppInBackground(int seconds) {
		 wait.until(driver -> ((AndroidDriver) driver).getSessionId() != null);
		    driver.runAppInBackground(
		        Duration.ofSeconds(seconds)
		    );
		}
//	 Press Back
	 public void pressBack() {
		 wait.until(driver -> ((AndroidDriver) driver).getSessionId() != null);
		    driver.pressKey(new KeyEvent(AndroidKey.BACK));
		}
//	 Press Home
	 public void pressHome() {

		 wait.until(driver -> ((AndroidDriver) driver).getSessionId() != null);
		    driver.pressKey(new KeyEvent(AndroidKey.HOME));
		    }
	 
//	 Get Texts with scroll 
	 
	 public List<String> getAllTextsWithScroll( List<WebElement> elements) {

		    List<String> allTexts =new ArrayList<>();

		    for (int i = 0; i < 3; i++) {

		        for (WebElement element : elements) {

		            String text =element.getAttribute("text");

		            System.out.println(text);

		            if (text != null&& !text.isEmpty() && !allTexts.contains(text)) {

		                allTexts.add(text);
		            }
		        }

		        driver.executeScript("mobile: scrollGesture", Map.of(
		                        "left", 100,
		                        "top", 100,
		                        "width", 800,
		                        "height", 1600,
		                        "direction", "down",
		                        "percent", 0.8
		                ));
		    }
		    return allTexts;
		}
//	 Get Texts with scroll and no syso
	 public Set<String> getAllTextsWithScrollwithoutprint(List<WebElement> elements) {
			
		 Set<String> allTexts = new LinkedHashSet<>();

		    boolean canScroll = true;

		    while (canScroll) {
		    	for (WebElement element : elements) {
		    		String text =element.getText().trim();
		    		
		    			allTexts.add(text);
		            
		        }

		        canScroll = (Boolean)
		                driver.executeScript("mobile: scrollGesture",
		                		Map.of(
		                                "left", 100,
		                                "top", 100,
		                                "width", 800,
		                                "height", 1600,
		                                "direction", "down",
		                                "percent", 0.8
		                        )); 
		        }
		    	return allTexts;
	 }
	 
	 public void scroll(String direction) {

		    driver.executeScript(

		            "mobile: scrollGesture",

		            Map.of(

		                    "left", 100,
		                    "top", 300,

		                    "width", 800,
		                    "height", 1600,

		                    "direction", direction,

		                    "percent", 0.8
		            )
		    );
		}
	 
	 public void scrollToTop() {

		    driver.findElement(AppiumBy.androidUIAutomator(
		    		"new UiScrollable("
		          + "new UiSelector().scrollable(true))"
		          + ".scrollToBeginning(5)"
		        )
		    );
		}
}
