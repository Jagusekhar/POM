package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Staleelementexception {
	
	@Test
public void stale() throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	driver.get("https://demo.automationtesting.in/Register.html");
	
	WebElement name = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
	name.sendKeys("Jagu");
	System.out.println("name successfully");
	
	driver.navigate().refresh();

	//WebElement name1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@placeholder='First Name']")));
	Thread.sleep(5000);
	try {
	WebElement name1 = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
			name1.sendKeys("jagu again");
			System.out.println("name successfully again");
	}
	catch(StaleElementReferenceException e)
	{
		System.out.println(e.getMessage());
	}
	
	

	
	
	
	
}

}
