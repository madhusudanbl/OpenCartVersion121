package testCases;

import java.time.Duration;

import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest {
	
	public WebDriver driver;
	
	@BeforeClass
	public void setup() throws InterruptedException {
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		//Thread.sleep(30000);
		driver.manage().window().maximize();
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	
	@Test
	public void verify_Account_registration() {
		
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		AccountRegistrationPage regpage= new AccountRegistrationPage(driver);
		
		regpage.setFirstName("john");
		regpage.setLastName("madhu");
		regpage.setEmail(randomString()+"@gmail.com"); // randomly generated email
		regpage.setTelephone("2312321");

		//String password = randomAlphaNumeric();

		regpage.setPassword("xyz1234567");
		regpage.setConfirmPassword("xyz1234567");

		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		String confirmmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confirmmsg,"Your Account Has Been Created!");
		
		
	}
	
	public String randomString() {
	    @SuppressWarnings("deprecation")
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
	        .withinRange('a', 'z')
	        .build();
	    return generator.generate(5);  // generates 5 random lowercase letters
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

//	public String randomNumber() {
//	    String generatedNumber = RandomStringUtils.randomNumeric(10);
//	    return generatedNumber;
//	}
//
//	public String randomAlphaNumeric() {
//	    String generatedString = RandomStringUtils.randomAlphabetic(3);
//	    String generatedNumber = RandomStringUtils.randomNumeric(3);
//	    return generatedString + generatedNumber;
//	}
	
	


}
