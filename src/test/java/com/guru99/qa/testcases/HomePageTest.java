package com.guru99.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.guru99.qa.Pages.AddNewCustomerPage;
import com.guru99.qa.Pages.HomePage;
import com.guru99.qa.Pages.LoginPage;
import com.guru99.qa.Pages.NewAccountPage;
import com.guru99.qa.base.TestBase;
import com.guru99.qa.utilities.TestUtil;

public class HomePageTest extends TestBase{

	LoginPage loginpage;
	HomePage homepage;
	NewAccountPage newaccountpage;
	AddNewCustomerPage addnewcustomerpage;
	TestUtil testutil;
	
	
	
	public HomePageTest() {
		super();
	}
	
	@BeforeMethod
	public void setUp() {
		initialization();
	
	  testutil = new TestUtil();
	  newaccountpage = new NewAccountPage();
	  addnewcustomerpage = new AddNewCustomerPage();
      loginpage = new LoginPage();
      homepage = loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
      
	}
	
	
	@Test(priority=1)
	public void verifyHomePageTitleTest() {
		String homePageTitle = homepage.verifyHomePageTitle();
		Assert.assertEquals(homePageTitle, "GTPL Bank Manager HomePage");
	}
	
	@Test(priority=2)
	public void verifyGuru99SiteLogoTest() {
		//testUtil.switchtoFrame();
		Assert.assertTrue(homepage.verifyGuru99SiteLogo());
	}
	
	//@Test(priority=3)
	//public void verifyTest() {
		//testUtil.switchtoFrame();
		//newaccountPage  = homePage.ClickOnNewAccountLink();
	//}
	
	@Test(priority=4)
	public void verifyAddCustomerTest() {
		addnewcustomerpage = homepage.ClickOnAddNewCustomerlink();
		
		
	}
	
	
	
	
	
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
		
	}
}
