package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;

public class hookstest {

	public static WebDriver driver;
	ConfigReader config = new ConfigReader();

	@Before
	public void setup() {

		String browser = config.getBrowser();

		switch (browser.toLowerCase()) {

		case "chrome":
			driver = new ChromeDriver();
			ChromeOptions options = new ChromeOptions();

			options.addArguments("--headless=new");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");

			driver = new ChromeDriver(options);
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;

		case "edge":
			driver = new EdgeDriver();
			break;

		default:
			throw new RuntimeException("Unsupported Browser: " + browser);
		}

		driver.manage().window().maximize();
	}

	@After
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}

	}

}
