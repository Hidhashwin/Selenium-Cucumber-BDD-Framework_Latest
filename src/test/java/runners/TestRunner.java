package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
        features = "src/test/resources/features/NewCustomer.feature",
        glue = {"stepdefinitions","hooks"},
        dryRun = false,
        monochrome = true,
        plugin = { "pretty",
        "html:target/cucumber-report.html",
        "json:target/cucumber-report.json",
        "junit:target/cucumber-report.xml"
        },
        tags = "@simplelogin"
        
    )

public class TestRunner {

}