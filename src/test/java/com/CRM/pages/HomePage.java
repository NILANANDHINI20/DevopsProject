package com.CRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	// Encapsulation Principle= Private Data + Public Method

	private WebDriver driver;

	// Initialize Driver

	public HomePage(WebDriver driver) { //base class
		this.driver = driver;

	}

	// Data Member()Locator
 
	private By link = By.linkText("Sign In");

	// Method -Functionality to Test

	public String getAppURL() {

		return driver.getCurrentUrl();
	}

	public String getAppTitle() {
		
		return driver.getTitle();
	}
	
	public String getStatusOfLink() {
		driver.findElement(link).click();
		return driver.getCurrentUrl();
	}

}
