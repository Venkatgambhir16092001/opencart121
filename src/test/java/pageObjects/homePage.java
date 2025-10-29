package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class homePage extends basePage {
	public homePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//a[@title='My Account']")
	WebElement account;
	

@FindBy(xpath="//a[text()='Register']")
WebElement register;

@FindBy(xpath="//a[text()='Login']")
WebElement login;

public void accountclick()
{
	account.click();
}
public void registernow()
{
	register.click();
}
public void loginnow()
{
	login.click();
}

}
