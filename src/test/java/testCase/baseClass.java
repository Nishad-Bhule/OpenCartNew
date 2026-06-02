package testCase;  
import java.time.Duration;
import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pageObjects.Basepage;
import pageObjects.homePage;

// Add this two dependency for create logs.
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


	// IN Base class we can used reusable Method. 
	public class baseClass {
		public  Logger logger;   // log4j
		public WebDriver driver;
		
		@BeforeClass
		
		public void setup()
		{
			logger  = LogManager.getLogger(this.getClass());
			 driver = new ChromeDriver();
		
			 
			 driver.manage().deleteAllCookies();
			 driver.get("https://parabank.parasoft.com/parabank/register.htm");
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000));
			driver.manage().window().maximize(); 	
		}
		@AfterClass
		public void teardown() 
		{
		 driver.quit();		
		}
		// Utility functions
		public String randomString() {
		    RandomStringGenerator generator = new RandomStringGenerator.Builder()
		            .withinRange('a', 'z') // or 'A', 'Z'
		            .build();
		    return generator.generate(8);
		}

		public String randomNumber(int count) {
		 RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('0', '9').build();
		    return generator.generate(count);
		}
			 

	}



