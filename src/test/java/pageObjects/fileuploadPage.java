package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class fileuploadPage extends BasePage{
	public fileuploadPage (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()=\"File Upload\"]")
	WebElement fu;
	public WebElement setfu()
	{
		return fu;
	}
	
	@FindBy(xpath="//input[@id=\"fileInput\"]")
	WebElement fc;
	public WebElement setfc()
	{
		return fc;
	}
	
	@FindBy(xpath="//button[@id=\"fileSubmit\"]")
	WebElement up;
	public WebElement setup()
	{
		return up;
	}
	
	@FindBy(xpath="//li[text()=\"File Uploaded!\"]")
	WebElement fud;
	public WebElement setfud()
	{
		return fud;
	}
	

}
