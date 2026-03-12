package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class WelcomePage extends BaseClass {
	
	// constructor concepts
	
		public WelcomePage(ChromeDriver driver) 
		{
			this.driver=driver;
		}
	
	
public MyhomePage clickCrmsfalink() 
{
	driver.findElement(By.linkText("CRM/SFA")).click();
	return new MyhomePage(driver);
}
}
