	@simplelogin
	Feature: Login Functionality
	
	  Scenario: Successful Login
	
	    Given User launches browser
	    When User enters username as "mngr670266" and password as "pazYtuz" 
	    Then User should login successfully
	    Then User clicks New Customer option
	    Then User enters Customer Name as "Gopal" and clicks Female Gender	
	    Then User enters date of birth as "12/12/2000"
	    Then User enters Address as "TestAddress" and City as "TestCity"
	    Then User enters State as "TamilNadu" and Pin as "641109"	
	    Then User enters Tnumber as "9878948907" and Email as "Test@gmail.com"	
	    Then user clicks Submit button
	    
	    
	   