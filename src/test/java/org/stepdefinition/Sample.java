package org.stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;



public class Sample  {

	public WebDriver driver;
	
	@Given("user opens the Chrome browser")
	public void userOpensTheChromeBrowser() {
	   
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@When("user navigates to Facebook application")
	public void userNavigatesToFacebookApplication() {
	    
		driver.get("https://www.facebook.com/");
	}

	@When("user enters {string} in email field")
	public void userEntersInEmailField(String emails) {
	    WebElement e = driver.findElement(By.xpath("//input[@name='email']"));
	    e.sendKeys(emails);
	}

	@When("user enters {string} in password field")
	public void userEntersInPasswordField(String pass) {
		WebElement e = driver.findElement(By.xpath("//input[@name='pass']"));
	    e.sendKeys(pass);
	}

	@When("user clicks on login button")
	public void userClicksOnLoginButton() {
		
		WebElement butn = driver.findElement(By.xpath("//span[text()='Log in']"));
	    butn.click();
	}

	@Then("user should close the browser")
	public void userShouldCloseTheBrowser() {
	    
		driver.close();
	}

	

	
		
	}
	

