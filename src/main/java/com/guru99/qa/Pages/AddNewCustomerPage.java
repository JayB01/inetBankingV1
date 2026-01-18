package com.guru99.qa.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.guru99.qa.base.TestBase;

public class AddNewCustomerPage extends TestBase{
	
	@FindBy(xpath = "//p[@class='heading3']")
	WebElement addnewcustomerlable;
	
	@FindBy(xpath = "//input[@name='name']")
	WebElement CustomerName;
	
	@FindBy(xpath = "//input[@id='dob']")
	WebElement DOB;
	
	@FindBy(xpath = "//textarea[@name='addr']")
	WebElement Address;
	
	@FindBy(xpath = "//input[@name='city']")
	WebElement City;
	
	@FindBy(xpath = "//input[@name='state']")
	WebElement State;
	
	@FindBy(xpath = "//input[@name='state']")
	WebElement PinNumber;
	
	@FindBy(xpath = "//input[@name='telephoneno']")
	WebElement ContactNumber;
	
	@FindBy(xpath = "//input[@name='telephoneno']")
	WebElement Email;
	
	
	@FindBy(xpath = "//input[@name='sub']")
	WebElement SubmitButton;
	
	
	 public AddNewCustomerPage() {
		 PageFactory.initElements(driver, this);
 }
	
	 public boolean verifyaddnewcustomerlable() {
		 return addnewcustomerlable.isDisplayed();
	 }
	 
	 public void AddnewCustomer(String customername,String Birthday,String address,String city,String state,String pinno,String mobilenumber,String email) 
	 {
		/* CustomerName.sendKeys(customername);
		 DOB.sendKeys(Birthday);
		 Address.sendKeys(address);
		 City.sendKeys(city);
		 State.sendKeys(state);
		 PinNumber.sendKeys(pinno);
		 ContactNumber.sendKeys(mobilenumber);
		 Email.sendKeys(email);
		 SubmitButton.click(); */
		 
		 JavascriptExecutor js = (JavascriptExecutor) driver;

	        // Locate the elements and send keys using JavaScript
	        js.executeScript("arguments[0].value = arguments[1];", 
	        		CustomerName, customername);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	                         DOB, Birthday);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	        		CustomerName , address);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	                         City, city);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	        		State, state);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	                         PinNumber, pinno);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	                        ContactNumber, mobilenumber);
	        
	        js.executeScript("arguments[0].value = arguments[1];", 
	                         Email, email);
	        
	        js.executeScript("arguments[0].click();", SubmitButton);
		 
	 }


}
