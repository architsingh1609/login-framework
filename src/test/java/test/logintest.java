package test;

import org.testng.annotations.Test;

import BaseClass.BaseClass;
import pages.loginPage;

public class logintest extends BaseClass {

	@Test
	public void logintest() throws InterruptedException {
		
		loginPage lp = new loginPage(driver);
		
		lp.enterusername("Admin");
		Thread.sleep(3000);
		lp.enterpassword("admin123");
		Thread.sleep(3000);
		lp.enter();
		
		
	}
	
}
