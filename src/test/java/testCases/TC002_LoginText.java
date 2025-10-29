package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.MyAccountPage;
import pageObjects.homePage;
import pageObjects.login;
import testBase.BaseClass;

public class TC002_LoginText extends BaseClass {
	@Test(groups={"sanity", "master"})
	public void verifylogin()
	{
		try
		{
		logger.info("starting test case of 2nd apploiction");
		homePage hp1=new homePage(driver);
		hp1.accountclick();
		hp1.loginnow();
		login l=new login(driver);
		l.setusername(p.getProperty("email"));
		l.setpassword(p.getProperty("password"));
		l.setlogin();
		MyAccountPage map=new MyAccountPage(driver);
		String mk=map.setAccount();
		Assert.assertEquals(mk, "My Account");
		}
		catch(Exception e)
		{
			logger.error("test failed");
			logger.debug("test now");
			Assert.fail();
		}
		
		
		
	}

}
