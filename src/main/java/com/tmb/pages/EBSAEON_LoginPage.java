package com.tmb.pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.tmb.driver.DriverManager;
import com.tmb.enums.WaitStrategy;
import com.tmb.utils.DecodeUtils;

public final class EBSAEON_LoginPage extends BasePage{


	private final By textboxUsername = By.id("txtUserName");
	private final By textboxPassword = By.cssSelector("#txtPassword	");
	private final By buttonLogin = By.id("btnSubmit");

	
	/**
	 * Switches to the login popup window if it appears in a new window.
	 * Useful when login opens in a separate popup window.
	 *
	 * @return EBSAEON_LoginPage object for method chaining
	 */
	public EBSAEON_LoginPage switchToLoginWindow() {
	    String parentWindow = DriverManager.getDriver().getWindowHandle();
	    Set<String> allWindows = DriverManager.getDriver().getWindowHandles();

	    for (String window : allWindows) {
	        if (!window.equals(parentWindow)) {
	            DriverManager.getDriver().switchTo().window(window);
	            break;
	        }
	    }
	    return this;
	}


	public EBSAEON_LoginPage enterUserName(String username) {
		
		sendKeys(textboxUsername, username, WaitStrategy.PRESENCE,"Username");
		return this;
	}

	public EBSAEON_LoginPage enterPassWord(String password) {
		sendKeys(textboxPassword, DecodeUtils.getDecodedString(password), WaitStrategy.PRESENCE,"Password");
		return this;
	}
	
	public EBSAEON_DashboardPage clickLogin() {
		click(buttonLogin, WaitStrategy.PRESENCE, "Login Button");

		try {
			// Short wait to detect JavaScript alert
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());

			// Log and accept alert if it appears
			String alertText = alert.getText();
			System.out.println("Alert appeared: " + alertText);
			alert.accept();
		} catch (TimeoutException e) {
			// No alert – normal login flow
			System.out.println("No alert present. Proceeding...");
		}

		return new EBSAEON_DashboardPage();
	}


	public String getTitle() throws InterruptedException {
		Thread.sleep(1000);
		return getPageTitle();
	}
	
	
}
