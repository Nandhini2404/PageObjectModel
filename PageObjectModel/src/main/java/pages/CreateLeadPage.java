package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class CreateLeadPage extends BaseClass{
	
	// constructor concepts
	
		public CreateLeadPage(ChromeDriver driver) 
		{
			this.driver=driver;
		}
	
	

	public CreateLeadPage enterCompanyName(String companyName) 
	{
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys(companyName);
		return this;
	}
	

	public CreateLeadPage enterfirstName(String firstname) 
	{
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys(firstname);
		return this;
	}
	

	public CreateLeadPage enterlastName(String lastname) 
	{
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys(lastname);
		return this;
	}
	
	public ViewLeadsPage clickCreateLeadButton() 
	{
		driver.findElement(By.name("submitButton")).click();
		return new ViewLeadsPage(driver);
	}
}
