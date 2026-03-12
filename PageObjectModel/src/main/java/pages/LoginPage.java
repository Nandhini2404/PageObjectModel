package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class LoginPage extends BaseClass {
	
	// constructor concepts
	
	public LoginPage(ChromeDriver driver) 
	{
		this.driver=driver;
	}
	
	
	public LoginPage enterusername(String username) 
	{
		driver.findElement(By.id("username")).sendKeys(username);
		return this;
	}
	
	public LoginPage enterpassword(String password) 
	{
		driver.findElement(By.id("password")).sendKeys(password);
		return this;
	}
	
	public WelcomePage clickLoginButton() 
	{
		driver.findElement(By.className("decorativeSubmit")).click();
		//LoginPage lp= new LoginPage();
		return new WelcomePage(driver);
	}

	

}
