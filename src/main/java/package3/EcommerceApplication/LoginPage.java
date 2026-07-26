package package3.EcommerceApplication;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(10));
	//step 1:
	@FindBy (name = "email")
	private WebElement username;
	
	@FindBy(id = "continue")
	private WebElement continuebutton;
	
	@FindBy (name = "password")
	private WebElement password;
	
	@FindBy(id = "signInSubmit")
	private WebElement signIn;
	
	//step 2:
	public void EnteringUsername()
	{
		wait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys("Sachinshet319@gmail.com");
	}
	
	public void clickOnSignin()
	{
		wait.until(ExpectedConditions.elementToBeClickable(signIn));
		signIn.click();
	}
	public void clickonContinue()
	{
		wait.until(ExpectedConditions.elementToBeClickable(continuebutton));
		continuebutton.click();
	}
	public void EnteringPassword()
	{
		wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("AMAZON$123$");
	}
	
	//step 3:
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	


}
