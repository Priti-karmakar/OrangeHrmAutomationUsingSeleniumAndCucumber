package com.test.pages;

import java.time.Month;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.test.StepDefinitions.Hooks;
import com.test.utils.DateUtility;

public class RecruitmentPage {
	
	static int day,year;
	static Month month;
	
	public RecruitmentPage(){
		PageFactory.initElements(Hooks.getDriver(),this);
	}
	
	public WebElement RecruitmentCalendarBtn(String fieldName) {
		return Hooks.getDriver().findElement(By.xpath("//input[@placeholder='"+fieldName+"']//parent::div//i"));
	}
	
	public boolean clickOnRecruitmentCalendar(String fieldName,String date) {
		boolean valid=false;
		try {
			Thread.sleep(2000);
			WebElement eleCalendarBtn=RecruitmentCalendarBtn(fieldName);
			eleCalendarBtn.click();
			DateUtility.parseDate(date);
	        System.out.println(day+" "+month+" "+year);
	        new LeavePage().calendarOperation();
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
}
