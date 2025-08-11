package com.tmb.pages;

import org.openqa.selenium.By;

import com.tmb.enums.WaitStrategy;

public final class EBSAEON_DashboardPage extends BasePage {
	
	private final By linkDashboard = By.xpath("//button[@id='btnDash_Dashboard']");
	private final By linkHamburgerLogout=By.xpath("//span[@class='fa fa-outdent']");
	private final By linkLogout = By.xpath("(//a[@id='btnLogout'])[1]");
	
	
	public EBSAEON_DashboardPage clickWelcome() {
		click(linkDashboard, WaitStrategy.CLICKABLE,"Dashboard Button");
		System.out.println("Dashboard link clicked");
		return this;
	}
	
	public EBSAEON_DashboardPage clickHamburgerLogout() throws InterruptedException {
		click(linkHamburgerLogout, WaitStrategy.PRESENCE,"linkHamburger Logout");
		Thread.sleep(2000);
		System.out.println("Hamburger logout clicked");
		return this;
	}
	
	
			
	public EBSAEON_LoginPage clickLogout() {
		click(linkLogout, WaitStrategy.PRESENCE,"Logout button");
		System.out.println("Logout link clicked");
		return new EBSAEON_LoginPage();
	}
	

	
	
	//wait.until(d->d.findElement(link_logout).isEnabled()); //Java 8 way
}
