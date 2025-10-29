package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.MyAccountPage;
import pageObjects.homePage;
import pageObjects.login;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="datadriven")
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		try {
		logger.info("starting test case of 2nd apploiction");
		homePage hp1=new homePage(driver);
		hp1.accountclick();
		hp1.loginnow();
		login l=new login(driver);
		l.setusername(email);
		l.setpassword(pwd);
		l.setlogin();
		MyAccountPage map=new MyAccountPage(driver);
		String mk=map.setAccount();
		if(exp.equalsIgnoreCase("valid"))
		{
			if(mk.equals("My Account"))
			{
				map.setlogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		else
		{
			if(mk.equals("My Account"))
			{
				map.setlogout();
				Assert.assertTrue(false);
			}
			else
			{
					
				Assert.assertTrue(true);
				
			}
		}
	
	}
	catch(Exception e)
	{
		Assert.fail();
	}
		

}
}
