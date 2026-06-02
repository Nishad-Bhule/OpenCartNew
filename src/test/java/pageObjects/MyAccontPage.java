package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccontPage extends Basepage {
	
	public MyAccontPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	// Add Locators 
	// page heading 
	@FindBy(xpath = "//div[@id='headerPanel']")WebElement msgHeading;	
  public Boolean isMyPageExits() 
  {
	  try {
		  return(msgHeading.isDisplayed());
		
	} catch (Exception e) 
	  {
		return false;
	}
	  
  }

}


// Username - www
//pass - www
