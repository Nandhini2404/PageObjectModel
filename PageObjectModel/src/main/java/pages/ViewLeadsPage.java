package pages;

import org.openqa.selenium.chrome.ChromeDriver;

import base.BaseClass;

public class ViewLeadsPage extends BaseClass{
	
	
	// constructor concepts
	
		public ViewLeadsPage(ChromeDriver driver) 
		{
			this.driver=driver;
		}
	
	public void verifyLead() 
	{
		System.out.println("Lead is created");
	}

}
