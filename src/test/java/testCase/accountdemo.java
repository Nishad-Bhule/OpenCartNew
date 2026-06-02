package testCase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.homePage;

public class accountdemo extends baseClass{
	
	@Test
	public void accountregister() {
		
		WebDriver driver = new ChromeDriver();
		 
		 driver.manage().deleteAllCookies();
		 driver.get("https://parabank.parasoft.com/parabank/register.htm");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
		driver.manage().window().maximize(); 
		homePage hp = new homePage(driver);
		 hp.clickRegister();
		 AccountRegistrationPage Arc = new AccountRegistrationPage(driver);
		 String firstName = randomString();
		    String lastName = randomString();
		    String address = randomString() + " Nagar";
		    String city = randomString();
		    String state = randomString();
		    String zipCode = randomNumber(6);           // 6 digit ZIP
		    String phoneNo = randomNumber(10);          // 10 digit phone
		    String ssn = randomNumber(9);               // 9 digit SSN
		    String email = randomString() + "@gmail.com";
		    String password = "Test@" + randomNumber(4);
		    Arc.setfirstname(firstName);
		    Arc.setlastname(lastName);
		    Arc.setAddress(address);
		    Arc.setCity(city);
		    Arc.setstate(state);
		    Arc.setZipCode(zipCode);
		    Arc.setPhoneNO(phoneNo);
		    Arc.setSSN(ssn);
		    Arc.setUsername(email);
		    Arc.setPassword(password);
		    Arc.ConfirmPassword(password);
		    Arc.Register();
		driver.quit();	
	}

}
