package pageObjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends Basepage {
	
	// constructor.
//	WebDriver driver; note - driver not required  because of base page.
	public homePage( WebDriver driver)
	{
		 super(driver);   
	}

	// locators 
	
//  @FindBy(xpath = "span[normalize-space()='My Account']") WebElement linkMyAccount;
  @FindBy(xpath = "//a[normalize-space()='Register']")WebElement linkRegister;
  @FindBy(xpath ="//input[@value='Log In']")WebElement linkIndex;
	
	// Actions
  /* public void clickMyAccount() 
  {
	  linkMyAccount.click();
  } */
 public void clickRegister() 
 {
	 linkRegister.click();
 }
 public void clicklogin() 
 {
	 linkIndex.click();
	 
 }
 
 
}
