package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer
{
	int initialCount = 0;
	int retryCount  = 2;

	@Override
	public boolean retry(ITestResult result) 
	{
		if (initialCount < retryCount )
		{
			initialCount++;
			 /*System.out.println(
	            "Retrying Test -> Attempt "
	                    + initialCount);*/
			return true;
		}
		return false;
	}

}
