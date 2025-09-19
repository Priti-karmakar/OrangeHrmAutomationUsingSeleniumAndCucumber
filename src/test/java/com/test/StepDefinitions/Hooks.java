package com.test.StepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.cucumber.java.AfterStep;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
	
	static WebDriver driver = null;
	
	@BeforeAll
	public static void StartBrowser() {
		Properties p = new Properties();

		try {
			InputStream is = new FileInputStream("src/test/resources/config.properties");
			p.load(is);
			if (p.getProperty("browser").equals("edge")) {
				WebDriverManager.edgedriver().setup();
				EdgeOptions e = new EdgeOptions();
				if (p.getProperty("headlessMode").equals("true"))
					e.addArguments("headless");
				driver = new EdgeDriver(e);
			} else if (p.getProperty("browser").equals("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions co = new ChromeOptions();
				if (p.getProperty("headlessMode").equals("true"))
					co.addArguments("headless");
				driver = new ChromeDriver(co);
			} else
				System.out.println("Incorrect browser");

		} catch (IOException e) {
			e.printStackTrace();
		}

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().window().maximize();
		
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
	
	@AfterStep
	public static void attachScreenshot(Scenario scenario) {
		System.out.println("Runs after every steps");
		String screenshotName = scenario.getName().replaceAll(" ", "_");
	    final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	    scenario.attach(screenshot, "image/png", screenshotName); 
	}
	
	
//	@AfterAll
//	public static void closeDriver(){
//		try {
//			driver.close();
//			driver.quit();
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
	
}
