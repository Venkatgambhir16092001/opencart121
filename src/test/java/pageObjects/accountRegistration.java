package pageObjects;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class accountRegistration extends basePage {

	public accountRegistration(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//input[@name='firstname']")
	WebElement firstname;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement lastname;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement email;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement telephone;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement passwordconfirm;
	
	@FindBy(xpath="//input[@value='1']")
	WebElement clic;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement agree;
	
	@FindBy(xpath="//input[@value='Continue']") 
	WebElement button;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement getmssg;
	
	
	
	public void lfirstname(String fname)
	{
		firstname.sendKeys(fname);
	}
	
	public void llastname(String lname)
	{
		lastname.sendKeys(lname);
	}
	public void lemail(String eemail)
	{
		email.sendKeys(eemail);
	}
	public void ltelephone(String etelephone)
	{
		telephone.sendKeys(etelephone);
	}
	public void lpassword(String epassword)
	{
		password.sendKeys(epassword);
	}
	public void lpasswordconfirm(String econfirm)
	{
		passwordconfirm.sendKeys(econfirm);
	}
	public void lclic()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", clic);
	}
	public void lagree()
	{
		agree.click();
	}
	public void lbutton()
	{
		button.click();
	}
	public String lmsg()
	{
		try
		{
			return (getmssg.getText());
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}


}
