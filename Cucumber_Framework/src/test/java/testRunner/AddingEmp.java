package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,features = {"./featurefiles/AdminLogin.feature"},
glue = {"stepDefination"},tags = ("@Addemp"),monochrome = true,
plugin = {"pretty","html:target/AddEmpreport/cucumber",
		"junit:target/AddEmpreport/cucumber.xml",
		"json:target/AddEmpreport/cucumber.json"})
public class AddingEmp extends AbstractTestNGCucumberTests {

}
