package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends basePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement account;
	
	@FindBy(xpath="//div[@class='list-group']/a[13]")
	WebElement logout;
	
	public String setAccount()
	{
		try
		{
			return account.getText();
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}
	public void setlogout()
	{
		logout.click();
	}

}
