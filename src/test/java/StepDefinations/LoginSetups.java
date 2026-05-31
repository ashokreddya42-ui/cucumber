package StepDefinations;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginSetups {

	WebDriver driver;
	@Given("user on login page")
	public void userOnLoginPage() {
	    WebDriverManager.chromedriver().setup();  // ✅ auto handles version
	    driver = new ChromeDriver();
	    driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	}
	@When("user enter username and password")
	public void userEnterValidEmailIdandPassword() {
		driver.findElement(By.name("email")).sendKeys("keshavar3@gmail.com");
		driver.findElement(By.name("password")).sendKeys("12345");
		
	}
	
	@And("user click on login button")
	public void clickOnLogin() {
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
	}
	@Then("user should see login page")
	public void userShouldSeeLoginPage() {
		
        
		String actualText =driver.findElement(By.linkText("Edit your account information")).getText();
		Assert.assertEquals("Edit your account information", actualText);
		
		driver.quit();
	}
	
	
}
