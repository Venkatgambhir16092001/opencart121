package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class login extends basePage {

	public login(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//input[@id='input-email']")
	WebElement userne;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement passwd;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement logi;
	
	public void setusername(String un)
	{
		userne.sendKeys(un);
	}
	public void setpassword(String pss)
	{
		passwd.sendKeys(pss);
	}
	public void setlogin()
	{
		logi.click();
	}
	
	
	

}
