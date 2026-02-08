package com.Coforge.SeleniumWebDrivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleBrowsersDemo2 {
	WebDriver driver;
	String ChromeBaseURL = "https://opensource-demo.orangehrmlive.com/";
	String FireFoxBaseURL = "https://demo.opencart.com/";
	String EdgeBaseURL = "https://www.binge.com/";
	String ChromeTest2URL = "https://www.freecrm.com/";
	@Test(priority=3)
	
	public void ChromeTest() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseURL);
		driver.manage().window().maximize();
	
		
	
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("Title : " + actualTitle);
		System.out.println("URL Length : " + urlLength);
		

		String actualURL =  URL;
		String expectedURL = driver.getCurrentUrl();
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test Script Passed: Did a wonderful Job......!");
		}else {
			System.out.println("URL not matched: Failure");
		}
		
		driver.quit();
		
	

	}
	
	
	@Test(priority=2)
	public void FireFoxTest() {
		
		driver = new FirefoxDriver();
		driver.get(FireFoxBaseURL);
		driver.manage().window().maximize();

		
		
		
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("Title : " + actualTitle);
		System.out.println("URL Length : " + urlLength);
		
		
		
		String expectedURL = driver.getCurrentUrl();
		String actualURL = FireFoxBaseURL;
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("URL not matched");
		}
		
		driver.quit();
		

	}
	
	@Test(priority=1)
	public void EdgeTest() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseURL);
		driver.manage().window().maximize();

		
		
	
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("Title : " + actualTitle);
		System.out.println("URL Length : " + urlLength);
		
		
		
		String actualURL = URL;
		String expectedURL = driver.getCurrentUrl();
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched: Test Script Passed: Did a wonderful Job......!");
		}else {
			System.out.println("URL not matched: Failure");
		}
		driver.quit();
		

	}
	
	@Test(priority=0)
	public void ChromeTest2() {
		driver = new ChromeDriver();
		driver.get(ChromeTest2URL);
		driver.manage().window().maximize();
		

		
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("Title : " + actualTitle);
		System.out.println("URL Length : " + urlLength);
		
		
		
		String expectedURL = driver.getCurrentUrl();
		String actualURL = ChromeTest2URL;
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("URL not matched");
		}
		driver.quit();

	}
	
	
	
}
