package Pages;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Tests.Retry;

public class Elementspage {
	WebDriver driver;


	//Locators

	By textbox = By.xpath("//input[@id='name']");
	By radiobutton = By.xpath("//input[@id='male']");
	By checkbutton = By.xpath("//input[@id='sunday']");
	By dropdown = By.xpath("//select[@id='country']");
	By selection = By.xpath("//*[@value='green'][1]");
	By calenderpickerstartdate  = By.xpath("//input[@id='start-date']");
	By calenderpickerenddate = By.xpath("//input[@id='end-date']");
	By Simplealert = By.xpath("//button[@id='alertBtn']");
	By confirmationalert = By.xpath("//button[@id='confirmBtn']");
	By promptalert = By.xpath("//button[@id='promptBtn']");
	By newtab = By.xpath("//button[@onclick='myFunction()']");
	By Popupwindows = By.xpath("//button[@id='PopUp']");
	By MouseHover = By.xpath("//button[@class='dropbtn']");
	By MouseHover_Laptop = By.xpath("//a[contains(text(),'Laptops')]");
	By DoubleClick = By.xpath("//button[@ondblclick='myFunction1()']");


	//constructor


	public Elementspage(WebDriver driver)
	{

		this.driver = driver;
	}	

	//methods
	

@Test(retryAnalyzer = Retry.class)
	public void textbox() {

		driver.findElement(textbox).sendKeys("Jagu");

	}

@Test(retryAnalyzer = Retry.class)
	public void radiobutton() {

		WebElement radio = driver.findElement(radiobutton);
		radio.click();

		assertTrue(radio.isSelected(), "radio button is not selected");


	}

	public void checkbutton() {

		WebElement checkbox = driver.findElement(checkbutton);
		checkbox.click();

		assertTrue(checkbox.isSelected() , "radio button is not selected");


	}

	public void dropdown() {

		WebElement drop =	driver.findElement(dropdown);
		Select select = new Select(drop);
		select.selectByVisibleText("Japan");

		String selectedtext= select.getFirstSelectedOption().getText();

		assertTrue(selectedtext.equals("Japan"), "Dropdown incorrect");		


	}

	public void selection() {

		WebElement color = driver.findElement(selection);
		color.click();

		String colorname = color.getText();
		assertTrue(colorname.equals("Green"), "incorrect color");

	}

	public void calenderpicker() {

		driver.findElement(calenderpickerstartdate).sendKeys("10-02-2026");
		driver.findElement(calenderpickerenddate).sendKeys("15-02-2026");

		driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
		driver.findElement(By.xpath("//div[@id='result']")).isDisplayed();

	}

	public void Simplealert() {

		driver.findElement(Simplealert).click();
		driver.switchTo().alert().accept();
	}

	public void confirmationalertok() {
		driver.findElement(confirmationalert).click();
		driver.switchTo().alert().accept();
		String gettextok =	driver.findElement(By.xpath("//p[contains(text(),'You pressed OK!')]")).getText();
		assertTrue(gettextok.equals("You pressed OK!"), "Incorrect");

	}

	public void confirmationalertcancel() {

		driver.findElement(confirmationalert).click();
		driver.switchTo().alert().dismiss();
		String gettextcancel =	driver.findElement(By.xpath("//p[contains(text(),'You pressed Cancel!')]")).getText();
		assertTrue(gettextcancel.equals("You pressed Cancel!"), "Incorrect");

	}

	public void promptalert() throws InterruptedException {

		driver.findElement(promptalert).click();
		driver.switchTo().alert().sendKeys("Jagu");
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		String Promptgettext =	driver.findElement(By.xpath("//p[contains(text(), 'Hello Jagu! How are you today?')]")).getText();
		assertTrue(Promptgettext.equals("Hello Jagu! How are you today?"), "Incorrect");

	}

	public void newtab() {


		String Parenttab = driver.getWindowHandle();

		driver.findElement(newtab).click();

		for(String childtab : driver.getWindowHandles())
		{
			if(!childtab.equals(Parenttab))
			{
				driver.switchTo().window(childtab);

				String title = driver.getTitle();

				assertTrue(title.equals("SDET-QA Blog"), "title wrong");
				driver.close();
				driver.switchTo().window(Parenttab);

			}
		}

	}

	public void MouseHover() {


		WebElement menu = driver.findElement(MouseHover);

		Actions action = new Actions(driver);

		action.moveToElement(menu).perform();

		WebElement submenu = driver.findElement(MouseHover_Laptop);
		submenu.click();

	}

	public void DoubleClick() {

		WebElement doubleclicking = driver.findElement(DoubleClick);
		Actions action = new Actions(driver);
		action.doubleClick(doubleclicking).perform();

		String clickdata =	driver.findElement(By.xpath("//input[@id='field2']")).getAttribute("value");
		assertTrue(clickdata.equals("Hello World!"), "incorrect double click data");


	}


}
