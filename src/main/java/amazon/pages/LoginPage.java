package amazon.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import amazon.basepage.BasePage;

public class LoginPage extends BasePage {
	
	@FindBy (id="ap_email")
    WebElement emailornumberfield;
	
	@FindBy (id="continue")
    WebElement continuebutton;
	
	@FindBy (xpath="//*[contains(text(),'Cancel')]")
	WebElement cancelpopup;
	
	@FindBy (id="ap_password")
    WebElement passwordtext;
	
	@FindBy (id="signInSubmit")
    WebElement signinbutton;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this); //it will take care of all driver object operations
	}
	
	public void goTo()
    {
		driver.get("https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3Fref_%3Dnav_signin&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
    }

	
	public void enterEmailorPhone(String emailorphone)
	{
		emailornumberfield.sendKeys(emailorphone);
    }
	
	public void clickContinue() {
        clickOnElement(continuebutton);
    }
	
	
	public void clickonPopup() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(cancelpopup));
	    cancelpopup.click();
	}
			
	public void enterPassword(String password)
	{
		passwordtext.sendKeys(password);;
	}
	
	public void signin()
	{
        clickOnElement(signinbutton);

	}
	
	

}
