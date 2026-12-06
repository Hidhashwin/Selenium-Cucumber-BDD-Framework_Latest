package stepdefinitions;

import java.util.List;

import hooks.hookstest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {
	
	ConfigReader config = new ConfigReader();
	LoginPage loginPage = new LoginPage(hookstest.driver);

	@Given("User launches browser")
	public void user_launches_browser() {
		System.out.println("Browser launched");
		hookstest.driver.get(config.getUrl());

	}

	@When("User enters username as {string} and password as {string}")
	public void user_enters_username_and_password(String uname, String Pword) {
		System.out.println("Credentials entered using parameter");
		loginPage.enterUsername(uname);
		loginPage.enterPassword(Pword);
	}

	@When("User enters username and password")
	public void user_enters_username_and_password(DataTable dataTable) {
		System.out.println("Credentials entered using data table");

		List<List<String>> data = dataTable.asLists();

		String uname = data.get(1).get(0);
		String pword = data.get(1).get(1);

		loginPage.enterUsername(uname);
		loginPage.enterPassword(pword);

	}

	@Then("User should login successfully")
	public void user_should_login_successfully() {
		System.out.println("Login successful");
		loginPage.clickLogin();

	}

}