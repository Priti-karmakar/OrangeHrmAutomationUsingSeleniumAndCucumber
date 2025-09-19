package com.test.StepDefinitions;

import static org.testng.Assert.fail;

import com.test.pages.LoginPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginStepDefinitions {
	
	LoginPage loginPage=new LoginPage();

	@Given("User is on login page")
	public void userIsOnLoginPage() {
		Hooks.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println("Inside the website");
	}

	@When("^User enters \"(.*)\" and \"(.*)\"$")
	public void userEntersUsernameAndPassword(String username,String password) {
	   if(loginPage.enterUsernameAndPassword(username, password))
		   System.out.println("Username and password entered");
	   else
		   fail("Invalid username and password");
	}

	@And("User clicks on login and navigated to the home page")
	public void userClicksOnLogin() {
	    if(loginPage.login())
	    	System.out.println("Click on login");
	    else
	    	fail("Invalid login credentials");
	}

}
