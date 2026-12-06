package stepdefinitions;

import hooks.hookstest;

import io.cucumber.java.en.Then;

import pages.NewCustomerpage;

public class NewCustomer {

	NewCustomerpage newCustomerpage = new NewCustomerpage(hookstest.driver);

	@Then("User clicks New Customer option")
	public void click_NewCustomer() {

		newCustomerpage.ClickNewCustmer();
		System.out.println("User enters to the New customer page");
	}

	@Then("User enters Customer Name as {string} and clicks Female Gender")
	public void enter_Customername(String Custname) {

		newCustomerpage.EnterCustomername(Custname);
		newCustomerpage.ClickFemaleRadio();
	}

	@Then("User enters date of birth as {string}")
	public void enter_DOB(String DateOFBirth) {

		newCustomerpage.EnterDOB(DateOFBirth);

	}

	@Then("User enters Address as {string} and City as {string}")
	public void enter_Address_city(String address, String city) {

		newCustomerpage.EnterAddress(address);
		newCustomerpage.EnterCity(city);

	}

	@Then("User enters State as {string} and Pin as {string}")
	public void enter_State_Pinnum(String state, String Pinnum) {

		newCustomerpage.EnterState(state);
		newCustomerpage.EnterPIN(Pinnum);

	}

	@Then("User enters Tnumber as {string} and Email as {string}")
	public void enter_Tnumber_Email(String Telenum, String email) {

		newCustomerpage.EnterTnum(Telenum);
		newCustomerpage.Enteremail(email);

	}

	@Then("user clicks Submit button")
	public void click_submitbtn() {
		newCustomerpage.ClickSumintBtn();
	}
}
