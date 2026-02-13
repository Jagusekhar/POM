package Pages;

import static org.testng.Assert.assertTrue;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practicetestpages {

	WebDriver driver;

	By username = By.xpath("//input[@id='username']");
	By password = By.xpath("//input[@id='password']");
	By submit = By.xpath("//button[@id='submit']");
	By expectedloggedintext = By.xpath("//strong[contains(text(), 'Congratulations student. You successfully logged in!')]");
	By Logout = By.xpath("//a[contains(text(),'Log out')]");
	By row1edit = By.xpath("//button[@id='edit_btn']");
	By enterrow1name = By.xpath("//input[@class='input-field']");
	By row1save = By.xpath("//button[@id='save_btn']");
	By verifyrow1savename = By.xpath("//div[contains(text(),'Row 1 was saved')]");
	By Addrow2 = By.xpath("//button[@id='add_btn']");
	By verifyrow2added = By.xpath("//div[@id='row2']");
	By Menu = By.xpath("//span[@id='blogsmenu']");
	By SubMenu = By.xpath("//span[contains(text(), 'SeleniumByArun')]");


	public Practicetestpages(WebDriver driver)
	{

		this.driver=driver;

	}

	public void username() {

		driver.findElement(username).sendKeys("student");

	}

	public void password() {

		driver.findElement(password).sendKeys("Password123");
	}

	public void submit() {


		driver.findElement(submit).click();
	}

	public void urlcontains() {

		String Expectedurl = "https://practicetestautomation.com/logged-in-successfully/";
		String Currenturl = driver.getCurrentUrl();

		assertTrue(Currenturl.contains(Expectedurl), "Url is not correct");

	}

	public void expectedloggedintext() {

		WebElement message = driver.findElement(expectedloggedintext);

		assertTrue(message.isDisplayed(), "Success message is incorrect");


	}

	public void Logout() {

		driver.findElement(Logout).click();

	}

	public void row1edit() {

		driver.get("https://practicetestautomation.com/practice-test-exceptions/");

		driver.findElement(row1edit).click();

	}

	public void enterrow1name() {

		driver.findElement(enterrow1name).clear();
		driver.findElement(enterrow1name).sendKeys("Jagu");


	}

	public void row1save() {

		driver.findElement(row1save).click();

	}

	public void verifyrow1savename() {

		WebElement row1name = driver.findElement(verifyrow1savename);
		assertTrue(row1name.isDisplayed(), "Row1 name not saved");

	}

	public void Addrow2() {
		driver.findElement(Addrow2).click();


	}

	public void verifyrow2added() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement Row2 = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyrow2added));
		assertTrue(Row2.isDisplayed());

	}

	public void submenuclick() {

		driver.get("http://omayo.blogspot.com/");
		Actions action = new Actions(driver);
		WebElement Menublog = driver.findElement(Menu);
		action.moveToElement(Menublog).perform();


		WebElement Submenu = driver.findElement(SubMenu);
		action.moveToElement(Submenu).click().build().perform();


	}




}
