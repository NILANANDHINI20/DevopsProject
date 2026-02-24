package com.CRM.TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;


public class HomePageTestCase extends BaseClass {
	@Test(priority = 1)
	public void VerifyUrl() {
		
		String actlUrl = hp.getAppURL();
		Assert.assertTrue(actlUrl.contains("crm"),"Test Fail: URL Not Matched!");
		System.out.println("Test Pass: URL Matched!");
	}

	@Test(priority = 2)
	public void VerifyTitle() {
     String actTitle= hp.getAppTitle();
     Assert.assertTrue(actTitle.contains("Customer"),"Test Fail : Title Not Matched !");
     System.out.println("Test Pass: Title Matched !");
	}
	

	@Test(priority = 3)
	public void ValidateSignInLink() {
		String nxtpgUrl=hp.getStatusOfLink();
		Assert.assertTrue(nxtpgUrl.contains("login"),"Test Fail: Page Not Open!");
		System.out.println("Test Pass: Page Navigation done!");
      
	}

}
