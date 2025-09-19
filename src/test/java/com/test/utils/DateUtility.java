package com.test.utils;

import java.time.LocalDate;
import java.time.Month;

public class DateUtility {
	static int day,year;
	static Month month;
	
	public static void parseDate(String date) {
		 LocalDate currentDate= LocalDate.parse(date);
	        day = currentDate.getDayOfMonth();
	        month = currentDate.getMonth();
	        year = currentDate.getYear();
	}
}
