package com.test.StepDefinitions;

import static org.testng.Assert.fail;

import com.test.pages.LeavePage;
import com.test.pages.RecruitmentPage;

import io.cucumber.java.en.Then;

public class RecruitmentStepDefinitions {
	RecruitmentPage rp=new RecruitmentPage();
	LeavePage lp=new LeavePage();
	
	@Then("^User clicks on \"(.*)\" and select \"(.*)\" drop down on recruitment page$")
	public void userClicksOnDropDown(String fieldName,String option) {
		if(lp.selectFromDropDown(fieldName, option))
			   System.out.println("User selects the dropdown menu");
		   else
			   fail("Error during selection of option from dropmenu");
	}
	
	@Then("^User enter \"(.*)\" in the input on recruitment page$")
	public void userInputName(String name) {
		if(lp.enterName(name))
			   System.out.println("Emp name entered");
		   else
			   fail("Invalid emp name");
	}
	
	@Then("^User enter \"(.*)\" in the comma input on recruitment page$")
	public void userInputCommaSeparated(String string) {
		if(lp.enterWord(string))
			   System.out.println("Words are entered");
		   else
			   fail("Invalid words");
	}
	
	@Then("User clicks on \"(.*)\" calendar and selects \"(.*)\" on recruitment page")
	public void userClicksOnToCalendar(String fieldName,String date) {
		   if(rp.clickOnRecruitmentCalendar(fieldName, date))
			   System.out.println("Date is selected sucessfully");
		   else
			   fail("Date selection failed..");
	}
	
	
}
