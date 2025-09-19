package com.test.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.test.StepDefinitions.Hooks;

public class DashBoardPage {
	@FindBy(xpath="//span[text()='Leave']")
	private WebElement eleLeaveBtn;
	
	@FindBy(xpath="//span[text()='Recruitment']")
	private WebElement eleRecruitmentBtn;
	
	public DashBoardPage(){
		PageFactory.initElements(Hooks.getDriver(),this);
	}
	
	public boolean clickOnLeaveBtn() {
		boolean valid=false;
		try {
			eleLeaveBtn.click();
			//validating login
			if(Hooks.getDriver().getPageSource().contains("Leave")) {
				System.out.println("Navigated to next page");
				valid=true;
			}
		}catch(NoSuchElementException|StaleElementReferenceException e){
			e.printStackTrace();
			valid=false;
		}
		return valid;
	}
	
	public boolean clickOnRecruitmentBtn() {
		boolean valid=false;
		try {
			eleRecruitmentBtn.click();
			//validating login
			if(Hooks.getDriver().getPageSource().contains("Recruitment")) {
				System.out.println("Navigated to next page");
				valid=true;
			}
		}catch(NoSuchElementException|StaleElementReferenceException e){
			e.printStackTrace();
			valid=false;
		}
		return valid;
	}
}
