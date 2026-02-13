package Tests;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
	
	private int count =0;
	private int maxretry =5;
	
	public boolean retry(ITestResult result)
	{
		
		if(count<maxretry)
		{
			count++;
			return true;
		}
		return false;
	}
}
