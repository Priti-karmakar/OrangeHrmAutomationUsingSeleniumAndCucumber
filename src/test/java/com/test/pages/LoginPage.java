package com.test.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.test.StepDefinitions.Hooks;


public class LoginPage {
	@FindBy(xpath="//input[@placeholder='Username']")
	private WebElement eleTextboxUsername;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	private WebElement eleTextboxPassword;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement eleBtnLogin;
	

	public LoginPage(){
		PageFactory.initElements(Hooks.getDriver(),this);
	}
	
	public boolean enterUsernameAndPassword(String username,String password){
		boolean valid=false;
		try {
			eleTextboxUsername.sendKeys(username);
			eleTextboxPassword.sendKeys(password);
			valid=true;
		}catch(NoSuchElementException |IllegalArgumentException |StaleElementReferenceException e){
			e.printStackTrace();
			valid=false;
		}
		return valid;
	}
	
	public boolean login() {
		boolean valid=false;
		try {
			eleBtnLogin.click();
			//validating login
			Thread.sleep(1000);
			if(Hooks.getDriver().getPageSource().contains("Dashboard")) {
				System.out.println("Navigated to next page");
				valid=true;
			}
		}catch(Exception e){
			e.printStackTrace();
			valid=false;
		}
		return valid;
	}
	
}
