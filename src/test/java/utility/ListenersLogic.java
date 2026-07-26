package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersLogic implements ITestListener
{
	public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		ITestListener.super.onTestSuccess(result);	
		String className = this.getClass().getSimpleName();
		String methodName = result.getMethod().getMethodName();
		String date = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());		
		String fileName = className+"_"+methodName+"_"+date+ ".png";
        TakesScreenshot ts=        (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\sachi\\eclipse-workspace\\EcommerceApplication\\test-output\\Screenshot\\Pass\\"+ fileName);     
	    try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    System.out.println("Pass Screenshot Saved : "+ fileName);
        //driver.quit();     
	}
	@Override
	public void onTestFailure(ITestResult result) {
		
		ITestListener.super.onTestFailure(result);
		String className = this.getClass().getSimpleName();
		String methodName = result.getMethod().getMethodName();
		String date = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
		
		String fileName = className+"_"+methodName+"_"+date+ ".png";
		
        TakesScreenshot ts=        (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File("C:\\Users\\sachi\\eclipse-workspace\\EcommerceApplication\\test-output\\Screenshot\\Fail\\"+ fileName);
        try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        System.out.println("Fail Screenshot Saved : "+ fileName);
        //driver.quit();
	}
	

}

