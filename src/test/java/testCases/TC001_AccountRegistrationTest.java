 package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import org.testng.annotations.Test;


import pageObjects.accountRegistration;
import pageObjects.homePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass  {
	
	

	
	@Test(groups={"regression", "Master"})
	void verify_registration()
	{
		try
		{
		logger.info("***started the execution***");
		homePage hp=new homePage(driver);
		hp.accountclick();
		hp.registernow();
		accountRegistration ar=new accountRegistration(driver);
		ar.lfirstname("venkat");
		ar.llastname("gambhir");
		ar.lemail(randomeString()+"@gmail.com");
		ar.ltelephone("9347752210");
		ar.lpassword("Venkat12345@");
		ar.lpasswordconfirm("Venkat12345@");
		ar.lclic();
		ar.lagree();
		ar.lbutton();
		String actual=ar.lmsg();
		Assert.assertEquals(actual, "Your Account Has Been Created!");
	}
	catch(Exception e)
		{
		logger.error("test failed");
		logger.debug("test now");
		Assert.fail();
		}
}
}
