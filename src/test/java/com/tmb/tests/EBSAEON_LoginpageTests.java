package com.tmb.tests;

import java.util.Map;
import org.assertj.core.api.Assertions;
import org.testng.SkipException;
import org.testng.annotations.Test;
import com.tmb.annotations.FrameworkAnnotation;
import com.tmb.enums.CategoryType;
import com.tmb.pages.EBSAEON_LoginPage;

/**
 * Contains the tests related to Orange HRM page. For more details,
 * 
 * 
 * Jan 22, 2025 
 * @author Kishore Kuttappan
 * @version 1.0
 * @since 1.0
 */
public final class EBSAEON_LoginpageTests extends BaseTest {

	/**
	 * Private constructor to avoid external instantiation
	 */
	private EBSAEON_LoginpageTests() {}

	/**
	 * Test Name mentioned here should match the column name "testname" in excel sheet.This is mandatory to run this
	 * test. Otherwise it will be ignored.
	 * The match has to be there in both of the RUNMANAGER and TESTDATA sheet
	 * Set the authors who have the created the test which will be logged to the reports
	 * Set the category which this particular test case belongs to
	 * @author Kishore Kuttappan
	 * Jan 22, 2025
	 * @param data HashMap containing all the values of test data needed to run the tests
	 * @throws InterruptedException 
	 */
	@Test
	@FrameworkAnnotation(author= {"Kishore","Kevin"}, 
	category = {CategoryType.REGRESSION})
	public void loginLogoutTest(Map<String,String> data) throws InterruptedException {
		
		String title = new EBSAEON_LoginPage()
				.switchToLoginWindow()
				.enterUserName(data.get("username"))
				.enterPassWord(data.get("password"))
				.clickLogin()
				.clickWelcome()
				.clickHamburgerLogout()
				.clickLogout()
				.getTitle();
		Assertions.assertThat(title)
			.isEqualTo("Login");
		
	}
	
	@Test
	public void newTest(Map<String,String> data) throws InterruptedException {
		String title = new EBSAEON_LoginPage()
				.enterUserName(data.get("username")).enterPassWord(data.get("password")).clickLogin()
				.clickWelcome().clickLogout()
				.getTitle();
		throw new SkipException("skip");
		/*Assertions.assertThat(title)
			.isEqualTo("OrangeHRM");*/
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	


	
}
