package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;



@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,features = {"./featurefiles/AdminLogin.feature"},
glue = {"stepDefination"},tags = ("@ValidData,@MultipleData"),
plugin = {"pretty","html:target/loginreport/cucumber",
		"junit:target/loginreport/cucumber.xml",
		"json:target/loginreport/cucumber.json"} )
public class AdminLogin extends AbstractTestNGCucumberTests {

}
