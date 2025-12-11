package amazon.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import amazon.basepage.BasePage;

public class CheckoutPage extends BasePage{
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
			}
	
	
	@FindBy(css = "input[value='Proceed to checkout']")
    private WebElement proceedtocheckout;
	
	@FindBy(xpath= "//span[@id='checkout-secondary-continue-button-id']")
    private WebElement continuebutton;
	
	@FindBy(xpath = "//label[.//span[contains(normalize-space(.),'Cash on Delivery')]]//input[@type='radio']")
    private WebElement cashondeliverybutton;
	
   // By codBy = By.xpath("//label[.//span[contains(normalize-space(.),'Cash on Delivery')]]//input[@type='radio']");
	
	By loadcheckoutpage = By.xpath("//label[.//span[contains(normalize-space(.),'Cash on Delivery')]]//input[@type='radio']");

    public void checkOutProd() {
    	proceedtocheckout.click();
      }
    
    public void clickContinuebutton() {
    	continuebutton.click();
      }
    
    public void cashOnDelivery() {
		waitForElementToappear(loadcheckoutpage);	
		scrollToElement(cashondeliverybutton);
		cashondeliverybutton.click();
    }
}

