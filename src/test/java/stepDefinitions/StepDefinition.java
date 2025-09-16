package stepDefinitions;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;
import pageObjects.RadiobuttonsPage;
import pageObjects.fileuploadPage;

public class StepDefinition {

	WebDriver driver;
	LoginPage lp;
	RadiobuttonsPage rp;
	fileuploadPage fp;
	
	
	@Given("user launches the browser")
	public void user_launches_the_browser() {
	   driver=new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Given("navigate to url {string}")
	public void navigate_to_url(String string) {
	   driver.get(string);
	}

	@When("user enters the username and password")
	public void user_enters_the_username_and_password() {
		lp=new LoginPage(driver);
	    lp.un();
	}

	@When("user clicked on login button")
	public void user_clicked_on_login_button() {
		lp=new LoginPage(driver);
		lp.pw();
	}

	@Then("user should be logged in")
	public void user_should_be_logged_in() {
		lp=new LoginPage(driver);
		lp.sm();
	}
	
	
	//radio buttons 
	
	@When("user clicks on radiobuttons")
	public void user_clicks_on_radiobuttons() {
	  rp=new RadiobuttonsPage(driver);
	  rp.setrb();
	}

	@When("user navigates to radiobuttons page")
	public void user_navigates_to_radiobuttons_page() {
		rp=new RadiobuttonsPage(driver);
		rp.setrbh();
	}

	@When("select the radio button which is not selected")
	public void select_the_radio_button_which_is_not_selected() {
		rp=new RadiobuttonsPage(driver);
		rp.setsrb();
	}

	@Then("it should be slected")
	public void it_should_be_slected() {
		rp=new RadiobuttonsPage(driver);
	}
		
	//File Uploading
		
		@When("user clicks on file upload")
		public void user_clicks_on_file_upload() {
		    fp=new fileuploadPage(driver);
		    WebElement fupload=fp.setfu();
		    JavascriptExecutor js=(JavascriptExecutor)driver;
		    js.executeScript("arguments[0].click();", fupload);
	//	    fupload.click();
		}

//		@When("user should navigate to file upload page")
//		public void user_should_navigate_to_file_upload_page() {
//			fp=new fileuploadPage(driver);
//			
//			
//		}
//
//		@When("user clicks on choose file")
//		public void user_clicks_on_choose_file() {
//			fp=new fileuploadPage(driver);
//			WebElement fchose=fp.setfc();
//			
//		}

		@When("user uploads the file")
		public void user_uploads_the_file() {
			fp=new fileuploadPage(driver);
			WebElement choosingfile=fp.setfc();
			choosingfile.sendKeys("C:\\Users\\Public\\paths.txt");
			
		}

		@When("user clicked on upload")
		public void user_clicked_on_upload() {
			fp=new fileuploadPage(driver);
			WebElement uclick=fp.setup();
			uclick.click();
			
		}

//		@Then("user navigates to file uploaded page")
//		public void user_navigates_to_file_uploaded_page() {
//			fp=new fileuploadPage(driver);
//			
//		}
		
		
		//Multiple Inputs
		
		@When("the user enters the following credentials:")
		public void the_user_enters_the_following_credentials(DataTable dataTable) throws InterruptedException {
		  lp=new LoginPage(driver);
		  WebElement we=lp.setusernam();
		  WebElement wp=lp.setpasswod();
		  
		  WebElement suu=lp.setsubmt();
		  
		  String uname="";
		  String pword="";
		  List<Map<String,String>> cred=dataTable.asMaps(String.class,String.class);
		  System.out.println(cred.size());
		  for(int i=0;i<cred.size();i++)
		  {
			 String un= cred.get(i).get("username");
			 String pw= cred.get(i).get("password");
			 System.out.println(pw);
			 we.sendKeys(un);
			 wp.sendKeys(pw);
			 
			 JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("arguments[0].click();", suu);
				
				Thread thread = new Thread();
				thread.wait(50);
			  
		  }
		  
		  
		  
//		  for(Map<String,String> e: cred)
//		  {
			  
			  
//		  for(Map.Entry<String,String> entry : e.entrySet())
//		  {
			  
			  
//			 for(String value:e.values()) 
//			 {
//				we.sendKeys(value);
//			 }
			 
			 
//			 String z= entry.getKey();
//			 System.out.println(z);
//			 we.sendKeys(z);
//			 String y=entry.getValue();
//			 System.out.println(y);
//			 wp.sendKeys(y);
//		  }
			  
//		  uname=e.get("username");
//		  we.sendKeys(uname);
//		  System.out.println(e.get("username"));
//		  pword=e.get("password");
//		  wp.sendKeys(pword);
//		  System.out.println(e.get("password"));
		  }
		  

		@Then("the user should see the dashboard")
		public void the_user_should_see_the_dashboard() {
		   lp=new LoginPage(driver);
		   WebElement suu=lp.setsubmt();
		   JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", suu);
		}
		
		
		//multiple inputs using angular brackets
		
		@When("user enters the {string} and {string}")
		public void user_enters_the_and(String string, String string2) {
			lp=new LoginPage(driver);
			 WebElement we=lp.setusernam();
			  WebElement wp=lp.setpasswod();
			  we.sendKeys(string);
			  wp.sendKeys(string2);
		}

		@Then("clicked on submit button")
		public void clicked_on_submit_button() {
		   lp=new LoginPage(driver);
		   WebElement suu=lp.setsubmt();
		   JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", suu);
		}
	}

