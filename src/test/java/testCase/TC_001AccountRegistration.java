package testCase;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.homePage;


public class TC_001AccountRegistration  extends  baseClass {
	
	@Test
	public void verify_Account_registration() 
	{  
		//Day 2 : Logger info 
		
		// information 
		logger.info("*********** Starting TC_001AccountRegistrationPage************ ");
		
	 try {
	 homePage hp = new homePage(driver);
	 hp.clickRegister();
	// Second information about logger
		// logger.info("*********clicked on Register link ...*****");

AccountRegistrationPage Arc= new AccountRegistrationPage(driver);	 
	 //  -------------------------This is a for static format-------------------------------------------------- 
	/*
	  Arc.setfirstname("Pavan");
	 Arc.setlastname("Kapoor");
	Arc.setAddress("Sai-Nager");
	Arc.setCity("Amravati");
	Arc.setstate("Maharastra");
	Arc.setZipCode("444807");
	Arc.setPhoneNO("8554356785");
	Arc.setSSN("632019220212");
	Arc.setUsername("gafurPavan@gmail.com"); // randomly generated the mail.
	 Arc.setPassword("Pavan@gapur12");
	 Arc.ConfirmPassword("Pavan@gapur12");
	 Arc.Register(); 
	*/  // Username - pavanya
	    // Password - pavan12
	 
	 //---------------------- This is a for Dynamic  Format------------------------------------------------------------------- 
	
	  // Generate dynamic test data
	  // logger to create all information .
	 logger.info("*********Provides all details *****");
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

	    System.out.println(firstName+lastName+address);
	    // Fill the form with dynamic values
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
	    
	 } catch (Exception e) {
			logger.error("Test case Failed!!! ");
			logger.debug("Debug logs....... ");
			Assert.fail();
			
		}
	 logger.info("*********** Finished TC_001AccountRegistrationPage************ ");
	 
	}
	 
 
	}
	


