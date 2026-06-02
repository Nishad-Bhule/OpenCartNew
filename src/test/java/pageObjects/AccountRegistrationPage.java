package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends Basepage {
	 // Add Constructor
	public WebDriver driver;
	public  AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
	}
		
	// ADD locator 
	@FindBy (xpath = "//input[@id='customer.firstName']") WebElement txt_firstname; 
	 @FindBy(xpath = "//input[@id='customer.lastName']") WebElement txt_lastname;
	 @FindBy(xpath = "//input[@id='customer.address.street']") WebElement txt_Address;
	 @FindBy(xpath = "//input[@id='customer.address.street']") WebElement txt_City;
	 @FindBy(xpath = "//input[@id='customer.address.street']") WebElement txt_State;
	 @FindBy(xpath = "//input[@id='customer.address.zipCode']") WebElement txt_ZipCode;
	 @FindBy(xpath = "//input[@id='customer.phoneNumber']") WebElement txt_PhoneNo;
	 @FindBy(xpath = "//input[@id='customer.ssn']") WebElement txt_SSN;
//-----------------------------------------------------------------------------------------------------	 
	 
	@FindBy (xpath = "//input[@id='customer.username']") WebElement txt_userName;
	@FindBy(xpath = "//input[@id='customer.password']") WebElement txt_Password;
	@FindBy(xpath = "//input[@id='customer.password']") WebElement txt_ConfirmPassword;
	//@FindBy(xpath = "//input[@name='agree']") WebElement chk_privatepolicy;
	@FindBy(xpath = "//input[@value='Register']") WebElement click_Register;
	
// Action
 public void setfirstname( String fname) 
 {
	 txt_firstname.sendKeys(fname);
 }	
 public void setlastname( String lastname) 
 {
	 txt_lastname.sendKeys(lastname);
 }	
 public void setAddress( String Address) 
 {
	 txt_Address.sendKeys(Address);
 }	
 public void setCity( String fcity) 
 {
	 txt_City.sendKeys(fcity);
 }
 public void setstate( String fstate) 
 {
	 txt_State.sendKeys(fstate);
 }
 
 public void setZipCode( String ZipCode) 
 {
	 txt_ZipCode.sendKeys(ZipCode);
 }
 public void setSSN( String SSN) 
 {
	 txt_SSN.sendKeys(SSN);
 }
 
 public void setPhoneNO( String phoneNO) 
 {
	 txt_PhoneNo.sendKeys(phoneNO);
 }
 
//-------------------------------------------------------------------------------------- 
 
 public void setUsername( String Username) 
 {
	 txt_userName.sendKeys(Username);
 }	
 public void setPassword( String pass) 
 {
	 txt_Password.sendKeys(pass);
 }
 public void ConfirmPassword( String conf) 
 {
	 txt_ConfirmPassword.sendKeys(conf);
 }	

 public void Register() 
 {
	 click_Register.click();
 }
}
