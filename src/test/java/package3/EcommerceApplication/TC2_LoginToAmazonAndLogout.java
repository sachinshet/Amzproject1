package package3.EcommerceApplication;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import utility.BaseTest;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)

public class TC2_LoginToAmazonAndLogout  extends BaseTest
{
	@Test (retryAnalyzer = RetryLogic.class)
	public void withValidCredLogout()
	{
		
		Reporter.log("Browser and URL launched successfully");
		SoftAssert a1 = new SoftAssert();
		HomePage homepage = new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignin();
		Reporter.log("Hoverover on Account and List is successful");
		Reporter.log("Click on signin is successful");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.EnteringUsername();
		Reporter.log("Email id is successfully Entered");
		loginpage.clickonContinue();
		loginpage.EnteringPassword();
		Reporter.log("Password id is successfully Entered");
		loginpage.clickOnSignin();
		Reporter.log("Login is successfully Done");
		a1.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
        a1.assertAll();	
        Reporter.log("Hoverover on Account and List is successful");
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignOut();
        Reporter.log("Click on signout is successful");
        Reporter.log("TestCase is pass");
	
		
	}

}
