package pageObjects;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RadiobuttonsPage extends BasePage{
	
	public RadiobuttonsPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[text()=\"Radio Buttons\"]")
	WebElement rb;
	public void setrb()
	{
//		rb.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", rb);
	}
	
	
	@FindBy(xpath="//li[text()=\"Radio Buttons\"]")
	WebElement rbh;
	public void setrbh()
	{
		String value=rbh.getText();
		System.out.println(value);
		if(value.equals("Radio Buttons"))
		{
			System.out.println("navigates to radio button page");
		}
		else
		{
			System.out.println("unsuccessful");
		}
	}
	
	
	@FindBy(xpath="//div[@class=\"form-check\"]['+i+']//input[@name=\"color\"]")
	List<WebElement> rbutton;
	
	@FindBy(xpath="//div[@class=\"col-md-3 mb-2\"][1]//div[@class=\"form-check\"]['+i+']//label[@class=\"form-check-label\"]")
	List<WebElement> colour;
	
	@FindBy(xpath="//div[@class=\"col-md-3 mb-2\"][1]//div[@class=\"form-check\"]")
	List<WebElement> size;
	public void setsrb()
	{
		int siz=size.size();
		System.out.println(siz);
		for(int i=0;i<siz;i++)
		{
			if(rbutton.get(i).isSelected())
			{
				continue;
			}
			else
			{
				WebElement bb=rbutton.get(i);
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].scrollIntoView(true);", bb);
				js.executeScript("arguments[0].click();", bb);
//				rbutton.get(i).click();
				break;
			}
		}
	}
}
