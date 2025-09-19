package com.test.StepDefinitions;

import static org.testng.Assert.fail;

import com.test.pages.DashBoardPage;

import io.cucumber.java.en.And;

public class DashBoardStepDefinitions {
	DashBoardPage dashboard=new DashBoardPage();
	
	@And("User clicks on leave button")
	public void userClicksOnLogin() {
	    if(dashboard.clickOnLeaveBtn())
	    	System.out.println("Clicked on leave Button successfully");
	    else
	    	fail("Invalid login credentials");
	}
	
	@And("User clicks on recruitment button")
	public void userClicksOnRecruitment() {
	    if(dashboard.clickOnRecruitmentBtn())
	    	System.out.println("Clicked on recruitment Button successfully");
	    else
	    	fail("Invalid login credentials");
	}
}
