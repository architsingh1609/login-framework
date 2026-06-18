package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {
	
	WebDriver driver;
	
	public loginPage(WebDriver driver) {
		this.driver = driver;
	}
		// Locaters 
	
	By username = By.xpath("//input[@name='username']");
	By password = By.xpath("//input[@name='password']");
	By submit = By.xpath("//button[@type='submit']");
	// Action Methods 
public void enterusername(String Admin) {
	driver.findElement(username).sendKeys(Admin);
	
}
public void enterpassword(String admin123) {
	driver.findElement(password).sendKeys(admin123);
	
}
public void enter() {
	driver.findElement(submit).click();
}
}
