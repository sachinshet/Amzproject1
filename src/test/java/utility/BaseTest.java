package utility;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest extends ListenersLogic
{
	@Parameters("browser")
	@BeforeMethod
	public void launch(String nameOfBroser) throws InterruptedException 
	{
		if (nameOfBroser.equalsIgnoreCase("Chrome"))
		{
		driver = new ChromeDriver();
		}
		if (nameOfBroser.equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void quit() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.close();
	}

}
