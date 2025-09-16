package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@name=\"username\"]")
	WebElement username;
	public void un()
	{
		username.click();
		username.sendKeys("Admin");
	}
	
	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement password;
	public void pw()
	{
		password.click();
		password.sendKeys("admin123");
	}
	
	
	@FindBy(xpath="//button[@type=\"submit\"]")
	WebElement submit;
	public void sm()
	{
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click();", submit);
		
		//submit.click();
		
		Actions as=new Actions(driver);
		as.click(submit).build().perform();
	}
	
	
	//login page with multiple inputs
	
	@FindBy(xpath="//input[@name=\"username\"]")
	WebElement usernam;
	public WebElement setusernam()
	{
		return usernam;
	}
	
	
	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement passwod;
	public WebElement setpasswod()
	{
		return passwod;
	}
	
	
	@FindBy(xpath="//button[@type=\"submit\"]")
	WebElement submt;
	public WebElement setsubmt()
	{
		return submt;
	}
	
}
