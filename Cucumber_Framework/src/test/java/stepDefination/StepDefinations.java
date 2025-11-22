package stepDefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinations {
	WebDriver driver;
	String Exp_Id ="";

	@Given("user navigate url {string} in a browser")
	public void user_navigate_url_in_a_browser(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
	}

	@When("user enter user as {string}")
	public void user_enter_user_as(String user) {
		driver.findElement(By.name("txtUsername")).sendKeys(user);
	}

	@When("user enter pass as {string}")
	public void user_enter_pass_as(String pass) {
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
	}

	@When("user click login button")
	public void user_click_login_button() throws Throwable {
		driver.findElement(By.name("Submit")).click();
		Thread.sleep(2000);
	}

	@Then("user should login successfully")
	public void user_should_login_successfully() {
		String Expected ="dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(Expected))
		{
			Reporter.log("Login Success",true); 
		}
		else
		{
			//capture error message
			String error_message = driver.findElement(By.id("spanMessage")).getText();
			Reporter.log(error_message,true);
		}
	}

	@When("user logout application")
	public void user_logout_application() {
		driver.quit();
	}
	@Then("Navigate to Add Employe page")
	public void navigate_to_Add_Employe_page() {
		driver.findElement(By.xpath("//a[@id='menu_pim_viewPimModule']")).click();
		driver.findElement(By.xpath("//input[@id='btnAdd']")).click();
	}

	@When("user enter  fname using{string}")
	public void user_enter_fname_using(String fname) {
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys(fname);
	}

	@When("user enter mname  using {string}")
	public void user_enter_mname_using(String mname) {
		driver.findElement(By.xpath("//input[@id='middleName']")).sendKeys(mname);
	}

	@When("user enter  lname using {string}")
	public void user_enter_lname_using(String lname) {
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(lname);
	}

	@When("user captur empid")
	public void user_captur_empid() {
		Exp_Id = driver.findElement(By.xpath("//input[@id='employeeId']")).getAttribute("value");
	}

	@When("user click save button")
	public void user_click_save_button() throws Throwable {
		driver.findElement(By.xpath("//input[@id='btnSave']")).click();
		Thread.sleep(2000);
	}

	@Then("validate empid in table")
	public void validate_empid_in_table() throws Throwable {
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@id='menu_pim_viewEmployeeList']")).click();
		driver.findElement(By.xpath("//input[@id='empsearch_id']")).sendKeys(Exp_Id);
		driver.findElement(By.xpath("//input[@id='searchBtn']")).click();
		WebElement emptable =  driver.findElement(By.id("resultTable"));
		Thread.sleep(4000);
		List<WebElement> rows = emptable.findElements(By.tagName("tr"));
		Thread.sleep(2000);
		boolean flag = false;

		for(int i=1;i<rows.size();i++)
		{
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			if(cols.get(1).getText().equals(Exp_Id))
			{
				flag = true;
				break;
			}
		}

		if(flag)
		{
			Reporter.log("Add Employee Success",true);
		}else
		{
			Reporter.log("Add Employee UnSuccess",true);
		}


	}


}
