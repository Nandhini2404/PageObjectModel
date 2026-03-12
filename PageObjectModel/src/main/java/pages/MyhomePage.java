package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class MyhomePage extends BaseClass {
	
	// constructor concepts
	
		public MyhomePage(ChromeDriver driver) 
		{
			this.driver=driver;
		}
	
	
	public MyleadsPage clickLeadsLink() 
	{
		driver.findElement(By.linkText("Leads")).click();
		return new MyleadsPage(driver);
	}

}
