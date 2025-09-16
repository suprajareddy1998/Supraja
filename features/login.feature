@Login

@First

 
Feature: login feature

Background:
		Given user launches the browser
		And navigate to url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"	

Scenario: Successful Login
#	Given user launches the browser
#	And navigate to url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	When user enters the username and password
	And user clicked on login button
	Then user should be logged in 
	