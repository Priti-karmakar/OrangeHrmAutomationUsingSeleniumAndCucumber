package com.test.runner;

import org.testng.annotations.Test;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@Test
@CucumberOptions(
	features = {"classpath:Features"},
			monochrome = true,
			plugin = {"pretty",
	                //"html:test-output/cucumber-report/cucumber.html",
	                //"json:target/cucumber-report/cucumber.json",
	                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
			glue= {"com.test.StepDefinitions"},
			dryRun = false,
	tags="@Product"
)
/*
 * TestNG TestRunner class is required to execute Cucumber test cases mentioned
 * in Feature Files
 **/
public class TestRunner extends AbstractTestNGCucumberTests {
	
}