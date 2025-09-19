package com.test.StepDefinitions;

import static org.testng.Assert.fail;

import com.test.pages.LeavePage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class LeaveStepDefinitions {
	LeavePage lp=new LeavePage();
	
	@Then("^User clicks on \"(.*)\" calendar and selects \"(.*)\"$")
	public void userClicksOnToCalendar(String fieldName,String date) {
	   if(lp.clickOnLeaveCalendar(fieldName, date))
		   System.out.println("Date is selected sucessfully");
	   else
		   fail("Date selection failed..");
	}
	
	@Then("^User clicks on \"(.*)\" and select \"(.*)\" drop down$")
	public void userClicksOnDropDown(String fieldName,String option) {
		if(lp.selectFromDropDown(fieldName, option))
			   System.out.println("User selects the dropdown menu");
		   else
			   fail("Error during selection of option from dropmenu");
	}
	
	@Then("^User enter \"(.*)\" in the input$")
	public void userInputName(String name) {
		if(lp.enterName(name))
			   System.out.println("Emp name entered");
		   else
			   fail("Invalid emp name");
	}
	
	@Then("^User enter \"(.*)\" in the comma input$")
	public void userInputCommaSeparated(String string) {
		if(lp.enterWord(string))
			   System.out.println("Words are entered");
		   else
			   fail("Invalid words");
	}
	
	@And("User clicks on checkBox")
	public void userClicksOnCheckBox() {
		if(lp.clickCheckBox("Include Past Employees"))
			   System.out.println("Check Box is clicked");
		   else
			   fail("Invalid username and password");
	}
	
	@And("User clicks on search button")
	public void userClicksOnSearchButton() {
		if(lp.clickSubmitButton()) {
			System.out.println("Submit is clicked");
		}else {
			fail("Cannot click submit");
		}
	}
}
