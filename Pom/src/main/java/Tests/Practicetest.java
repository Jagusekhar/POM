package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pages.Practicetestpages;



public class Practicetest {

	@Test
	public void testcases()
	
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.manage().window().maximize();
		
		Practicetestpages testcase = new Practicetestpages(driver);
		
		
		testcase.username();
		testcase.password();
		testcase.submit();
		testcase.urlcontains();
		testcase.expectedloggedintext();
		testcase.Logout();
		testcase.row1edit();
		testcase.enterrow1name();
		testcase.row1save();
		testcase.verifyrow1savename();
		testcase.Addrow2();
		testcase.verifyrow2added();
		
		
		testcase.submenuclick();
		
		driver.quit();
		
	}
	
	
	
}
