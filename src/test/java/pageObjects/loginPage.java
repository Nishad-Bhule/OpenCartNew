package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage  extends Basepage{
	//1)Add Constructor 
	public loginPage(WebDriver driver) 
	{
		super(driver);
	} 
	
	// 2)Add locator
       @FindBy(xpath ="//input[@name='username']")WebElement txt_Username;
       @FindBy(xpath ="//input[@name='password']")WebElement txt_Password;
       @FindBy(xpath ="//input[@value='Log In']")WebElement btn_login;
       
	// 3) Add Actions 
       public void setUserName( String UserName) 
       {
    	   txt_Username.sendKeys(UserName);
       } 
	public void setPassword(String Password) 
	{
		txt_Password.sendKeys(Password);
	}
	public void clicklogin() 
	{
		btn_login.click();
	} 
	

	
}
