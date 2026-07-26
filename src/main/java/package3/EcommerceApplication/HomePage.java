package package3.EcommerceApplication;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 
{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(10));
	//step 1:
	@FindBy (xpath = "//div[@id= 'nav-link-accountList']")
	private WebElement accountAndList;
	
	@FindBy(xpath = "//a[@class='nav-action-signin-button']")
	private WebElement signIn;
	
	@FindBy(xpath = "//span[text() ='Sign Out']")
	private WebElement signOut;
	
	//step 2:
	public void hoverOverOnAccountAndList(WebDriver driver)
	{
		wait.until(ExpectedConditions.visibilityOf(accountAndList));
		Actions a1 = new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}
	
	public void clickOnSignin()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signIn));
		signIn.click();
	}
	
	public void clickOnSignOut()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signOut));
		signOut.click();
	}
	
	//step 3:
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	

}
