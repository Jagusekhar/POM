package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pages.Elementspage;

public class Elementstest {

	@Test
	public void automation() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		Elementspage testing = new Elementspage(driver);

		testing.textbox();
		testing.radiobutton();
		testing.checkbutton();
		testing.dropdown();
		testing.selection();
		testing.calenderpicker();
		testing.Simplealert();
		testing.confirmationalertok();
		testing.confirmationalertcancel();
		testing.promptalert();
		testing.newtab();
		testing.MouseHover();
		testing.DoubleClick();
		driver.close();

	}

}
