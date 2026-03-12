package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class MyleadsPage extends BaseClass{
	
	// constructor concepts
	
		public MyleadsPage(ChromeDriver driver) 
		{
			this.driver=driver;
		}
	

	public CreateLeadPage clickCreateLeadLink() 
	{
		driver.findElement(By.linkText("Create Lead")).click();
		return new CreateLeadPage(driver);
	}
}
