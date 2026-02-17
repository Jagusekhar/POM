package Selenium;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class waitcondition {
	
@Test
	public void waitcondition() {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://practicetestautomation.com/practice-test-exceptions/");
		
		driver.findElement(By.xpath("//button[@name='Add']")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		WebElement button = driver.findElement(By.xpath("//button[@name='Remove']"));
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@name='Remove']")));
		
		
		assertTrue(button.isDisplayed(), "Button missed");
		driver.quit();
	
		
	}

}
