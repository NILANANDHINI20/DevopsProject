package com.CRM.TestCases;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

public class LoginPageTestCase extends BaseClass {
	@BeforeClass
	public void pageSetup() {
		hp.getStatusOfLink();
	}

	@Test(priority = 4)
	public void validateLogin() {
		String url = lp.doLogin("test@gmail.com", "test123");
		Assert.assertTrue(url.contains("crm"),"Test Fail: Not Logged In !!");
		System.out.println("Test Pass: Logged In!! ");
	}
}
