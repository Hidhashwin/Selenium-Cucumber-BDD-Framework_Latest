package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewCustomerpage {
	WebDriver driver;

	public NewCustomerpage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators
	By NewCustomerOption = By.xpath("//a[text()='New Customer']");
	By customername = By.name("name");
	By FemaleRadio = By.name("rad1");
	By DOB = By.name("dob");
	By addressbox = By.name("addr");
	By city = By.name("city");
	By state = By.name("state");
	By PIN = By.name("pinno");
	By Tnum = By.name("telephoneno");
	By email = By.name("emailid");
	By submitbtn = By.name("sub");

	// Methods
	public void ClickNewCustmer() {
		driver.findElement(NewCustomerOption).click();
	}

	public void EnterCustomername(String cname) {
		driver.findElement(customername).sendKeys(cname);
	}

	public void ClickFemaleRadio() {
		driver.findElement(FemaleRadio).click();
	}

	public void EnterDOB(String Dateofbirth) {
		driver.findElement(DOB).sendKeys(Dateofbirth);
	}

	public void EnterAddress(String Addressdetails) {
		driver.findElement(addressbox).sendKeys(Addressdetails);
	}

	public void EnterCity(String Cityname) {
		driver.findElement(city).sendKeys(Cityname);
	}

	public void EnterState(String statename) {
		driver.findElement(state).sendKeys(statename);
	}

	public void EnterPIN(String PINnum) {
		driver.findElement(PIN).sendKeys(PINnum);
	}

	public void EnterTnum(String Tnumber) {
		driver.findElement(Tnum).sendKeys(Tnumber);
	}

	public void Enteremail(String emailaddress) {
		driver.findElement(email).sendKeys(emailaddress);
	}

	public void ClickSumintBtn() {
		driver.findElement(submitbtn).click();
	}

}
