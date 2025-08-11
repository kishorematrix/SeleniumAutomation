package com.tmb.pages;

import com.tmb.driver.DriverManager;
import com.tmb.enums.WaitStrategy;
import com.tmb.factories.ExplicitWaitFactory;
import com.tmb.reports.FrameworkLogger;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.tmb.enums.LogType.PASS;
import static com.tmb.reports.FrameworkLogger.log;

public class BasePage {

	/**
	 * Locates element by given wait strategy, performs the clicking operation on webelement and
	 * writes the pass even to the extent report.
	 * @author Kishore Kuttappan
	 * Jan 22, 2025
	 * @param by By Locator of the webelement
	 * @param waitstrategy Strategy to find webelement. Known  strategies {@link com.tmb.enums.WaitStrategy}
	 * @param elementname Name of the element that needs to be logged in the report.
	 */
	protected void click(By by, WaitStrategy waitstrategy, String elementName) {
	    waitForPageLoadComplete(); // ✅ Ensures full DOM load before click
	    WebElement element = ExplicitWaitFactory.performExplicitWait(waitstrategy, by);
	    scrollIntoView(element); // Scroll before clicking
	    
	    try {
	        element.click();  // Standard click
	        FrameworkLogger.pass(elementName + " clicked successfully.");
	    } catch (ElementNotInteractableException e) {
	        ((JavascriptExecutor) DriverManager.getDriver())
	            .executeScript("arguments[0].click();", element); // Fallback JS click
	        FrameworkLogger.pass("Standard click failed for " + elementName + ". Performed JS click.");
	    }
	}
	
	private static void scrollIntoView(WebElement element) {
	    ((JavascriptExecutor) DriverManager.getDriver())
	        .executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
	}

	/**
	 * Locates element by given wait strategy, sends the value to located webelement and
	 * writes the pass even to the extent report.
	 * @author Kishore Kuttappan
	 * Jan 22, 2025
	 * @param by By Locator of the webelement
	 * @param value value to be send the text box
	 * @param waitstrategy Strategy to find webelement. Known  strategies {@link com.tmb.enums.WaitStrategy}
	 * @param elementname Name of the element that needs to be logged in the report.
	 */
	protected void sendKeys(By by, String value, WaitStrategy waitstrategy,String elementname) {
		waitForPageLoadComplete(); // ✅ Ensures full DOM load before input
		WebElement element = ExplicitWaitFactory.performExplicitWait(waitstrategy, by);
		scrollIntoView(element); // Ensures input is visible

		try {
			element.sendKeys(value);  // Standard sendKeys
			log(PASS,value +" is entered successfully in "+elementname);
		} catch (ElementNotInteractableException e) {
			log(PASS, "Standard sendKeys failed for " + elementname + ". Trying via JS.");
			((JavascriptExecutor) DriverManager.getDriver())
				.executeScript("arguments[0].value=arguments[1];", element, value); // JS fallback
			log(PASS, "Entered value using JavaScript for " + elementname);
		}
	}
	
	/**
	 * Return page title of webpage in String
	 * 
	 * @author Kishore Kuttappan
	 * Jan 22, 2025
	 * @return Page title of the webpage where the selenium is currently interacting.
	 */
	protected String getPageTitle() {
		waitForPageLoadComplete(); // Optional: wait before getting title
		return DriverManager.getDriver().getTitle();
	}

	/**
	 * Waits for the document.readyState to become 'complete' to ensure full page load
	 */
	private static void waitForPageLoadComplete() {
		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30))
			.until(driver -> ((JavascriptExecutor) driver)
				.executeScript("return document.readyState").equals("complete"));
	}
}
