	@simplelogin
	Feature: Login Functionality
	
	  Scenario Outline: Successful Login
	
	    Given User launches browser
	    #When User enters username as "mngr670266" and password as "pazYtuz" 
	    When User enters username as "<username>" and password as "<password>"
	    Then User should login successfully
	    
	    Examples:
      | username   | password |
      | mngr670266 | pazYtuz  |
      | mngr670267 | pazYtua  |
      | mngr670268 | pazYtub  |