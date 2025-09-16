@Multiple

Feature: Testing the app with multiple inputs


@without
Scenario Outline:
	Given user launches the browser
	And navigate to url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	When the user enters the following credentials:
     | username | password  |
     | dmin    | admin123  |
     | user1    | pass123   |
     | Admin    | admin123  |
   Then the user should see the dashboard

@withangular
Scenario Outline:
	Given user launches the browser
	And navigate to url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
	When user enters the "<username>" and "<password>"
	Then clicked on submit button
 	Examples:
		| username	| password	| 	
		| admin    	| admin123  |
    	| user1    	| pass123   |
     	| Admin    	| guest123  |             