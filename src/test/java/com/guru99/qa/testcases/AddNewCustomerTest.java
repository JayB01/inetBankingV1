package com.guru99.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.guru99.qa.Pages.AddNewCustomerPage;
import com.guru99.qa.Pages.HomePage;
import com.guru99.qa.Pages.LoginPage;
import com.guru99.qa.Pages.NewAccountPage;
import com.guru99.qa.base.TestBase;
import com.guru99.qa.utilities.TestUtil;

public class AddNewCustomerTest extends TestBase {
	
	LoginPage loginpage;
	HomePage homepage;
	NewAccountPage newaccountpage;
	AddNewCustomerPage addnewcustomerpage;
	TestUtil testutil;
	
	String SheetName = "AddCustomer";
	
	public AddNewCustomerTest() {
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
	      addnewcustomerpage = homepage.ClickOnAddNewCustomerlink();
	}
	
	@Test(priority=1)
    public void verifyaddnewcustomerlable() throws InterruptedException {
	Thread.sleep(5000);
	Assert.assertTrue(addnewcustomerpage.verifyaddnewcustomerlable(), "add new customer lable is missin on the page");	
    }

@DataProvider
public Object[][] getGuru99TestData()
{
	Object data[][] = TestUtil.getTestData(SheetName);
	return data;
	
}


@Test(priority=2, dataProvider="getGuru99TestData")
public void validateAddnewCustomer(String CustomerName, String DOB, String Address, String City, String State, String PinNumber,String ContactNumber, String Email, String PassWord) throws InterruptedException
{
	
	Thread.sleep(5000);
	addnewcustomerpage.AddnewCustomer(CustomerName, DOB, Address, City, State, PinNumber, ContactNumber, Email);
	
}

		
	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(5000);
		driver.quit();	
  }

}
