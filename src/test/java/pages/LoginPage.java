package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators
	By txtUsername = By.name("uid");
	By txtPassword = By.name("password");
	By btnLogin = By.name("btnLogin");

	// Methods
	public void enterUsername(String uname) {
		driver.findElement(txtUsername).sendKeys(uname);
	}

	public void enterPassword(String pwd) {
		driver.findElement(txtPassword).sendKeys(pwd);
	}

	public void clickLogin() {
		driver.findElement(btnLogin).click();
	}
}