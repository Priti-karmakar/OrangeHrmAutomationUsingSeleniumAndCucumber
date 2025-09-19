package com.test.pages;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.test.StepDefinitions.Hooks;
import com.test.utils.DateUtility;

public class LeavePage {
	
	@FindBy(xpath="//div[@class='oxd-calendar-selector-year-selected']//p")
	private WebElement eleYear;
	
	@FindBy(xpath="//div[@class='oxd-calendar-selector-month-selected']//p")
	private WebElement eleMonth;
	
	@FindBy(xpath="//div[@class='oxd-calendar-date']")
	private WebElement eleDay;
	
	@FindBy(xpath="//div[@class='oxd-calendar-selector-year-selected']//i")
	private WebElement eleBtnYearDropDown;
	
	@FindBy(xpath="//ul[@class='oxd-calendar-dropdown']//li")
	private List<WebElement> eleOptionYear;
	
	@FindBy(xpath="//div[@class='oxd-calendar-selector-month-selected']//i")
	private WebElement eleBtnMonthDropDown;
	
	@FindBy(xpath="//ul[@class='oxd-calendar-dropdown']//li")
	private List<WebElement> eleOptionMonth;
	
	@FindBy(xpath="//div[@class='oxd-calendar-date']")
	private List<WebElement> eleOptionDates;
	
	@FindBy(xpath="//label[text()='Show Leave with Status']//parent::div//parent::div//i")
	private WebElement eleDropDownArrow;
	
	@FindBy(xpath="//div[contains(@class,'oxd-select-option')]")
	private List<WebElement> eleSelectOption;
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement eleName;
	
	@FindBy(xpath="//input[@placeholder='Enter comma separated words...']")
	private WebElement eleWords;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement eleSearchBtn;
	
	static int day,year;
	static Month month;
	
	public LeavePage(){
		PageFactory.initElements(Hooks.getDriver(),this);
	}
	
	public WebElement LeaveCalendarBtn(String fieldName) {
		return Hooks.getDriver().findElement(By.xpath("//label[text()='"+fieldName+"']//parent::div//parent::div//i"));
	}
	
	public void calendarOperation() {
		try{
			Thread.sleep(3000);
			System.out.println(eleYear.getText());
			if(year!=Integer.parseInt(eleYear.getText())) {
				System.out.println("Inside year block");
				eleBtnYearDropDown.click();
				for(WebElement w:eleOptionYear) {
					if(Integer.parseInt(w.getText())==year)
						w.click();
				}
			}
			System.out.println(eleMonth.getText()+" "+month);
			if(!(Month.valueOf(eleMonth.getText().toUpperCase()).equals(month))) {
				System.out.println("Inside month block");
				eleBtnMonthDropDown.click();
				for(WebElement w:eleOptionMonth) {
					if(Month.valueOf(w.getText().toUpperCase()).equals(month)) {
						w.click();
					}
				}
			}
			Thread.sleep(2000);
			System.out.println(eleDay.getText()+" "+day);
			if(day!=Integer.parseInt(eleDay.getText())) {
				System.out.println("Inside date block");
				for(WebElement w:eleOptionDates) {
					if(Integer.parseInt(w.getText())==day) {
						w.click();
					}
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	public boolean clickOnLeaveCalendar(String fieldName,String date) {
		boolean valid=false;
		try {
			Thread.sleep(2000);
			WebElement eleCalendarBtn=LeaveCalendarBtn(fieldName);
			eleCalendarBtn.click();
			DateUtility.parseDate(date);
	        System.out.println(day+" "+month+" "+year);
	        calendarOperation();
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
	
	
	public boolean selectFromDropDown(String fieldName,String option) {
		boolean valid=false;
		try {
			Thread.sleep(2000);
			WebElement eleDropDownArrow=Hooks.getDriver().findElement(By.xpath("//label[text()='"+fieldName+"']//parent::div//parent::div//i"));
			eleDropDownArrow.click();
			for(WebElement w:eleSelectOption) {
				if(w.getText().equals(option)) {
					System.out.println("User is in drop down loop");
					w.click();
					System.out.println("After click");
					valid=true;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
	
	public boolean enterName(String name) {
		boolean valid=false;
		try {
			eleName.sendKeys(name);
			Thread.sleep(2000);
			List<WebElement> listOfNames=Hooks.getDriver().findElements(By.xpath("//div[@class='oxd-autocomplete-option']"));
			listOfNames.get(0).click();
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
	
	public boolean enterWord(String string) {
		boolean valid=false;
		try {
			eleWords.sendKeys(string);
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
	
	public boolean clickCheckBox(String fieldName) {
		boolean valid=false;
		WebElement eleBtnCheckBox=Hooks.getDriver().findElement(By.xpath("//p[text()='"+fieldName+"']//parent::div//span"));
		try {
			Thread.sleep(2000);
			eleBtnCheckBox.click();
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
	
	public boolean clickSubmitButton() {
		boolean valid=false;
		try {
			Thread.sleep(2000);
			eleSearchBtn.click();
			valid=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return valid;
	}
}
